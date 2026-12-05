# T.C. KOCAELİ ÜNİVERSİTESİ
## TEKNOLOJİ FAKÜLTESİ
### BİLİŞİM SİSTEMLERİ MÜHENDİSLİĞİ BÖLÜMÜ

---

# TBL223 MOBİL UYGULAMA GELİŞTİRME DERSİ PROJE RAPORU

**PROJE ADI:** SuppApp — Bulut Tabanlı, Konum Duyarlı ve Canlı Döviz Kuru Entegreli Sporcu Takviye Gıdaları Mobil E-Ticaret Platformu  
**HAZIRLAYAN:** Mustafa Kılıç  
**BÖLÜM:** Bilişim Sistemleri Mühendisliği  
**DERS KODU VE ADI:** TBL223 — Mobil Uygulama Geliştirme  
**DÖNEM:** 2026–2027 Güz Yarıyılı  

---

## ÖZET (ABSTRACT)

Günümüzde sporcu besinleri ve gıda takviyeleri (Whey Protein, Kreatin, Pre-Workout, Amino Asit ve Vitamin kompleksleri) pazarı hızla büyümekte; ancak kullanıcılar ürün seçerken farklı gramaj, servis başına düşen birim maliyet, aroma-ambalaj doğrulaması, döviz bazlı fiyat karşılaştırması ve en yakın fiziksel mağaza stok/konum erişimi konularında parçalı bir deneyim yaşamaktadır. Bu projede, Android platformu üzerinde **Kotlin** programlama dili, **Single-Activity Jetpack Navigation** mimarisi ve **Material Design 3** tasarım ilkeleri kullanılarak uçtan uca bulut tabanlı bir mobil e-ticaret ve mağaza yönetim uygulaması olan **SuppApp** geliştirilmiştir.

Uygulama; kimlik doğrulama ve rol tabanlı yetkilendirme (**Admin** ve **User**) için **Firebase Authentication**, gerçek zamanlı NoSQL veri saklama ve senkronizasyon için **Google Cloud Firestore** altyapısını kullanmaktadır. Bunun yanı sıra uygulama, iki bağımsız dış RESTful Web API servisi ile entegre edilmiştir: **(1) Frankfurter Currency REST API** üzerinden canlı USD/TRY döviz kuru çekilerek ürün detay ve sepet ekranlarında TL fiyatlarının yanında anlık Amerikan Doları karşılıkları hesaplanmakta; **(2) Open-Meteo Weather REST API** üzerinden ise fiziksel mağaza şubelerinin (İstanbul Sultanbeyli, Kocaeli İzmit, İstanbul Kadıköy, Trabzon Ortahisar ve Ankara Çankaya) anlık hava sıcaklığı verileri sunulmaktadır. Cihazın **GPS (Konum) Sensörü** ve **Haversine küresel trigonometri algoritması** kullanılarak kullanıcının mevcut koordinatlarına göre şubelerin kuş uçuşu mesafeleri kilometre cinsinden hesaplanmakta ve en yakından en uzağa otomatik sıralanmaktadır. Toplam 6 kategori, 54 gerçek ürün, 91 boyut varyantı ve 278 yüksek çözünürlüklü doğrulanmış ambalaj görseli ile SuppApp, hem son kullanıcılar hem de sistem yöneticileri için yüksek performanslı ve güvenilir bir mobil ticaret çözümü sunmaktadır.

**Anahtar Kelimeler:** Android, Kotlin, Mobil E-Ticaret, Firebase Authentication, Cloud Firestore, Retrofit 2, RESTful Web API, GPS Konum Servisleri, Haversine Algoritması, Material Design 3.

---

## 1. GİRİŞ

### 1.1. Problem Tanımı
Sporcu takviye gıdaları alışverişinde tüketicilerin karşılaştığı en temel sorunlardan biri, aynı ürünün farklı boyut (örneğin 400g, 908g, 1600g, 2270g) ve aroma (Çikolata, Bisküvi, Çilek, Muz, Tuzlu Karamel vb.) seçenekleri arasında toplam fiyat ile **servis başına düşen gerçek birim maliyetin (TL/Servis veya TL/Kapsül)** şeffaf biçimde karşılaştırılamamasıdır. Ayrıca birçok e-ticaret uygulamasında gramaj veya aroma değiştirildiğinde ürün görseli sabit kalmakta, kullanıcı seçtiği aromanın veya kutu boyutunun gerçek ambalajını ve besin değerleri etiketini görememektedir. İthal ham maddeye dayalı sporcu besinlerinde kullanıcıların fiyatları döviz (USD) bazında takip etme ihtiyacı ve ürünü fiziksel olarak teslim alabilecekleri en yakın şubeyi konum tabanlı bulma gereksinimi de mevcut platformlarda yeterince bütünleşik sunulmamaktadır.

### 1.2. Projenin Amacı ve Kapsamı
Bu çalışmanın amacı; Kocaeli Üniversitesi Teknoloji Fakültesi Bilişim Sistemleri Mühendisliği **TBL223 Mobil Uygulama Geliştirme** dersi kriterleri doğrultusunda, modern yazılım mühendisliği standartlarına uygun, bulut veritabanı, dış REST API servisleri ve donanım sensörü (GPS) ile entegre çalışan özgün bir Android mobil uygulama geliştirmektir.

Proje kapsamında gerçekleştirilen temel hedefler şunlardır:
1. **Gerçekçi ve Doğrulanmış Katalog Mimarisi:** Türkiye pazarında lider markalara (Proteinocean, Optimum Nutrition, Hardline Nutrition, Bigjoy Sports, HIQ Nutrition, Scitec, Olimp, Kingsize, Weider, Ocean) ait 54 ürünün her boyut ve aroma kombinasyonu için birebir gerçek ambalaj görsellerinin ve besin tablosu galerilerinin sunulması.
2. **Bulut Tabanlı Kimlik Doğrulama ve Rol Yönetimi:** Firebase Authentication ve Cloud Firestore ile kullanıcı kaydı, giriş, şifre sıfırlama, profil güncelleme, hesap dondurma (pasifleştirme) ve `admin` / `user` rol ayrımının gerçekleştirilmesi.
3. **Çift Dış REST API Entegrasyonu:** Retrofit 2 ve Gson kütüphaneleriyle hem canlı döviz kuru (USD/TRY) hem de şube lokasyonlarına ait canlı meteorolojik sıcaklık verilerinin asenkron olarak çekilmesi.
4. **GPS Sensörü ve Haversine Mesafe Hesaplama:** Kullanıcının cihaz konumundan 5 fiziksel şubeye olan uzaklığın hesaplanması ve harita yönlendirmesi.
5. **Yönetici (Admin) Paneli (CRUD ve Sipariş Onayı):** Yöneticilerin yeni ürün ekleyebilmesi, stok güncelleyebilmesi, müşteri siparişlerini onaylayabilmesi ve kayıtlı kullanıcıların aktiflik durumlarını denetleyebilmesi.

---

## 2. YÖNTEM VE SİSTEM MİMARİSİ

### 2.1. Yazılım Mimarisi ve Kullanılan Teknolojiler
SuppApp, Google tarafından önerilen modern Android uygulama geliştirme standartlarına uygun olarak **Single-Activity (`MainActivity`) + Çoklu Fragment** mimarisi üzerine inşa edilmiştir.

| Katman / Bileşen | Kullanılan Teknoloji ve Sürüm | Görevi ve Açıklaması |
|---|---|---|
| **Programlama Dili** | Kotlin 2.3.21 (JVM Target 11) | Null-safety, Coroutines/Callback uyumu, veri sınıfları (`data class`) |
| **Derleme Sistemi** | Gradle 9.6.0 & AGP 9.4.1 | Version Catalog (`libs.versions.toml`) tabanlı modüler bağımlılık yönetimi |
| **Arayüz Tasarımı** | Material Design 3 & ViewBinding | Ferah aydınlık tema, `CardView`, `TabLayout`, `ChipGroup`, `ViewPager2` |
| **Navigasyon** | Jetpack Navigation 2.8.8 | `NavHostFragment` ve rol duyarlı `BottomNavigationView` |
| **Bulut Kimlik Doğrulama** | Firebase Auth (BOM 33.7.0) | E-posta/Şifre tabanlı kayıt, giriş, oturum yönetimi ve şifre sıfırlama |
| **Bulut Veritabanı** | Cloud Firestore (BOM 33.7.0) | `users`, `orders` ve `products` koleksiyonlarında gerçek zamanlı NoSQL CRUD |
| **Ağ ve REST İstemcisi** | Retrofit 2.11.0 & Gson 2.11.0 | Frankfurter Döviz API ve Open-Meteo Hava Durumu API HTTP/JSON haberleşmesi |
| **Görsel Yükleme** | Coil 2.7.0 | `Size.ORIGINAL` ve donanım hızlandırmalı (`allowHardware`) yüksek netlikli CDN önbellekleme |
| **Konum ve Sensör** | Android `LocationManager` (GPS) | `ACCESS_FINE_LOCATION` ve `ACCESS_COARSE_LOCATION` ile gerçek zamanlı koordinat okuma |

### 2.2. Bulut Veritabanı Tasarımı ve Varlık-İlişki Diyagramı (ERD)
Cloud Firestore üzerinde veriler dört ana mantıksal koleksiyon/varlık yapısında modellenmiştir:
- **`users` Koleksiyonu:** Kullanıcının `uid` (Birincil Anahtar), `name`, `email`, `role` (`"admin"` veya `"user"`), `isActive` (Hesap aktif/dondurulmuş durumu) ve `createdAt` alanlarını tutar. Sistem ilk kez çalıştığında veritabanında yeterli kayıt yoksa `seedInitialDataIfNeeded()` fonksiyonu otomatik olarak 10 gerçekçi kullanıcı kaydını (1 Admin, 8 Aktif Müşteri, 1 Dondurulmuş Müşteri) buluta tohumlar.
- **`products` ve `ProductVariant` Yapısı:** Ürünlerin kategori, marka, açıklama, akordeon besin değerleri (`nutritionFacts`), aroma listesi ve alt boyut varyantlarını (`variants`) barındırır. Her varyant kendi fiyatına, servis başı maliyetine, özel ambalaj görseline (`imageUrl`), aroma-görsel haritasına (`flavorImages`) ve ek galeri görsellerine (`galleryImages`) sahiptir.
- **`orders` Koleksiyonu:** Müşterilerin onayladığı sepetlerin `id`, `userId`, `userName`, `items` (`OrderItem` dizisi), `totalPrice`, `status` (`"Bekliyor"` veya `"Onaylandı"`) ve `orderDate` bilgilerini saklar.
- **`stores` Yapısı:** SuppApp'in 5 fiziksel mağaza şubesinin (Sultanbeyli, İzmit, Kadıköy, Trabzon, Ankara) adres, çalışma saatleri, telefon ve GPS enlem/boylam (`latitude`, `longitude`) verilerini içerir.

```mermaid
erDiagram
    USERS ||--o{ ORDERS : "creates (1:N)"
    PRODUCTS ||--|{ PRODUCT_VARIANTS : "has_variants (1:N)"
    ORDERS ||--|{ ORDER_ITEMS : "contains_items (1:N)"
    PRODUCTS ||--o{ ORDER_ITEMS : "ordered_as (1:N)"

    USERS {
        string uid PK
        string name
        string email
        string role
        boolean isActive
        long createdAt
    }

    PRODUCTS {
        string id PK
        string name
        string brand
        string category
        double totalPrice
        string imageUrl
        string nutritionFacts
    }

    PRODUCT_VARIANTS {
        string name PK
        double price
        string pricePerServing
        string imageUrl
        map flavorImages
        list galleryImages
    }

    ORDERS {
        string id PK
        string userId FK
        string userName
        double totalPrice
        string status
        long orderDate
    }

    ORDER_ITEMS {
        string productId FK
        string productName
        string flavor
        string variant
        double price
        int quantity
    }

    STORES {
        int id PK
        string name
        string city
        string district
        double latitude
        double longitude
        double distanceKm
        double liveTempCelsius
    }
```

### 2.3. Dış REST Web API Servisleri ve GPS Sensör Entegrasyonu
Projede dış dünya ile canlı veri alışverişi yapan iki ayrı RESTful API servisi kullanılmıştır:

1. **Frankfurter Döviz Kuru API (`CurrencyApiService` & `CurrencyRepository`):**
   - **Uç Nokta (Endpoint):** `https://api.frankfurter.app/latest?from=USD&to=TRY`
   - **Çalışma Prensibi:** Uygulama ürün detay veya sepet ekranına girdiğinde Retrofit istemcisi üzerinden güncel USD/TRY kurunu asenkron olarak çeker ve bellek içi önbelleğe (`cachedRate`) yazar. İnternet bağlantısının kopması durumunda uygulamanın çökmesini önlemek amacıyla güvenli varsayılan kur (`50.43 TL`) devreye girer.
2. **Open-Meteo Hava Durumu API (`WeatherApiService` & `StoreRepository`):**
   - **Uç Nokta (Endpoint):** `https://api.open-meteo.com/v1/forecast?latitude={lat}&longitude={lon}&current_weather=true`
   - **Çalışma Prensibi:** Mağazalarımız ekranında listelenen her bir şubenin enlem ve boylam koordinatları için o andaki gerçek hava sıcaklığını (`temperature` °C) çeker ve şube kartı üzerinde canlı olarak gösterir.
3. **GPS Konum Sensörü ve Haversine Mesafe Algoritması:**
   - Kullanıcıdan çalışma zamanında (Runtime Permission) `ACCESS_FINE_LOCATION` izni alınarak `LocationManager` üzerinden cihazın GPS koordinatları okunur. Dünya'nın küresel eğriliğini hesaba katan **Haversine formülü** ile kullanıcının konumundan 5 şubeye olan mesafe kilometre cinsinden hesaplanır:
     $$a = \sin^2\left(\frac{\Delta\phi}{2}\right) + \cos(\phi_1)\cdot\cos(\phi_2)\cdot\sin^2\left(\frac{\Delta\lambda}{2}\right)$$
     $$d = 2 \cdot R \cdot \text{atan2}\left(\sqrt{a}, \sqrt{1-a}\right) \quad (R = 6371\text{ km})$$

### 2.4. Sistem Akış Diyagramı ve Pseudocode
Uygulamanın kimlik doğrulama, katalog gezintisi, döviz dönüşümü ve sipariş yönetimi akışı aşağıda modellenmiştir:

```mermaid
flowchart LR
    A["Giris / Kayit (AuthFragment)"] --> B{"isActive & Role?"}
    B -->|"Pasif (isActive=false)"| C["Giris Engellenir & Uyarilir"]
    B -->|"Aktif User"| D["Musteri Vitrini & Sepet"]
    B -->|"Aktif Admin"| E["Admin Paneli + Musteri Vitrini"]
    D --> F["Urun Detay (Boyut/Aroma Galerisi + Canli USD Kuru)"]
    D --> G["Magazalarimiz (GPS Mesafe + Canli Hava Durumu)"]
    F --> H["Sepet & Firestore Siparis Kaydi"]
    E --> I["Urun Ekleme / Siparis Onaylama / Kullanici Yonetimi"]
```

**Kritik Algoritma Pseudocode Özeti:**
```text
FUNCTION OnVariantOrFlavorSelected(product, variant, flavor):
    priceTRY <- variant.price
    usdRate <- CurrencyRepository.getUsdTryRateOrDefault(50.43)
    priceUSD <- priceTRY / usdRate
    
    UI.tvPrice.text <- Format("%.2f TL", priceTRY)
    UI.tvUsdPrice.text <- Format("≈ $%.2f USD (Canlı Kur: 1$ = %.2f ₺)", priceUSD, usdRate)
    UI.tvUnitCost.text <- "Servis Başı: " + variant.pricePerServing
    
    activeImage <- variant.flavorImages[flavor] OR variant.imageUrl OR product.imageUrl
    gallery <- [activeImage] + variant.galleryImages
    UI.viewPagerGallery.submitList(gallery)
    UI.viewPagerGallery.scrollToPage(0)
END FUNCTION
```

---

## 3. DENEYSEL SONUÇLAR VE UYGULAMA EKRANLARI

Uygulama toplam **8 ana etkileşimli ekrandan (Fragment)** oluşmakta olup tüm ekranlar `MainActivity` içerisindeki `NavHostFragment` ve `BottomNavigationView` ile yönetilmektedir:

### 3.1. Giriş, Kayıt ve Şifre Sıfırlama Ekranı (`AuthFragment`)
- **Tasarım ve İşlev:** Üst kısımda yer alan Material 3 `TabLayout` bileşeni ile kullanıcı **"Giriş Yap"** ve **"Kayıt Ol"** modları arasında kesintisiz geçiş yapar. Kayıt Ol sekmesine geçildiğinde **"Ad Soyad"** (`til_name`) alanı dinamik olarak açılır ve zorunlu doğrulamaya tabi tutulur.
- **Bulut Entegrasyonu:** Kayıt işleminde Firebase Auth üzerinde hesap açılırken eşzamanlı olarak Firestore `users/{uid}` koleksiyonuna kullanıcı belgesi yazılır. `admin@suppapp.com` e-postası ile giriş/kayıt yapan kullanıcıya otomatik olarak `"admin"` rolü atanır. **"Şifremi Unuttum?"** bağlantısı üzerinden gerçek Firebase şifre sıfırlama e-postası gönderilir.

### 3.2. Ana Vitrin, Arama ve Kategori Filtreleme Ekranı (`HomeFragment`)
- **Tasarım ve İşlev:** 2 sütunlu (`GridLayoutManager`) modern ürün kartları, marka rozetleri, fiyat, servis başı birim maliyet ve hızlı **"İncele"** butonları yer alır.
- **Dinamik Arama ve Kategoriler:** Üst arama çubuğu hem **ürün adına** hem de **marka adına** (Proteinocean, Optimum, Hardline, Bigjoy, HIQ vb.) göre anlık filtreleme yapar. Yatay kaydırılabilir kategori çipleri (**Tümü, Protein, Kreatin, Pre-Workout, Amino Asit, Vitamin**) tıklandığında liste otomatik olarak başa (`scrollToPosition(0)`) sarılarak ilgili kategorideki ürünleri listeler.

### 3.3. Ürün Detay, ViewPager2 Galeri ve Canlı Dolar Kuru Ekranı (`ProductDetailFragment`)
- **Boyut × Aroma Görsel Senkronizasyonu:** Kullanıcı `AutoCompleteTextView` açılır menüsünden ürün gramajını/boyutunu (örneğin 400g -> 1.6kg veya 908g -> 2270g) ya da yatay `RecyclerView` listesinden aromayı değiştirdiğinde, `ViewPager2` tabanlı fotoğraf galerisi anında ilk sayfaya dönerek o boyuta ve o aromaya ait gerçek ürün kutusunu yüksek çözünürlükte (`Size.ORIGINAL`) gösterir. Yan sayfalarda ise ürünün arka etiketi ve besin tablosu fotoğrafları kaydırılarak incelenebilir. Kapsül/tablet gibi aromasız ürünlerde aroma seçim kartı otomatik gizlenerek sade bir arayüz sunulur.
- **Canlı USD/TRY Gösterimi:** TL fiyatının hemen altında yeşil rozet içerisinde Frankfurter REST API'den alınan canlı kur ile hesaplanan Dolar karşılığı (`≈ $25.76 USD (Canlı Kur: 1$ = 50.43 ₺)`) anlık olarak güncellenir.
- **Akordeon Besin Değerleri:** Açılır/kapanır (`TransitionManager` animasyonlu) besin değerleri kartı ile porsiyon başı enerji, protein, BCAA, kreatin ve vitamin oranları madde işaretli olarak sunulur.

### 3.4. Mağazalarımız, GPS Mesafe ve Canlı Hava Durumu Ekranı (`StoresFragment`)
- **5 Gerçek Şube:** Uygulamada **SuppApp Sultanbeyli Şubesi (İstanbul)**, **SuppApp İzmit Şubesi (Kocaeli)**, **SuppApp Kadıköy Şubesi (İstanbul)**, **SuppApp Trabzon Şubesi (Ortahisar)** ve **SuppApp Ankara Çankaya Şubesi** yer almaktadır.
- **GPS ve Open-Meteo API:** Cihazın GPS sensöründen alınan konum ile her şubenin kullanıcıya olan mesafesi (örneğin `1.4 km uzaklıkta`) hesaplanıp en yakın şube en üstte listelenir. Her şube kartında Open-Meteo REST API'den çekilen canlı hava sıcaklığı (örneğin `18.5°C • Mağaza Açık`) ve Google Haritalar yol tarifi / telefonla arama kısayolları bulunur.

### 3.5. Alışveriş Sepeti ve Sipariş Oluşturma Ekranı (`CartFragment`)
- Sepete eklenen ürünlerin seçili aroma, gramaj, birim fiyat ve adet bilgileri listelenir. Kullanıcı adet arttırma/azaltma veya silme yaptığında hem toplam TL tutarı hem de alt bardaki **Canlı USD toplam karşılığı** dinamik olarak güncellenir.
- **"Siparişi Tamamla"** butonuna basıldığında sipariş kalemleri Cloud Firestore `orders` koleksiyonuna `"Bekliyor"` durumuyla kaydedilir ve sepet temizlenir.

### 3.6. Kullanıcı Profili ve Hesap Dondurma Ekranı (`ProfileFragment`)
- Giriş yapan kullanıcının Firestore'daki Ad Soyad, E-posta ve Rol (`KULLANICI` veya `YÖNETİCİ`) bilgileri canlı olarak yüklenir.
- **"Bilgileri Güncelle"** butonu ile kullanıcı adını Firestore ve Firebase Auth üzerinde güncelleyebilir.
- **"Hesabı Dondur (Pasifleştir)"** butonu tıklandığında onay diyaloğu açılır; onaylandığında kullanıcının Firestore belgesindeki `isActive` alanı `false` yapılır ve oturumu kapatılır. Dondurulmuş bir hesap tekrar giriş yapmaya çalıştığında sistem girişe izin vermez.

### 3.7. Yönetici (Admin) Ürün ve Envanter Yönetimi Ekranı (`AdminProductFragment`)
- Yalnızca `role == "admin"` olan kullanıcılarda alt navigasyon barında görünen **Admin** sekmesinden erişilir.
- Yönetici; ürün adı, marka, kategori, fiyat (TL), stok adedi ve açıklama girerek hem Firestore `products` koleksiyonuna hem de canlı uygulama vitrinine anında yeni ürün ekleyebilir veya mevcut ürünleri silebilir.

### 3.8. Yönetici (Admin) Sipariş Onaylama ve Kullanıcı Denetim Ekranı (`AdminOrderUserFragment`)
- Firestore `orders` koleksiyonundaki tüm müşteri siparişlerini canlı listeler. `"Bekliyor"` durumundaki siparişlerin yanındaki **"Onayla"** butonuna tıklandığında Firestore üzerindeki sipariş durumu anında `"Onaylandı"` olarak güncellenir.
- Alt bölümde ise Firestore `users` koleksiyonundaki 10+ kayıtlı kullanıcının ad, e-posta, rol (`admin`/`user`) ve hesap durumu (`Aktif` / `Dondurulmuş`) bilgileri yöneticinin denetimine sunulur.

---

## 4. SONUÇ VE KAZANIMLAR

Bu proje çalışmasında, Bilişim Sistemleri Mühendisliği disiplininin gerektirdiği modern mobil yazılım mimarisi, bulut bilişim (BaaS), RESTful Web servisleri, donanım sensörü programlama ve kullanıcı deneyimi (UI/UX) ilkeleri tek bir ticari ürün çatısı altında birleştirilmiştir.

**Elde Edilen Başlıca Teknik Kazanımlar:**
1. **Veri Tutarlılığı ve Otomatik Doğrulama:** PowerShell tabanlı özel denetim betiği (`scripts/verify_images.ps1`) geliştirilerek katalogdaki 278 benzersiz CDN görselinin HTTP 200 erişilebilirliği, minimum 600x600 piksel çözünürlük standardı ve varyantlar/aromalar arası kopya URL bulunmaması %100 başarı (0 hata, 0 uyarı) ile doğrulanmıştır.
2. **Gerçek Bulut ve Çift REST API Sinerjisi:** Firebase Auth & Firestore ile gerçek zamanlı çok kullanıcılı veri senkronizasyonu sağlanırken, Frankfurter ve Open-Meteo REST API'leri ile finansal ve meteorolojik dış veriler uygulamaya kazandırılmıştır.
3. **Birim Testleri ve Derleme Güvenilirliği:** JUnit 4 tabanlı birim testleri (`CurrencyUnitTest`, `FirebaseModelUnitTest`, `StoreRepositoryTest`) ile kur dönüşümü, Haversine mesafe hesaplama ve veri modelleri doğrulanmış; `:app:assembleDebug` ve `:app:testDebugUnitTest` görevleri sıfır hata ile tamamlanmıştır.

Gelecek çalışmalarda uygulamaya barkod okuyucu (CameraX & ML Kit) ile ürün tarama, Firebase Cloud Messaging (FCM) ile anlık sipariş bildirimleri ve sanal pos ödeme ağ geçidi entegrasyonunun eklenmesi planlanmaktadır.

---

## KAYNAKÇA

[1] Google Developers, "Guide to App Architecture — Android Jetpack," *Android Developers Documentation*, 2026. [Çevrimiçi]. Erişim: https://developer.android.com/topic/architecture  
[2] Firebase, "Firebase Authentication & Cloud Firestore Documentation for Android," *Google Cloud Platform*, 2026. [Çevrimiçi]. Erişim: https://firebase.google.com/docs/android/setup  
[3] Square Inc., "Retrofit — A type-safe HTTP client for Android and Java," 2026. [Çevrimiçi]. Erişim: https://square.github.io/retrofit/  
[4] Frankfurter API, "Open-Source Foreign Exchange Rates and Currency Conversion REST API," 2026. [Çevrimiçi]. Erişim: https://www.frankfurter.app/docs/  
[5] Open-Meteo, "Free Open-Source Weather Forecast API for Non-Commercial Use," 2026. [Çevrimiçi]. Erişim: https://open-meteo.com/en/docs  
[6] C. C. Robusto, "The Cosine-Haversine Formula," *The American Mathematical Monthly*, cilt 64, no. 1, s. 38–40, 1957.  
[7] Material Design, "Material Design 3 Guidelines and Components for Android," *Google Design*, 2026. [Çevrimiçi]. Erişim: https://m3.material.io/  
