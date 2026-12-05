# scripts/verify_images.ps1
# SuppApp Image and Catalog Consistency Verifier (Wave 4)
# Checks:
# 1) HTTP 200 + Content-Type: image/*
# 2) [ERROR] Same variant contains identical URL for different flavors
# 3) [ERROR] Same product contains identical imageUrl across different sizes/variants
# 4) [WARNING] Image width < 600px
# 5) Targeted file scanning (-File) or all catalog files by default
# 6) Outputs markdown summary to verification/verify_report.md

[CmdletBinding()]
param (
    [Parameter(Position = 0)]
    [string]$File,

    [string]$ReportFile = "verification/verify_report.md",
    [int]$TimeoutSec = 10,
    [int]$MinPixelWidth = 600,
    [switch]$SkipNetwork
)

Add-Type -AssemblyName System.Drawing -ErrorAction SilentlyContinue

function Get-ImageDimensions([byte[]]$bytes) {
    if ($null -eq $bytes -or $bytes.Length -lt 24) { return $null }

    # Check WebP (RIFF....WEBP)
    if ($bytes[0] -eq 0x52 -and $bytes[1] -eq 0x49 -and $bytes[2] -eq 0x46 -and $bytes[3] -eq 0x46 -and
        $bytes[8] -eq 0x57 -and $bytes[9] -eq 0x45 -and $bytes[10] -eq 0x42 -and $bytes[11] -eq 0x50) {
        
        $chunk = [System.Text.Encoding]::ASCII.GetString($bytes[12..15])
        
        # VP8X (Extended WebP)
        if ($chunk -eq "VP8X" -and $bytes.Length -ge 30) {
            $w = 1 + [int]$bytes[24] + ([int]$bytes[25] * 256) + ([int]$bytes[26] * 65536)
            $h = 1 + [int]$bytes[27] + ([int]$bytes[28] * 256) + ([int]$bytes[29] * 65536)
            return @{ Width = $w; Height = $h; Format = "WEBP-VP8X" }
        }
        # VP8 (Simple lossy)
        if ($chunk -eq "VP8 " -and $bytes.Length -ge 30) {
            if ($bytes[23] -eq 0x9D -and $bytes[24] -eq 0x01 -and $bytes[25] -eq 0x2A) {
                $w = ([int]$bytes[26] -bor ([int]$bytes[27] * 256)) -band 0x3FFF
                $h = ([int]$bytes[28] -bor ([int]$bytes[29] * 256)) -band 0x3FFF
                return @{ Width = $w; Height = $h; Format = "WEBP-VP8" }
            }
        }
        # VP8L (Lossless)
        if ($chunk -eq "VP8L" -and $bytes.Length -ge 26) {
            $b0 = [int]$bytes[21]
            $b1 = [int]$bytes[22]
            $b2 = [int]$bytes[23]
            $b3 = [int]$bytes[24]
            $val = $b0 -bor ($b1 * 256) -bor ($b2 * 65536) -bor ($b3 * 16777216)
            $w = 1 + ($val -band 0x3FFF)
            $h = 1 + (($val -shr 14) -band 0x3FFF)
            return @{ Width = $w; Height = $h; Format = "WEBP-VP8L" }
        }
    }

    # Standard GDI+ for JPEG, PNG, BMP, GIF
    try {
        $ms = [System.IO.MemoryStream]::new($bytes)
        $img = [System.Drawing.Image]::FromStream($ms)
        $w = $img.Width
        $h = $img.Height
        $formatName = $img.RawFormat.ToString()
        $img.Dispose()
        $ms.Dispose()
        return @{ Width = $w; Height = $h; Format = $formatName }
    } catch {
        return $null
    }
}

Write-Host "====================================================" -ForegroundColor Cyan
Write-Host "  SuppApp Image & Catalog Verifier v2 (Wave 4)" -ForegroundColor Cyan
Write-Host "====================================================" -ForegroundColor Cyan

# Resolve target files
$targetFiles = @()
$catalogDir = "app/src/main/java/com/example/suppapp/data/catalog"

if ($File) {
    if (Test-Path $File) {
        $targetFiles += (Resolve-Path $File).Path
    } elseif (Test-Path (Join-Path $catalogDir $File)) {
        $targetFiles += (Resolve-Path (Join-Path $catalogDir $File)).Path
    } elseif (Test-Path (Join-Path "app/src/main/java/com/example/suppapp/data" $File)) {
        $targetFiles += (Resolve-Path (Join-Path "app/src/main/java/com/example/suppapp/data" $File)).Path
    } else {
        Write-Error "File not found: $File"
        exit 2
    }
} else {
    if (Test-Path $catalogDir) {
        $targetFiles += Get-ChildItem -Path $catalogDir -Filter "*.kt" | ForEach-Object { $_.FullName }
    }
    $mockDataPath = "app/src/main/java/com/example/suppapp/data/MockData.kt"
    if (Test-Path $mockDataPath) {
        $targetFiles += (Resolve-Path $mockDataPath).Path
    }
}

if ($targetFiles.Count -eq 0) {
    Write-Error "No files to scan."
    exit 2
}

Write-Host "Files to scan ($($targetFiles.Count)):" -ForegroundColor Yellow
foreach ($tf in $targetFiles) {
    Write-Host "  - $(Split-Path $tf -Leaf)" -ForegroundColor Gray
}
Write-Host ""

$errors = [System.Collections.Generic.List[string]]::new()
$warnings = [System.Collections.Generic.List[string]]::new()
$allUrls = [System.Collections.Generic.List[PSCustomObject]]::new()
$uniqueUrls = @{}

# Phase 1: Consistency Checks (Flavors duplicate URL & Variants duplicate imageUrl)
Write-Host "--- AŞAMA 1: Katalog Tutarlılık ve Tekrar Kontrolleri ---" -ForegroundColor Cyan

foreach ($filePath in $targetFiles) {
    $fileName = Split-Path $filePath -Leaf
    $content = Get-Content $filePath -Raw -Encoding UTF8

    # Extract all generic URLs for later network checking
    $urlMatches = [regex]::Matches($content, 'https?://[^\s"''\)]+')
    foreach ($um in $urlMatches) {
        $u = $um.Value
        if (-not $uniqueUrls.ContainsKey($u)) {
            $uniqueUrls[$u] = [System.Collections.Generic.List[string]]::new()
        }
        if (-not $uniqueUrls[$u].Contains($fileName)) {
            $uniqueUrls[$u].Add($fileName)
        }
    }

    # Split into Products
    $productBlocks = $content -split '(?=Product\s*\(\s*id\s*=)' | Where-Object { $_ -match 'Product\s*\(\s*id\s*=' }

    foreach ($pb in $productBlocks) {
        $productId = if ($pb -match 'id\s*=\s*(\d+)') { $matches[1] } else { "Unknown" }
        $productName = if ($pb -match 'name\s*=\s*"([^"]+)"') { $matches[1] } else { "Unknown" }

        # Check variants inside this product
        $variantBlocks = $pb -split '(?=ProductVariant\s*\()' | Where-Object { $_ -match 'ProductVariant\s*\(' }
        
        $variantImageUrlMap = @{}

        foreach ($vb in $variantBlocks) {
            $variantName = if ($vb -match 'name\s*=\s*"([^"]+)"') { $matches[1] } else { "Unknown" }
            $variantImg = if ($vb -match 'imageUrl\s*=\s*"([^"]+)"') { $matches[1] } else { "" }

            # Rule 3: Aynı üründe iki farklı boyutun aynı imageUrl kullanması = HATA
            if ($variantImg -ne "") {
                if ($variantImageUrlMap.ContainsKey($variantImg)) {
                    $firstVar = $variantImageUrlMap[$variantImg]
                    $msg = "[HATA-BOYUT-TEKRAR] Dosya: $fileName | Ürün #$productId ($productName): Farklı boyutlar ('$firstVar' ve '$variantName') AYNI ambalaj görselini kullanıyor: $variantImg"
                    $errors.Add($msg)
                    Write-Host "  $msg" -ForegroundColor Red
                } else {
                    $variantImageUrlMap[$variantImg] = $variantName
                }
            }

            # Rule 2: Aynı varyant içinde iki farklı aromanın aynı URL'yi kullanması = HATA
            if ($vb -match 'flavorImages\s*=\s*mapOf\s*\(([\s\S]*?)\)') {
                $mapBody = $matches[1]
                $flavorMatches = [regex]::Matches($mapBody, '"([^"]+)"\s*to\s*"([^"]+)"')
                $urlToFlavors = @{}

                foreach ($fm in $flavorMatches) {
                    $flavorName = $fm.Groups[1].Value
                    $flavorUrl = $fm.Groups[2].Value

                    if (-not $urlToFlavors.ContainsKey($flavorUrl)) {
                        $urlToFlavors[$flavorUrl] = [System.Collections.Generic.List[string]]::new()
                    }
                    $urlToFlavors[$flavorUrl].Add($flavorName)
                }

                foreach ($fUrl in $urlToFlavors.Keys) {
                    if ($urlToFlavors[$fUrl].Count -gt 1) {
                        $fList = $urlToFlavors[$fUrl] -join ", "
                        $msg = "[HATA-AROMA-TEKRAR] Dosya: $fileName | Ürün #$productId ($productName) Varyant '$variantName': Birden fazla aroma ('$fList') AYNI görseli kullanıyor: $fUrl"
                        $errors.Add($msg)
                        Write-Host "  $msg" -ForegroundColor Red
                    }
                }
            }
        }
    }
}

if ($errors.Count -eq 0) {
    Write-Host "  Aşama 1 Başarılı: Boyutlar veya varyant içi aromalar arasında tekrarlayan URL hatası bulunamadı." -ForegroundColor Green
}
Write-Host ""

# Phase 2: Network & Image Dimension Verification
Write-Host "--- AŞAMA 2: URL Ağ Doğrulaması ve Çözünürlük Kontrolleri ---" -ForegroundColor Cyan
Write-Host "Taranacak benzersiz URL sayısı: $($uniqueUrls.Keys.Count)" -ForegroundColor Yellow

$userAgent = "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36"
$urlIndex = 0
$urlResults = [System.Collections.Generic.List[PSCustomObject]]::new()

foreach ($url in $uniqueUrls.Keys) {
    $urlIndex++
    $sources = $uniqueUrls[$url] -join ", "

    if ($SkipNetwork) {
        $urlResults.Add([PSCustomObject]@{
            Index = $urlIndex
            Url = $url
            Status = "SKIPPED"
            ContentType = "-"
            SizeKB = "-"
            Dimensions = "-"
            Width = 0
            Height = 0
            Sources = $sources
            Success = $true
        })
        continue
    }

    $statusCode = 0
    $contentType = ""
    $contentLength = ""
    $isSuccess = $false
    $width = 0
    $height = 0
    $errorReason = ""

    try {
        # Try HEAD first
        $resp = Invoke-WebRequest -Uri $url -Method Head -UserAgent $userAgent -UseBasicParsing -TimeoutSec $TimeoutSec -ErrorAction Stop
        $statusCode = [int]$resp.StatusCode
        $contentType = $resp.Headers["Content-Type"]
        $contentLength = $resp.Headers["Content-Length"]
        
        # If HEAD succeeds, we need the byte stream for image dimensions
        $getResp = Invoke-WebRequest -Uri $url -Method Get -UserAgent $userAgent -UseBasicParsing -TimeoutSec $TimeoutSec -ErrorAction Stop
        $bytes = $getResp.Content
        if ($bytes) {
            $dims = Get-ImageDimensions $bytes
            if ($dims) {
                $width = $dims.Width
                $height = $dims.Height
            }
        }

        if ($statusCode -ge 200 -and $statusCode -lt 400) {
            $isSuccess = $true
        }
    }
    catch {
        $ex = $_.Exception
        if ($ex.Response) {
            $statusCode = [int]$ex.Response.StatusCode
        }
        # Fallback to GET if HEAD failed with 405 or 403
        try {
            $getResp = Invoke-WebRequest -Uri $url -Method Get -UserAgent $userAgent -UseBasicParsing -TimeoutSec $TimeoutSec -ErrorAction Stop
            $statusCode = [int]$getResp.StatusCode
            $contentType = $getResp.Headers["Content-Type"]
            $bytes = $getResp.Content
            if ($bytes) {
                $contentLength = $bytes.Length
                $dims = Get-ImageDimensions $bytes
                if ($dims) {
                    $width = $dims.Width
                    $height = $dims.Height
                }
            }
            if ($statusCode -ge 200 -and $statusCode -lt 400) {
                $isSuccess = $true
            }
        } catch {
            $errorReason = $_.Exception.Message
        }
    }

    # Verify content type is image
    if ($isSuccess -and (-not $contentType.StartsWith("image/"))) {
        $isSuccess = $false
        $errorReason = "Content-Type is not image: $contentType"
    }

    $dimStr = if ($width -gt 0 -and $height -gt 0) { "${width}x${height}" } else { "Bilinmiyor" }
    $sizeKb = if ($contentLength) { [math]::Round([int64]$contentLength / 1024, 1) } else { "-" }

    if (-not $isSuccess) {
        $msg = "[HATA-HTTP] $url (HTTP $statusCode) | Neden: $errorReason | Dosya: $sources"
        $errors.Add($msg)
        Write-Host "[$urlIndex/$($uniqueUrls.Keys.Count)] [FAIL $statusCode] $url | $errorReason" -ForegroundColor Red
    } else {
        # Rule 4: piksel genişliği < 600 = UYARI
        if ($width -gt 0 -and $width -lt $MinPixelWidth) {
            $wMsg = "[UYARI-ÇÖZÜNÜRLÜK] $url genişliği ${width}px (< ${MinPixelWidth}px hedef) | Dosya: $sources"
            $warnings.Add($wMsg)
            Write-Host "[$urlIndex/$($uniqueUrls.Keys.Count)] [UYARI ${width}px] $dimStr | ${sizeKb} KB | $url" -ForegroundColor Yellow
        } else {
            Write-Host "[$urlIndex/$($uniqueUrls.Keys.Count)] [OK $statusCode] $dimStr | ${sizeKb} KB | $contentType | $url" -ForegroundColor Green
        }
    }

    $urlResults.Add([PSCustomObject]@{
        Index       = $urlIndex
        Url         = $url
        Status      = $statusCode
        ContentType = $contentType
        SizeKB      = $sizeKb
        Dimensions  = $dimStr
        Width       = $width
        Height      = $height
        Sources     = $sources
        Success     = $isSuccess
        Error       = $errorReason
    })
}

Write-Host ""
Write-Host "====================================================" -ForegroundColor Cyan
Write-Host "  DOĞRULAMA VE DENETİM ÖZETİ" -ForegroundColor Cyan
Write-Host "====================================================" -ForegroundColor Cyan
Write-Host "  Taranan Dosyalar:       $($targetFiles.Count)"
Write-Host "  Toplam Benzersiz URL:   $($uniqueUrls.Keys.Count)"
Write-Host "  Toplam Hata Sayısı:     $($errors.Count)" -ForegroundColor $(if ($errors.Count -eq 0) { "Green" } else { "Red" })
Write-Host "  Toplam Uyarı Sayısı:    $($warnings.Count)" -ForegroundColor $(if ($warnings.Count -eq 0) { "Green" } else { "Yellow" })
Write-Host "====================================================" -ForegroundColor Cyan

# Write Markdown Report
$resolvedReportPath = [System.IO.Path]::GetFullPath($ReportFile)
$reportDir = [System.IO.Path]::GetDirectoryName($resolvedReportPath)
if ($reportDir -and (-not (Test-Path $reportDir))) {
    [System.IO.Directory]::CreateDirectory($reportDir) | Out-Null
}

$md = [System.Text.StringBuilder]::new()
[void]$md.AppendLine("# SuppApp Katalog ve Görsel Doğrulama Raporu (Wave 4)")
[void]$md.AppendLine("")
[void]$md.AppendLine("- **Tarih:** $(Get-Date -Format 'yyyy-MM-dd HH:mm:ss')")
[void]$md.AppendLine("- **Taranan Dosya Sayısı:** $($targetFiles.Count)")
[void]$md.AppendLine("- **Toplam Benzersiz URL:** $($uniqueUrls.Keys.Count)")
[void]$md.AppendLine("- **Hata Sayısı:** $($errors.Count)")
[void]$md.AppendLine("- **Uyarı Sayısı:** $($warnings.Count)")
[void]$md.AppendLine("")
[void]$md.AppendLine("## 1. Denetim Özeti")
[void]$md.AppendLine("")
[void]$md.AppendLine("| Metrik | Değer | Durum |")
[void]$md.AppendLine("|---|---|---|")
[void]$md.AppendLine("| Taranan Dosyalar | $($targetFiles.Count) | ℹ️ |")
[void]$md.AppendLine("| Toplam URL | $($uniqueUrls.Keys.Count) | ℹ️ |")
[void]$md.AppendLine("| Hatalar (HTTP / Boyut Tekrarı / Aroma Tekrarı) | $($errors.Count) | $(if ($errors.Count -eq 0) { '✅ GEÇTİ' } else { '❌ BAŞARISIZ' }) |")
[void]$md.AppendLine("| Uyarılar (Genişlik < ${MinPixelWidth}px) | $($warnings.Count) | $(if ($warnings.Count -eq 0) { '✅ TEMİZ' } else { '⚠️ DİKKAT' }) |")
[void]$md.AppendLine("")

if ($errors.Count -gt 0) {
    [void]$md.AppendLine("## 2. Hatalar (Düzeltilmesi Zorunlu)")
    [void]$md.AppendLine("")
    foreach ($err in $errors) {
        [void]$md.AppendLine("- ❌ $err")
    }
    [void]$md.AppendLine("")
}

if ($warnings.Count -gt 0) {
    [void]$md.AppendLine("## 3. Uyarılar (Düşük Çözünürlük vb.)")
    [void]$md.AppendLine("")
    foreach ($warn in $warnings) {
        [void]$md.AppendLine("- ⚠️ $warn")
    }
    [void]$md.AppendLine("")
}

[void]$md.AppendLine("## 4. Taranan Tüm URL Listesi")
[void]$md.AppendLine("")
[void]$md.AppendLine("| # | Durum | Çözünürlük | Boyut | Tür | Kaynak Dosyalar | URL |")
[void]$md.AppendLine("|---|---|---|---|---|---|---|")

foreach ($item in $urlResults) {
    $stIcon = if ($item.Success) { "✅" } else { "❌" }
    [void]$md.AppendLine("| $($item.Index) | $stIcon $($item.Status) | $($item.Dimensions) | $($item.SizeKB) KB | $($item.ContentType) | $($item.Sources) | $($item.Url) |")
}

[System.IO.File]::WriteAllText($resolvedReportPath, $md.ToString(), [System.Text.Encoding]::UTF8)

Write-Host "Rapor kaydedildi: $ReportFile" -ForegroundColor Cyan

if ($errors.Count -gt 0) {
    exit 1
} else {
    exit 0
}
