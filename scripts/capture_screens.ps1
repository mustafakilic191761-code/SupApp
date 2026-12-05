# SuppApp - Canli Emulator 8 Ekran Goruntusu Cekim Betigi
# Kullanim: powershell -ExecutionPolicy Bypass -File scripts/capture_screens.ps1
param([string]$OutDir = "Ekran_Goruntuleri")

$adb = "$env:LOCALAPPDATA\Android\Sdk\platform-tools\adb.exe"
$pkg = "com.example.suppapp"
New-Item -ItemType Directory -Force -Path $OutDir | Out-Null

function Dump-Ui {
    & $adb shell uiautomator dump /sdcard/ui.xml | Out-Null
    $tmp = Join-Path $env:TEMP "suppapp_ui.xml"
    if (Test-Path $tmp) { Remove-Item $tmp -Force }
    & $adb pull /sdcard/ui.xml $tmp 2>&1 | Out-Null
    return [xml](Get-Content $tmp -Raw -Encoding UTF8)
}

function Find-Node($xml, [string]$id, [string]$text) {
    $nodes = $xml.SelectNodes("//node")
    foreach ($n in $nodes) {
        if ($id -and $n.'resource-id' -eq "$pkg`:id/$id") { return $n }
    }
    foreach ($n in $nodes) {
        if ($text -and ($n.text -like "*$text*" -or $n.'content-desc' -like "*$text*")) { return $n }
    }
    return $null
}

function Tap-Node($n) {
    if ($n -and ($n.bounds -match '\[(\d+),(\d+)\]\[(\d+),(\d+)\]')) {
        $x = [int](([int]$Matches[1] + [int]$Matches[3]) / 2)
        $y = [int](([int]$Matches[2] + [int]$Matches[4]) / 2)
        Write-Host "  -> Tap ($x, $y) [$($n.'resource-id') | $($n.text)]"
        & $adb shell input tap $x $y
        return $true
    }
    return $false
}

function Tap-By([string]$id, [string]$text, [int]$waitSec = 3) {
    for ($i = 0; $i -lt 4; $i++) {
        $xml = Dump-Ui
        $n = Find-Node $xml $id $text
        if ($n) {
            Tap-Node $n | Out-Null
            Start-Sleep -Seconds $waitSec
            return $true
        }
        Start-Sleep -Seconds 1
    }
    Write-Warning "Bulunamadi: id=$id text=$text"
    return $false
}

function Shot([string]$name, [int]$waitSec = 2) {
    Start-Sleep -Seconds $waitSec
    $dest = Join-Path $OutDir $name
    & $adb shell screencap -p /sdcard/shot.png
    & $adb pull /sdcard/shot.png $dest 2>&1 | Out-Null
    $len = (Get-Item $dest).Length
    Write-Host ("[OK] {0}: {1} KB" -f $name, [math]::Round($len / 1024, 1)) -ForegroundColor Green
}

# Temiz baslangic + GPS izinleri + konum enjeksiyonu
& $adb shell input keyevent 224
& $adb shell wm dismiss-keyguard
& $adb shell am force-stop $pkg
& $adb shell pm clear $pkg | Out-Null
& $adb shell pm grant $pkg android.permission.ACCESS_FINE_LOCATION
& $adb shell pm grant $pkg android.permission.ACCESS_COARSE_LOCATION
& $adb emu geo fix 29.2671 40.9607 | Out-Null

& $adb shell am start -W -n "$pkg/.MainActivity" | Out-Null
Start-Sleep -Seconds 4

# 1) Giris ve Kayit Ekrani (AuthFragment)
Shot "01_Giris_ve_Kayit_Ekrani.png" 2

# Hizli Admin Girisi Yap -> Vitrin yuklensin + CDN gorselleri insin
Tap-By "btn_demo_admin_login" "Hızlı Admin" 6 | Out-Null
Shot "02_Ana_Vitrin_ve_Arama_Ekrani.png" 3

# 3) Urun Detay Ekrani (ilk urun kartina tikla)
$xml = Dump-Ui
$firstCard = $xml.SelectNodes("//node[@resource-id='$pkg`:id/rv_products']/node") | Select-Object -First 1
if ($firstCard) {
    Tap-Node $firstCard | Out-Null
} else {
    Tap-By "iv_product" "" 1 | Out-Null
}
Start-Sleep -Seconds 5
# Muz veya Birthday Cake aromasi gorunurse tikla ki renkli tema parlasin
Tap-By "" "Birthday Cake" 2 | Out-Null
Shot "03_Urun_Detay_ve_Canli_Kur_Ekrani.png" 2

# Sepete ekle (5. ekran olan Sepet dolu gorunsun!)
$added = Tap-By "btn_add_to_cart" "Sepete Ekle" 2
if (-not $added) {
    # Asagi kaydirip Sepete Ekle butonuna tikla
    & $adb shell input swipe 540 1800 540 900 300
    Start-Sleep -Seconds 1
    Tap-By "btn_add_to_cart" "Sepete Ekle" 2 | Out-Null
}
& $adb shell input keyevent 4
Start-Sleep -Seconds 2

# 4) Magazalarimiz Ekrani (GPS + Open-Meteo Canli Hava Durumu)
& $adb emu geo fix 29.2671 40.9607 | Out-Null
Tap-By "storesFragment" "Mağazalar" 5 | Out-Null
Shot "04_Magazalar_GPS_ve_Hava_Durumu_Ekrani.png" 2

# 5) Sepet ve Odeme Ekrani
Tap-By "cartFragment" "Sepet" 4 | Out-Null
Shot "05_Sepet_ve_Odeme_Ekrani.png" 1

# 6) Profil ve Siparis Takibi Ekrani
Tap-By "profileFragment" "Profil" 4 | Out-Null
Shot "06_Profil_ve_Siparis_Takibi_Ekrani.png" 1

# 7) Admin Urun ve Stok Yonetimi Ekrani
Tap-By "adminProductFragment" "Admin" 4 | Out-Null
Shot "07_Admin_Urun_ve_Stok_Yonetimi_Ekrani.png" 2

# 8) Admin Siparis ve Kullanici CRUD Ekrani
Tap-By "btn_go_orders_users" "Sipariş" 4 | Out-Null
Shot "08_Admin_Siparis_ve_Kullanici_CRUD_Ekrani.png" 2

Write-Host "Tum 8 ekran goruntusu tamamlandi!" -ForegroundColor Cyan
