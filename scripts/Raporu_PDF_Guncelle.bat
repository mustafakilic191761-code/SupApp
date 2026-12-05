@echo off
chcp 65001 >nul
setlocal
cd /d "%~dp0"
echo ============================================================
echo   SuppApp - KOÜ TBL223 Resmi Rapor PDF Güncelleme Aracı
echo ============================================================
echo.
echo KULLANIM:
echo 1) "SuppApp_Proje_Raporu_Duzenlenebilir.html" dosyasini Not Defteri
echo    (veya VS Code) ile acin; "ÖĞRENCİ NO", "GITHUB LİNKİ" ve
echo    "DRIVE LİNKİ" alanlarini kendi bilgilerinizle degistirip kaydedin.
echo 2) Ardindan bu dosyaya cift tiklayin.
echo.

set "EDGE=C:\Program Files (x86)\Microsoft\Edge\Application\msedge.exe"
if not exist "%EDGE%" set "EDGE=C:\Program Files\Microsoft\Edge\Application\msedge.exe"
if not exist "%EDGE%" (
  echo HATA: Microsoft Edge bulunamadi.
  pause
  exit /b 1
)

set /p OGRNO=Ogrenci numaranizi yazin (bos birakirsaniz ogrencino.pdf olur): 
if "%OGRNO%"=="" set "OGRNO=ogrencino"

set "HTML=%~dp0SuppApp_Proje_Raporu_Duzenlenebilir.html"
set "PDF=%~dp0%OGRNO%.pdf"
set "UDD=%TEMP%\suppapp_edge_pdf_profile"
if not exist "%UDD%" mkdir "%UDD%"

echo PDF uretiliyor, lutfen bekleyin...
"%EDGE%" --headless=new --user-data-dir="%UDD%" --disable-gpu --no-pdf-header-footer --print-to-pdf="%PDF%" "file:///%HTML:\=/%" >nul 2>&1

if not exist "%PDF%" (
  echo HATA: PDF olusturulamadi!
  pause
  exit /b 1
)

if /I not "%OGRNO%"=="ogrencino" (
  copy /Y "%PDF%" "%~dp0ogrencino.pdf" >nul
)

powershell -NoProfile -Command "$b=[IO.File]::ReadAllBytes('%PDF%'); $t=[Text.Encoding]::GetEncoding(28591).GetString($b); $n=([regex]::Matches($t,'/Type\s*/Page\b')).Count; Write-Host ('[BASARILI] PDF olusturuldu: ' + '%PDF%') -ForegroundColor Green; Write-Host ('Sayfa sayisi: ' + $n + ' sayfa (KOÜ TBL223 sartnamesi: 4 - 6 sayfa)') -ForegroundColor Cyan; if($n -lt 4 -or $n -gt 6){Write-Host 'UYARI: Sayfa sayisi 4-6 araligi disinda!' -ForegroundColor Yellow}"
echo.
pause
