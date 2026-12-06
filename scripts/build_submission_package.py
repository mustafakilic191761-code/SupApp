# -*- coding: utf-8 -*-
"""
SuppApp — KOÜ TBL223 Resmi Teslim Paketi ve ZIP Üretici
Geliştirici: Mustafa Kılıç

Üretilen Konumlar:
  1) <ProjeKökü>/TESLIM_PAKETI/
  2) C:/Users/LENOVO/Desktop/SuppApp_KOU_Teslim_Paketi/
"""
import os
import re
import shutil
import subprocess
import tempfile
import zipfile

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
DESKTOP_PKG = r"C:\Users\LENOVO\Desktop\SuppApp_KOU_Teslim_Paketi"
LOCAL_PKG = os.path.join(ROOT, "TESLIM_PAKETI")

EDGE_CANDIDATES = [
    r"C:\Program Files (x86)\Microsoft\Edge\Application\msedge.exe",
    r"C:\Program Files\Microsoft\Edge\Application\msedge.exe",
]


def find_edge():
    for p in EDGE_CANDIDATES:
        if os.path.isfile(p):
            return p
    raise FileNotFoundError("Microsoft Edge bulunamadi!")


def render_pdf(html_path, pdf_path):
    edge = find_edge()
    udd = os.path.join(tempfile.gettempdir(), "suppapp_edge_pdf_build")
    os.makedirs(udd, exist_ok=True)
    file_url = "file:///" + os.path.abspath(html_path).replace("\\", "/")
    cmd = [
        edge,
        "--headless=new",
        f"--user-data-dir={udd}",
        "--disable-gpu",
        "--no-pdf-header-footer",
        f"--print-to-pdf={os.path.abspath(pdf_path)}",
        file_url,
    ]
    subprocess.run(cmd, check=True)
    data = open(pdf_path, "rb").read()
    pages = len(re.findall(rb"/Type\s*/Page\b", data))
    return pages, os.path.getsize(pdf_path)


def add_dir_to_zip(zf, src_dir, arc_prefix):
    for dirpath, _, filenames in os.walk(src_dir):
        for fn in sorted(filenames):
            full = os.path.join(dirpath, fn)
            rel = os.path.relpath(full, src_dir).replace("\\", "/")
            zf.write(full, f"{arc_prefix}/{rel}")


def build_package():
    # Temizlik: eski gecici / ogrencino.pdf dosyalari varsa kaldir
    for old_name in ("test_rapor.pdf", "ogrencino.pdf"):
        old_p = os.path.join(ROOT, "docs", old_name)
        if os.path.exists(old_p):
            os.remove(old_p)

    if os.path.exists(LOCAL_PKG):
        shutil.rmtree(LOCAL_PKG)

    dir_pdf = os.path.join(LOCAL_PKG, "1_EDestek_Yuklenecek_Rapor_PDF")
    dir_zip = os.path.join(LOCAL_PKG, "2_Google_Drive_Yuklenecek_ZIP")
    dir_ss = os.path.join(LOCAL_PKG, "3_Ekran_Goruntuleri_Ayrilmis_SS")
    os.makedirs(dir_pdf, exist_ok=True)
    os.makedirs(dir_zip, exist_ok=True)
    os.makedirs(dir_ss, exist_ok=True)

    # 1) 3_Ekran_Goruntuleri_Ayrilmis_SS kopyala
    src_ss = os.path.join(ROOT, "Ekran_Goruntuleri")
    for fn in sorted(os.listdir(src_ss)):
        if fn.lower().endswith(".png"):
            shutil.copy2(os.path.join(src_ss, fn), os.path.join(dir_ss, fn))

    # 2) 1_EDestek_Yuklenecek_Rapor_PDF olustur ve PDF uret
    src_html = os.path.join(ROOT, "docs", "SuppApp_Proje_Raporu_Baski.html")
    html_text = open(src_html, "r", encoding="utf-8").read()
    editable_html_text = html_text.replace(
        'src="../Ekran_Goruntuleri/', 'src="../3_Ekran_Goruntuleri_Ayrilmis_SS/'
    )
    editable_html_path = os.path.join(dir_pdf, "SuppApp_Proje_Raporu_Duzenlenebilir.html")
    with open(editable_html_path, "w", encoding="utf-8") as f:
        f.write(editable_html_text)

    shutil.copy2(
        os.path.join(ROOT, "scripts", "Raporu_PDF_Guncelle.bat"),
        os.path.join(dir_pdf, "Raporu_PDF_Guncelle.bat"),
    )

    pdf_out = os.path.join(dir_pdf, "251307013.pdf")
    pages, pdf_bytes = render_pdf(editable_html_path, pdf_out)
    assert 4 <= pages <= 6, f"PDF sayfa sayisi 4-6 araliginda olmali! Bulunan: {pages}"

    # docs/, Desktop ve Downloads altina da resmi 251307013.pdf kopyalarini koy
    docs_pdf = os.path.join(ROOT, "docs", "251307013.pdf")
    shutil.copy2(pdf_out, docs_pdf)
    for extra_dest in (
        r"C:\Users\LENOVO\Downloads\251307013.pdf",
        r"C:\Users\LENOVO\Desktop\251307013.pdf",
    ):
        os.makedirs(os.path.dirname(extra_dest), exist_ok=True)
        shutil.copy2(pdf_out, extra_dest)

    # 3) 2_Google_Drive_Yuklenecek_ZIP/SuppApp_MustafaKilic_Proje_Paketi.zip olustur
    zip_path = os.path.join(dir_zip, "SuppApp_MustafaKilic_Proje_Paketi.zip")
    apk_src = os.path.join(ROOT, "app", "build", "outputs", "apk", "debug", "app-debug.apk")
    assert os.path.isfile(apk_src), "app-debug.apk bulunamadi!"

    with zipfile.ZipFile(zip_path, "w", compression=zipfile.ZIP_DEFLATED, compresslevel=6) as zf:
        # Kok dosyalar
        root_files = [
            "build.gradle.kts",
            "settings.gradle.kts",
            "gradlew",
            "gradlew.bat",
            ".gitignore",
            "README.md",
            "CATALOG_STANDARD.md",
        ]
        for rf in root_files:
            p = os.path.join(ROOT, rf)
            if os.path.isfile(p):
                zf.write(p, rf)

        # gradle.properties (tasinabilirlik icin sabit java.home yorum satirina alinir)
        gp_path = os.path.join(ROOT, "gradle.properties")
        gp_txt = open(gp_path, "r", encoding="utf-8").read()
        gp_portable = re.sub(
            r"(?m)^org\.gradle\.java\.home=",
            "# org.gradle.java.home=",
            gp_txt,
        )
        zf.writestr("gradle.properties", gp_portable)

        # app modulu (build klasoru HARIC!)
        for af in ["build.gradle.kts", "google-services.json", ".gitignore"]:
            p = os.path.join(ROOT, "app", af)
            if os.path.isfile(p):
                zf.write(p, f"app/{af}")
        add_dir_to_zip(zf, os.path.join(ROOT, "app", "src"), "app/src")

        # gradle wrapper & catalog
        add_dir_to_zip(zf, os.path.join(ROOT, "gradle"), "gradle")

        # Veritabani yedegi (NoSQL JSON Export)
        add_dir_to_zip(zf, os.path.join(ROOT, "database_backup"), "database_backup")

        # Hazir Debug APK
        zf.write(apk_src, "APK/SuppApp-v1.0-debug.apk")

        # Resmi Proje Raporu + Dokumantasyon
        zf.write(pdf_out, "Proje_Raporu/251307013.pdf")
        for df in [
            "SuppApp_Proje_Raporu.md",
            "SuppApp_Proje_Raporu_Baski.html",
            "ERD_ve_Mimari_Diyagramlar.md",
            "Sunum_ve_Kod_Hakimiyeti_Kamp_Rehberi.md",
            "251307013.pdf",
        ]:
            p = os.path.join(ROOT, "docs", df)
            if os.path.isfile(p):
                zf.write(p, f"docs/{df}")

        # Ekran Goruntuleri (Kapak + Ikon + 8 Ekran SS + ERD + Akis Diyagrami)
        add_dir_to_zip(zf, src_ss, "Ekran_Goruntuleri")

        # Yardimci scriptler ve dogrulama raporlari
        add_dir_to_zip(zf, os.path.join(ROOT, "scripts"), "scripts")
        if os.path.isdir(os.path.join(ROOT, "verification")):
            add_dir_to_zip(zf, os.path.join(ROOT, "verification"), "verification")

    # 4) BENI_OKU_TESLIM_ADIMLARI.txt
    readme_txt = """========================================================================
  SuppApp — KOÜ TBL223 MOBİL UYGULAMA GELİŞTİRME TESLİM KILAVUZU
  Hazırlayan: Mustafa Kılıç
========================================================================

Tüm proje kodları, 8 canlı ekran görüntüsü, kapak/ikon tasarımları,
ERD ve Akış diyagramları, Firestore NoSQL veritabanı yedeği, çalışan APK
ve 5 sayfalık resmi proje raporu eksiksiz hazırlanmıştır.

SADECE AŞAĞIDAKİ 3 ADIMI UYGULAYARAK TESLİMİ TAMAMLAYABİLİRSİNİZ:

------------------------------------------------------------------------
ADIM 1: GITHUB YÜKLEMESİ (Şartname Madde 2.3)
------------------------------------------------------------------------
1. GitHub hesabınızda "SuppApp" adında HERKESE AÇIK (Public) yeni bir
   depo (repository) oluşturun.
2. Proje klasörünüzü (C:\\Users\\LENOVO\\AndroidStudioProjects\\SuppApp)
   GitHub'a yükleyin (README.md ve tüm yorumlu kodlar hazırdır).
3. Oluşan GitHub linkinizi kopyalayın (Örn: https://github.com/.../SuppApp).

------------------------------------------------------------------------
ADIM 2: GOOGLE DRIVE ZIP YÜKLEMESİ (Şartname Teslim Kuralı)
------------------------------------------------------------------------
1. "2_Google_Drive_Yuklenecek_ZIP\\SuppApp_MustafaKilic_Proje_Paketi.zip"
   dosyasını Google Drive hesabınıza yükleyin.
   (Bu ZIP içinde derleme çöpleri temizlenmiş tam kaynak kod, APK,
   database_backup/suppapp_firestore_export.json, Ekran_Goruntuleri ve
   Proje_Raporu eksiksiz yer almaktadır.)
2. Google Drive'da ZIP dosyasına sağ tıklayıp "Paylaş" -> Genel Erişim
   kısmını mutlaka "BAĞLANTIYA SAHİP HERKES (Görüntüleyen)" yapın ve
   Drive linkini kopyalayın!

------------------------------------------------------------------------
ADIM 3: ÖĞRENCİ NO & LİNKLERİ YAZIP E-DESTEK'E PDF YÜKLEME
------------------------------------------------------------------------
1. "1_EDestek_Yuklenecek_Rapor_PDF\\SuppApp_Proje_Raporu_Duzenlenebilir.html"
   dosyasına sağ tıklayıp Not Defteri ile açın.
2. En üstteki sarı işaretli 3 alanı doldurup kaydedin:
   - ÖĞRENCİ NO       -> Kendi öğrenci numaranızı yazın
   - GITHUB LİNKİ     -> Adım 1'deki GitHub linkinizi yapıştırın
   - DRIVE LİNKİ      -> Adım 2'deki Google Drive linkinizi yapıştırın
3. Aynı klasördeki "Raporu_PDF_Guncelle.bat" dosyasına çift tıklayın,
   öğrenci numaranızı girip Enter'a basın.
4. Otomatik oluşan "<ogrencinumarasi>.pdf" (5 sayfa, şartnameye %100 uygun)
   dosyasını doğrudan KOÜ e-Destek sistemine yükleyin!

------------------------------------------------------------------------
KLASÖR İÇERİĞİ ÖZETİ:
------------------------------------------------------------------------
• 1_EDestek_Yuklenecek_Rapor_PDF/
    - ogrencino.pdf (5 sayfa resmi KOÜ TBL223 proje raporu)
    - SuppApp_Proje_Raporu_Duzenlenebilir.html
    - Raporu_PDF_Guncelle.bat (Tek tıkla PDF yenileyici)
• 2_Google_Drive_Yuklenecek_ZIP/
    - SuppApp_MustafaKilic_Proje_Paketi.zip (Google Drive'a yüklenecek paket)
• 3_Ekran_Goruntuleri_Ayrilmis_SS/
    - Kapak fotoğrafı, 512px Play Store ikonu, 8 gerçek ekran görüntüsü,
      ERD diyagramı ve Sistem Akış diyagramı (Ayrı klasör halinde)

Sunum öncesi hızlı hazırlık için:
Proje içindeki "docs/Sunum_ve_Kod_Hakimiyeti_Kamp_Rehberi.md" dosyasına göz atın!
Başarılar!
"""
    with open(os.path.join(LOCAL_PKG, "BENI_OKU_TESLIM_ADIMLARI.txt"), "w", encoding="utf-8") as f:
        f.write(readme_txt)

    # 5) Masaustune birebir kopyala
    if os.path.exists(DESKTOP_PKG):
        shutil.rmtree(DESKTOP_PKG)
    shutil.copytree(LOCAL_PKG, DESKTOP_PKG)

    # Ozet bilgi yazdir
    with zipfile.ZipFile(zip_path, "r") as zf:
        zip_entries = len(zf.namelist())
    print("=== TESLIM PAKETI BASARIYLA URETILDI ===")
    print(f"PDF Raporu     : {pdf_out} ({pdf_bytes // 1024} KB, {pages} sayfa)")
    print(f"Drive ZIP      : {zip_path} ({os.path.getsize(zip_path) / (1024*1024):.2f} MB, {zip_entries} dosya)")
    print(f"Ayrilmis SS    : {len(os.listdir(dir_ss))} PNG dosyasi")
    print(f"Proje Klasoru  : {LOCAL_PKG}")
    print(f"Masaustu Klasor: {DESKTOP_PKG}")


if __name__ == "__main__":
    build_package()
