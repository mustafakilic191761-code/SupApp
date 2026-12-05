# 🏋️‍♂️ SuppApp — Bulut Tabanlı, Konum Duyarlı ve Canlı Döviz Kuru Entegreli Sporcu Takviye Gıdaları Mobil Uygulaması

**Geliştirici:** Mustafa Kılıç  
**Üniversite:** T.C. Kocaeli Üniversitesi — Teknoloji Fakültesi  
**Bölüm:** Bilişim Sistemleri Mühendisliği  
**Ders:** TBL223 — Mobil Uygulama Geliştirme  
**Platform:** Android (Kotlin, Material Design 3, Firebase, Retrofit 2, GPS)  

---

## 📌 Proje Özeti

**SuppApp**, sporcu takviye gıdaları (*Protein, Kreatin, Pre-Workout, Amino Asit, Vitamin, Gainer ve Sağlıklı Atıştırmalık*) sektörüne özel geliştirilmiş uçtan uca bulut tabanlı bir Android mobil e-ticaret ve mağaza yönetim uygulamasıdır.

Uygulama; **Firebase Authentication** ve **Google Cloud Firestore NoSQL** altyapısı ile gerçek zamanlı çok kullanıcılı kimlik doğrulama ve rol tabanlı erişim (**Admin** / **User**) sunarken, **Retrofit 2** üzerinden iki farklı dış REST Web API'ye bağlanır (**Frankfurter Canlı USD/TRY Döviz Kuru API** ve **Open-Meteo Canlı Hava Durumu API**) ve cihazın **GPS Donanım Sensörü** ile **Haversine** küresel mesafe algoritmasını kullanarak en yakın fiziksel mağaza şubelerini listeler.

---

## ✨ Öne Çıkan Özellikler

- **🔐 Rol Tabanlı Yetkilendirme (Admin vs. Müşteri):** Firebase Authentication ile kayıt, giriş, şifre sıfırlama e-postası gönderme, profil güncelleme (Ad Soyad, E-posta, Şifre) ve hesap dondurma (`isActive = false`) mekanizması. Yalnızca `role == "admin"` kullanıcılarına açılan tam yetkili Yönetici Paneli.
- **🎨 Dinamik Aroma Renk & HIQ Tarzı Stüdyo Arka Plan Motoru:** Seçilen aromaya göre (*Muz 🍌, Birthday Cake 🎂, Çilek 🍓, Çikolata 🍫, Yeşil Elma 🍏, Karpuz 🍉, Freezy Cola 🧊 vb.*) tipografi renkleri, rozetler ve ürün arkasındaki 3 katmanlı stüdyo atmosferi (`AromaBackdropDrawable`) anında değişir. Düz beyaz arka planlı JPEG görselleri çalışma zamanında `WhiteBackgroundRemoverTransformation` (BFS flood-fill) ile 0 GC olarak dekupe edilir.
- **💱 1. Dış REST Web API — Canlı Dolar Kuru (Frankfurter API):** Ürün detay ve sepet ekranlarında seçilen gramaj/adet değiştikçe TL fiyatlarının anlık Amerikan Doları karşılığı (`≈ $XX.XX USD`) canlı kur üzerinden hesaplanır.
- **📍 GPS Donanım Sensörü & 2. Dış REST Web API (Open-Meteo Hava Durumu):** Cihaz GPS sensörü ve Haversine algoritması ile **5 fiziksel şubenin** (*İstanbul Sultanbeyli, Kocaeli İzmit, İstanbul Kadıköy, Trabzon Ortahisar, Ankara Çankaya*) kullanıcıya olan mesafesi (km) hesaplanıp en yakından en uzağa sıralanır; her şubenin canlı hava sıcaklığı (`°C`) kart üzerinde gösterilir.
- **🔎 Gelişmiş Arama, Sıralama, Filtreleme & Grid/Liste Görünümü:** Türkçe karakter duyarsız çok kelimeli arama (180ms debounce), 5 seçenekli sıralama, marka/fiyat/stok filtresi ve tek tuşla 2 sütunlu Grid / 1 sütunlu Liste geçişi.
- **📦 Tam Yetkili Yönetici (Admin) CRUD Paneli:** Ürün ekleme, düzenleme (ad, açıklama, fiyat, stok, fotoğraf ekleme/güncelleme/silme), satışa sunma/satıştan kaldırma (stok kontrolü), ürün silme; müşteri siparişlerini `"Bekliyor" -> "Onaylandı"` yapma ve 10+ kayıtlı kullanıcıyı yönetme (ad/e-posta güncelleme, hesap dondurma/aktifleştirme, silme).

---

## 🛠️ Kullanılan Teknolojiler ve Kütüphaneler

| Kütüphane / Teknoloji | Sürüm | Kullanım Amacı |
|---|---|---|
| **Kotlin & Android Gradle Plugin** | Kotlin 2.3.21 / AGP 9.4.1 | Modern, null-safe Android uygulama geliştirme ve derleme |
| **Material Design 3 & ViewBinding** | Material 1.10.0 | Ferah aydınlık arayüz (Light Theme), tip-güvenli görünüm erişimi |
| **Jetpack Navigation Component** | 2.8.8 | Single-Activity (`MainActivity`) üzerinde 8 Fragment arası navigasyon |
| **Firebase BOM, Auth & Firestore** | BOM 33.7.0 / GMS 4.4.2 | Bulut kimlik doğrulama, rol yönetimi ve NoSQL veritabanı |
| **Retrofit 2 & Gson Converter** | 2.11.0 | Frankfurter Döviz API & Open-Meteo Hava Durumu REST API istemcisi |
| **Coil Image Loader** | 2.7.0 | Asenkron CDN görsel yükleme, önbellekleme ve beyaz fon dekupe (`Transformation`) |
| **ViewPager2** | 1.1.0 | Ürün detayında kaydırılabilir çoklu ambalaj ve besin tablosu galerisi |
| **Android `LocationManager` (GPS)** | Android SDK 37 (`minSdk 24`) | Cihaz GPS sensöründen canlı enlem/boylam okuma ve Haversine mesafe hesabı |
| **JUnit 4 & Espresso** | JUnit 4.13.2 / Espresso 3.7.0 | Birim testleri (`AuthAndCatalogRoleTest`, `StoreRepositoryTest`, `CurrencyUnitTest`, `FirebaseModelUnitTest`) |

---

## 📱 Uygulama Ekranları (8 Ana Ekran)

1. **`AuthFragment` (Giriş, Kayıt & Şifre Sıfırlama):** Material 3 sekmeli Giriş/Kayıt ekranı, şifre sıfırlama, Türkçe hata çevirmeni ve tek tıkla Hızlı Admin / Müşteri Demo Girişi.
2. **`HomeFragment` (Vitrin, Arama, Sırala & Filtrele):** 8 kategori çipi, 180ms debounce Türkçe duyarsız arama, sıralama/filtreleme diyalogları ve Grid/Liste görünümü.
3. **`ProductDetailFragment` (Ürün Detay, Galeri & Canlı USD Kuru):** Boyut × Aroma dinamik fotoğraf galerisi (`ViewPager2`), HIQ tarzı aroma arka planı, servis başı maliyet, canlı USD kuru, akordeon besin değerleri ve stok kontrolü.
4. **`StoresFragment` (Mağazalarımız, GPS & Hava Durumu):** 5 fiziksel şube, GPS tabanlı Haversine mesafe sıralaması, *"⭐ Size En Yakın Şube"* vurgusu, Open-Meteo canlı sıcaklık, Haritada Yol Tarifi ve Telefonla Arama kısayolları.
5. **`CartFragment` (Alışveriş Sepeti):** Seçili aroma/gramaj ambalajlı sepet kalemleri, adet yönetimi, canlı USD toplam tutar ve Firestore sipariş oluşturma.
6. **`ProfileFragment` (Profil, Sipariş Takibi & Hesap Dondurma):** Baş harfli profil kartı, Ad Soyad / E-posta / Şifre güncelleme, şifre sıfırlama e-postası, canlı sipariş durum takibi (*Bekliyor / Onaylandı*) ve hesap dondurma.
7. **`AdminProductFragment` (Admin Ürün CRUD Yönetimi):** Yeni ürün ekleme, seçili ürünün adını/açıklamasını/fiyatını/stokunu/fotoğrafını canlı önizleme ile güncelleme, satışa açma/kapatma ve silme.
8. **`AdminOrderUserFragment` (Admin Sipariş & Kullanıcı Yönetimi):** Müşteri siparişlerini canlı onaylama ve 10+ kayıtlı kullanıcının bilgilerini güncelleme, dondurma/aktifleştirme veya silme.

---

## 🗄️ Firebase Cloud Firestore Veritabanı Yapısı

Bulut veritabanı şeması ve eksiksiz JSON yedeği [`database_backup/suppapp_firestore_export.json`](database_backup/suppapp_firestore_export.json) dosyasında yer almaktadır:

- **`users/{uid}`:** `uid`, `name`, `email`, `role` (`"admin"` | `"user"`), `isActive` (`true` | `false`), `createdAt`
- **`products/{productId}`:** `id`, `name`, `brand`, `category`, `tag`, `stock`, `totalPrice`, `imageUrl`, `description`, `nutritionFacts`, `flavors`, `variants`
- **`orders/{orderId}`:** `id`, `userId`, `userName`, `items`, `totalPrice`, `status` (`"Bekliyor"` | `"Onaylandı"`), `orderDate`
- **`stores/{storeId}`:** `id`, `name`, `city`, `district`, `address`, `latitude`, `longitude`, `phone`, `workingHours`

---

## 🚀 Kurulum ve Çalıştırma

1. Depoyu klonlayın ve **Android Studio** (JDK 25 / JBR uyumlu) ile açın.
2. Firebase konsolundan alınan `google-services.json` dosyasının `app/` dizininde bulunduğundan emin olun.
3. Terminal üzerinden derleme ve birim testlerini çalıştırın:
   ```powershell
   .\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
   ```
4. Katalogdaki tüm 280+ görsel URL'sini ve tutarlılık kurallarını denetlemek için doğrulama betiğini çalıştırın:
   ```powershell
   powershell -ExecutionPolicy Bypass -File scripts/verify_images.ps1
   ```

---

## 📚 Proje Dokümantasyonu ve Akademik Teslimatlar

- 📄 **Resmi Proje Raporu (KOÜ TBL223):** [`docs/SuppApp_Proje_Raporu.md`](docs/SuppApp_Proje_Raporu.md)
- 📊 **ERD, Akış Diyagramları ve Pseudocode:** [`docs/ERD_ve_Mimari_Diyagramlar.md`](docs/ERD_ve_Mimari_Diyagramlar.md)
- 🎓 **Sunum ve Kod Hakimiyeti Kamp Rehberi:** [`docs/Sunum_ve_Kod_Hakimiyeti_Kamp_Rehberi.md`](docs/Sunum_ve_Kod_Hakimiyeti_Kamp_Rehberi.md)
- 💾 **Cloud Firestore NoSQL JSON Yedeği:** [`database_backup/suppapp_firestore_export.json`](database_backup/suppapp_firestore_export.json)
