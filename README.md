# SuppApp - Sporcu Takviye Gıdaları Mobil Uygulaması

Geliştirici: Mustafa Kılıç  
Üniversite: Kocaeli Üniversitesi - Teknoloji Fakültesi  
Bölüm: Bilişim Sistemleri Mühendisliği  
Ders: TBL223 Mobil Uygulama Geliştirme  

## Proje Hakkında

SuppApp, sporcu besinleri (protein tozu, kreatin, pre-workout, amino asit, vitamin, gainer ve sağlıklı atıştırmalıklar) için Kotlin ile geliştirilmiş bir Android mobil alışveriş ve mağaza yönetim uygulamasıdır.

Uygulamada kullanıcı girişi ve rol ayrımı (yönetici / müşteri) için Firebase Authentication, kullanıcı, ürün ve sipariş verilerinin saklanması için Google Cloud Firestore kullanılmıştır. Dış web servisi olarak Frankfurter API üzerinden güncel USD/TRY döviz kuru ve Open-Meteo API üzerinden şubelerin hava sıcaklığı bilgileri çekilmektedir. Cihazın GPS sensöründen alınan konum ile beş farklı mağaza şubesinin kullanıcıya olan uzaklığı Haversine formülüyle hesaplanarak listelenmektedir.

## Temel Özellikler

1. E-posta ve şifre ile kayıt olma, giriş yapma, şifre sıfırlama bağlantısı gönderme ve rol tabanlı menü gösterimi (Admin ve Müşteri ayrımı).
2. Kategori filtreleme, Türkçe karakter duyarsız ürün/marka arama, fiyata ve isme göre sıralama, liste veya ızgara görünümü seçimi.
3. Ürün detay ekranında seçilen gramaj ve aromaya göre değişen ambalaj fotoğrafları, servis başı fiyat hesabı, besin değerleri tablosu ve güncel dolar karşılığı gösterimi.
4. GPS konumu ile beş mağaza şubesinin (Sultanbeyli, İzmit, Kadıköy, Trabzon, Ankara) mesafeye göre sıralanması, şube hava sıcaklığı bilgisi, haritada yol tarifi ve telefonla arama kısayolları.
5. Alışveriş sepetinde adet güncelleme, toplam TL ve USD tutar hesabı ve siparişin Firestore veritabanına kaydedilmesi.
6. Kullanıcı profilinde ad-soyad, e-posta ve şifre güncelleme, sipariş onay durumu takibi ve hesabı dondurma (pasifleştirme) işlemi.
7. Yönetici panelinde yeni ürün ekleme, mevcut ürünlerin ad, açıklama, fiyat, stok ve fotoğraf bilgilerini düzenleme, ürünü satıştan kaldırma veya silme.
8. Yönetici sipariş ve kullanıcı ekranında bekleyen siparişleri onaylama, kayıtlı kullanıcıların bilgilerini güncelleme, hesap dondurma/aktifleştirme ve silme işlemleri.

## Kullanılan Teknolojiler

| Kütüphane / Araç | Sürüm | Kullanım Amacı |
|---|---|---|
| Kotlin ve AGP | 2.3.21 / 9.4.1 | Android uygulama geliştirme (minSdk 24, targetSdk 37) |
| Material Design 3 ve ViewBinding | 1.10.0 | Arayüz bileşenleri ve görünüm bağlama |
| Jetpack Navigation | 2.8.8 | Tek Activity üzerinde 8 Fragment arası ekran geçişleri |
| Firebase Auth ve Cloud Firestore | BOM 33.7.0 | Kimlik doğrulama ve NoSQL bulut veritabanı |
| Retrofit 2 ve Gson Converter | 2.11.0 | Döviz kuru ve hava durumu REST API istemcisi |
| Coil ve ViewPager2 | 2.7.0 / 1.1.0 | Ürün fotoğraflarını yükleme ve kaydırılabilir galeri |
| Android LocationManager | SDK 37 | GPS konum okuma ve mesafe hesaplama |
| JUnit 4 | 4.13.2 | Birim testleri |

## Uygulama Ekranları

1. `AuthFragment`: Giriş yapma, kayıt olma ve şifre sıfırlama ekranı.
2. `HomeFragment`: Ana vitrin, arama, sıralama ve filtreleme ekranı.
3. `ProductDetailFragment`: Ürün detay, fotoğraf galerisi ve canlı döviz kuru ekranı.
4. `StoresFragment`: Mağazalarımız, GPS mesafe sıralaması ve hava durumu ekranı.
5. `CartFragment`: Alışveriş sepeti ve sipariş oluşturma ekranı.
6. `ProfileFragment`: Profil bilgileri güncelleme, sipariş takibi ve hesap dondurma ekranı.
7. `AdminProductFragment`: Yönetici ürün ve stok yönetimi ekranı.
8. `AdminOrderUserFragment`: Yönetici sipariş onaylama ve kullanıcı yönetimi ekranı.

## Kurulum ve Çalıştırma

1. Projeyi klonlayın ve Android Studio ile açın.
2. `app/google-services.json` dosyasının proje dizininde bulunduğunu kontrol edin.
3. Derleme ve birim testlerini çalıştırmak için terminalden aşağıdaki komutu yürütün:

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
```

## Proje Dosyaları ve Belgeler

- Proje Raporu (PDF): [`docs/ogrencino.pdf`](docs/ogrencino.pdf)
- Proje Raporu (Markdown): [`docs/SuppApp_Proje_Raporu.md`](docs/SuppApp_Proje_Raporu.md)
- ERD ve Mimari Diyagramlar: [`docs/ERD_ve_Mimari_Diyagramlar.md`](docs/ERD_ve_Mimari_Diyagramlar.md)
- Veritabanı Yedeği (Firestore JSON): [`database_backup/suppapp_firestore_export.json`](database_backup/suppapp_firestore_export.json)
- Ekran Görüntüleri ve Diyagramlar: [`Ekran_Goruntuleri/`](Ekran_Goruntuleri/)
