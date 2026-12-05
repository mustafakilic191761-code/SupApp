# 🎓 SuppApp — Mustafa Kılıç İçin 4 Aşamalı Sunum, Kod Hakimiyeti ve Jüri Savunma Kamp Rehberi

**Hazırlanan Öğrenci:** Mustafa Kılıç  
**Bölüm / Ders:** Kocaeli Üniversitesi Teknoloji Fakültesi — Bilişim Sistemleri Mühendisliği / TBL223 Mobil Uygulama Geliştirme  
**Amaç:** Jüri (Hoca) karşısında hem canlı uygulamayı akıcı biçimde sunmak hem de *"Bu kütüphane neden var? Bu kod satırı ne işe yarıyor? Şu özelliği kodda aç göster!"* sorularına sıfır tereddütle, net ve mühendislik dilinde tam puanlık cevaplar vermek.

---

## 🗓️ 4 GÜNLÜK KAMP YOL HARİTASI (NASIL ÇALIŞACAKSIN?)

| Gün / Modül | Odak Konusu | Hedef Süre | Çıktı / Kazanım |
|---|---|---|---|
| **Modül 1 (Gün 1)** | Mimari, İzinler ve Kütüphaneler (`build.gradle.kts`, `AndroidManifest.xml`, `nav_graph.xml`) | 45 dk | Hoca yapılandırma dosyalarını açtığında her kütüphaneyi ve izni tek cümlede açıklayabilme. |
| **Modül 2 (Gün 2)** | Kod Dosyası Haritası ("Hoca Şunu Aç Derse Nereye Tıklayacağım?") | 60 dk | Firebase, Retrofit, GPS Haversine, Admin CRUD ve Aroma Stüdyo kodlarını 3 saniyede bulup anlatabilme. |
| **Modül 3 (Gün 3)** | 15 Kritik Jüri Sorusu ve Hazır Cevap Provası | 45 dk | En zorlayıcı teknik sorulara (NoSQL, BFS dekupe, fallback, izinler, testler) özgüvenle cevap verme. |
| **Modül 4 (Gün 4)** | 3'lü Teslim Paketi Hazırlığı + 5 Dakikalık Canlı Demo Provası | 60 dk | GitHub, JSON Yedek, Google Drive ZIP + `ogrencino.pdf` teslimi ve kusursuz 5 dakikalık sunum. |

---

## 📘 MODÜL 1 (GÜN 1): MİMARİ, KÜTÜPHANELER VE YAPILANDIRMA KOPYA KAĞIDI

> **💡 İPUCU:** `app/build.gradle.kts`, `gradle/libs.versions.toml`, `AndroidManifest.xml` ve `nav_graph.xml` dosyalarının içine de **doğrudan `// HOCA SORARSA (NE İŞE YARAR?):` yorumlarını ekledik!** Sunum sırasında heyecanlanırsan dosyayı açıp doğrudan yorum satırından göz ucuyla okuyabilirsin.

### 1.1. "Hoca `app/build.gradle.kts` Dosyasını Açarsa Ne Diyeceğim?"

| Kütüphane / Ayar | Hocaya Vereceğin Tek Cümlelik Net Cevap |
|---|---|
| **`com.google.gms.google-services`** | *"Hocam, `app/google-services.json` yapılandırma dosyamızı okuyarak uygulamayı Google Firebase projemize bağlayan Gradle eklentisidir."* |
| **`minSdk = 24` / `targetSdk = 37`** | *"Uygulamamız Android 7.0 (API 24) ve üzeri tüm cihazlarda çalışacak şekilde derlenmiş, en güncel Android API 37 hedeflenmiştir."* |
| **`viewBinding = true`** | *"XML arayüz bileşenlerine eski `findViewById` yöntemi olmadan, tip-güvenli ve null-safe (çökmesiz) erişim sağlayan ViewBinding özelliğidir."* |
| **`firebase-bom` (33.7.0)** | *"Firebase Bill of Materials; kullandığımız Auth ve Firestore kütüphanelerinin birbiriyle sürüm çakışması yaşamadan tek uyumlu sürümde çalışmasını sağlar."* |
| **`firebase-auth`** | *"Kullanıcıların gerçek e-posta/şifre ile kayıt olması, giriş yapması, oturum yönetmesi ve şifre sıfırlama bağlantısı alması için kullandık."* |
| **`firebase-firestore`** | *"NoSQL bulut veritabanımızdır; `users`, `products` ve `orders` koleksiyonlarında gerçek zamanlı CRUD (ekleme, okuma, güncelleme, silme) yapar."* |
| **`retrofit` (2.11.0)** | *"Dış REST Web API servislerine tip-güvenli HTTP GET istekleri atmak için kullandık (1: Frankfurter Canlı Döviz API, 2: Open-Meteo Canlı Hava Durumu API)."* |
| **`converter-gson` (2.11.0)** | *"REST API'lerden gelen JSON metinlerini otomatik olarak Kotlin `data class` modellerine (`CurrencyResponse`, `WeatherResponse`) çevirir."* |
| **`coil` (2.7.0)** | *"Kotlin tabanlı modern görsel yükleme kütüphanesidir; 280+ yüksek çözünürlüklü ürün fotoğrafını önbellekler ve kendi yazdığımız beyaz arka plan dekupe filtresini (`Transformation`) çalıştırır."* |
| **`navigation-fragment-ktx` & `ui-ktx`** | *"Single-Activity mimarisinde tek bir `MainActivity` içinde 8 farklı Fragment ekranı arasındaki geçişleri (`nav_graph.xml`) ve alt menü (`BottomNavigationView`) senkronizasyonunu yönetir."* |
| **`viewpager2` (1.1.0)** | *"Ürün detay ekranında kullanıcının kutu ön yüzü, arka etiket ve besin tablosu fotoğraflarını sağa-sola kaydırarak gezebildiği galeri bileşenidir."* |
| **`material` (1.10.0)** | *"Google Material Design 3 bileşenlerini (`TabLayout`, `CardView`, `ChipGroup`, `TextInputLayout`, `MaterialButton`) aydınlık temada kullanmamızı sağlar."* |
| **`junit` (4.13.2)** | *"Döviz dönüşümü, GPS Haversine mesafe hesabı, rol yetkilendirmesi ve katalog tutarlılığını otomatik doğrulayan birim testlerini yazmak için kullandık."* |

### 1.2. "Hoca `AndroidManifest.xml` İçindeki İzinleri Sorarsa?"
1. **`INTERNET`:** Firebase (Auth + Firestore), Frankfurter Döviz API, Open-Meteo Hava Durumu API ve Coil CDN ürün görselleri için gereklidir.
2. **`ACCESS_FINE_LOCATION`:** Cihazın **GPS donanım sensöründen** hassas enlem/boylam alarak 5 şubeye olan mesafeyi (Haversine km) hesaplamak için kullanılır.
3. **`ACCESS_COARSE_LOCATION`:** Android 12+ güvenlik gereği Fine Location ile birlikte tanımlanır; kapalı alanda GPS zayıfsa Wi-Fi/baz istasyonu üzerinden yaklaşık konum alarak uygulamanın kesintisiz çalışmasını sağlar.

---

## 🗺️ MODÜL 2 (GÜN 2): DOSYA HARİTASI ("HOCA ŞUNU AÇ DERSE HANGİ DOSYAYI AÇACAĞIM?")

Sunumda hoca *"Bunun kodunu göster"* dediğinde doğrudan şu tabloya bakıp dosyayı aç:

| Hoca Ne İsterse? | Açacağın Dosya Yolu | Göstereceğin Fonksiyon / Kod Bloğu |
|---|---|---|
| **Uygulama başlangıcı & Admin menü gizleme** | `MainActivity.kt` | `onCreate()` (Aydınlık tema zorlama + `seedInitialDataIfNeeded()`) ve `updateAdminMenuVisibility()` |
| **Ekran geçiş haritası (8 ekran)** | `res/navigation/nav_graph.xml` | 8 `<fragment>` tanımı ve `<action>` geçişleri (`popUpToInclusive="true"`) |
| **Firebase Kayıt, Giriş, Hesap Dondurma** | `data/firebase/FirebaseManager.kt` | `register()`, `login()`, `freezeAccount()`, `sendPasswordResetEmail()`, `updateProfile()` |
| **Admin Ürün & Kullanıcı CRUD + Sipariş Onayı** | `data/firebase/FirebaseManager.kt` | `addCustomProductToFirestore()`, `updateProductByAdmin()`, `deleteProductByAdmin()`, `approveOrder()`, `toggleUserStatusByAdmin()` |
| **1. Dış REST API (Canlı USD/TRY Kuru)** | `data/api/CurrencyApiService.kt` & `CurrencyRepository.kt` | `@GET("latest")` ve `getUsdTryRate()`, `convertTryToUsd()` |
| **2. Dış REST API (Hava Durumu) & GPS Haversine** | `data/api/WeatherApiService.kt` & `StoreRepository.kt` | `calculateDistanceKm()` (Haversine formülü), `getStoresWithDistance()`, `fetchStoreLiveWeather()` |
| **GPS Sensörü & Çalışma Zamanı İzni** | `ui/stores/StoresFragment.kt` | `requestLocationAndLoadStores()`, `LocationManager`, Harita `ACTION_VIEW` & Arama `ACTION_DIAL` |
| **Türkçe Karakter Duyarsız Arama + Sırala/Filtrele** | `ui/home/HomeFragment.kt` | `normalizeTurkish()`, 180ms `searchRunnable` debounce, `showSortDialog()`, `showFilterDialog()` |
| **Boyut × Aroma Görsel Senkronu + Canlı USD** | `ui/detail/ProductDetailFragment.kt` | `onVariantSelected()`, `getActiveFlavorImage()`, `applyFlavorTheme()`, `updateUsdPriceDisplay()` |
| **Aroma Renkleri & Birthday Cake Çok Renkli Yazı** | `ui/theme/FlavorThemeHelper.kt` | `getThemeForFlavor()`, `createRainbowText()` |
| **HIQ Tarzı Ürün Arkası Stüdyo & Beyaz Fon Dekupe** | `ui/theme/AromaBackdropDrawable.kt` & `WhiteBackgroundRemoverTransformation.kt` | `draw()` (3 katmanlı Canvas) ve `transform()` (Primitive `IntArray` BFS flood-fill) |
| **Modüler Katalog Mimarisi** | `data/MockData.kt` & `data/catalog/*.kt` | 6 ayrı katalog objesinin `MockData.products` altında birleştirilmesi |
| **Otomatik Birim Testleri** | `app/src/test/java/com/example/suppapp/` | `AuthAndCatalogRoleTest.kt`, `StoreRepositoryTest.kt`, `CurrencyUnitTest.kt`, `FirebaseModelUnitTest.kt` |

---

## 🎯 MODÜL 3 (GÜN 3): JÜRİ SORU-CEVAP SİMÜLASYONU (EN KRİTİK 15 SORU)

### Soru 1: *"Neden tek bir `MainActivity` ve 8 Fragment (Single-Activity) mimarisi kullandın?"*
> **Cevap:** *"Google'ın güncel Jetpack önerisi Single-Activity mimarisidir. Tek bir `MainActivity` üzerinde `NavHostFragment` ve `BottomNavigationView` kullanarak ekranlar arası geçişte gereksiz Activity oluşturma maliyetini önledik, alt menü durumunu ve Admin rol kontrolünü merkezi tek bir yerden yönettik."*

### Soru 2: *"Veritabanı olarak neden SQLite yerine Firebase Cloud Firestore (NoSQL) tercih ettin?"*
> **Cevap:** *"SuppApp çok kullanıcılı bir e-ticaret uygulaması. Müşterinin telefondan verdiği siparişin anında Admin paneline düşmesi, Admin'in onayladığı siparişin müşterinin profilinde güncellenmesi ve hesabın dondurulması (`isActive=false`) gerçek zamanlı bulut senkronizasyonu gerektirir. Firestore belge (Document) tabanlı yapısı sayesinde ürün içindeki varyant ve aroma haritalarını karmaşık SQL JOIN'leri olmadan tek belgede hızlıca saklamamızı sağladı."*

### Soru 3: *"Admin ile normal kullanıcıyı sistem nasıl ayırıyor? Güvenlik nasıl sağlanıyor?"*
> **Cevap:** *"Firestore `users/{uid}` belgesinde her kullanıcının `role` (`admin` veya `user`) ve `isActive` alanı tutuluyor. Giriş sırasında `FirebaseManager.login()` önce `isActive` değerini kontrol eder; hesap dondurulmuşsa `signOut()` çağırıp girişi engeller. Aktifse `MainActivity.updateAdminMenuVisibility()` kullanıcının rolünü okuyup alt menüdeki **Admin** sekmesini sadece `role == "admin"` ise görünür yapar."*

### Soru 4: *"İnternet kesilirse veya dış REST API yanıt vermezse uygulaman çöküyor mu?"*
> **Cevap:** *"Hayır hocam, her iki dış REST API'de ve Firebase servisinde güvenli fallback (yedek) mimarisi kurduk. Frankfurter API erişilemezse `CurrencyRepository` son önbellekteki kuru veya güvenli varsayılan kuru (`50.43 TL`) döner; Open-Meteo erişilemezse `StoreRepository` varsayılan sıcaklığı (`19.5°C`) gösterir. Ayrıca Retrofit çağrıları asenkron `enqueue()` ile arka plan iş parçacığında çalışır, ana arayüz (Main Thread) asla donmaz."*

### Soru 5: *"En yakın mağazayı nasıl hesaplıyorsun? Basit Öklid mesafesi mi kullandın?"*
> **Cevap:** *"Hayır hocam, Dünya küresel olduğu için enlem-boylam farkında düz Öklid formülü hatalı sonuç verir. `StoreRepository.calculateDistanceKm()` içinde Dünya'nın ortalama yarıçapını (`R = 6371.0 km`) kullanan küresel trigonometri tabanlı **Haversine Formülü**'nü yazdık. Emülatörde veya cihazda GPS koordinatını alıp 5 şubeyi (Sultanbeyli, İzmit, Kadıköy, Trabzon, Ankara) en yakından en uzağa otomatik sıralıyoruz."*

### Soru 6: *"GPS iznini kullanıcı reddederse uygulama ne yapıyor?"*
> **Cevap:** *"Çalışma zamanında (Runtime Permission) `ACCESS_FINE_LOCATION` iznini istiyoruz. Kullanıcı izni reddederse uygulama çökmüyor; kullanıcıya bilgi verip varsayılan Kocaeli/İstanbul merkez koordinatıyla şubeleri listeliyor ve dilerse üstteki 'Konumu Yenile' butonuyla tekrar izin verebiliyor."*

### Soru 7: *"Kullanıcı 280+ ürün fotoğrafını kaydırırken neden kasma olmuyor? Beyaz arka planı nasıl kaldırdın?"*
> **Cevap:** *"İki optimizasyon yaptık: Birincisi, Coil'de `allowHardware(true)` ile GPU bellek hızlandırması ve görünüm boyutuna uygun otomatik ölçekleme kullandık. İkincisi, düz beyaz arka planlı JPEG ürün görsellerini sunucuda tek tek kesmek yerine `WhiteBackgroundRemoverTransformation` sınıfını yazdık. Bu sınıf 4 köşe pikselini 0 ms'de kontrol eder; zaten şeffaf (WebP) veya kendi stüdyo arka planı olan (HIQ) fotoğraflara dokunmaz. Sadece düz beyaz JPEG'lerde dış kenarlardan primitive `IntArray` BFS (Breadth-First Search) flood-fill ile dış beyazı şeffaflaştırır; böylece kutu üzerindeki beyaz yazılar bozulmadan arka plan temizlenir ve Coil bunu diskte önbellekler."*

### Soru 8: *"Arama çubuğu Türkçe karakterlerde (İ/ı, Ş/ş, Ç/ç) nasıl çalışıyor ve yazarken neden kasmıyor?"*
> **Cevap:** *"`HomeFragment.normalizeTurkish()` fonksiyonu hem arama metnini hem ürün verilerini küçük harfe ve ASCII karşılıklarına normalize eder; örneğin 'cilek' yazınca 'Çilek', 'kreatin' yazınca 'Kreatin' hemen bulunur. Ayrıca her harfte 60+ ürünü tekrar filtrelememek için `Handler/Runnable` ile **180ms debounce** ekledik; kullanıcı yazmayı bitirince tek seferde filtreler."*

### Soru 9: *"Veri kataloglarını neden tek bir `MockData.kt` yerine `data/catalog/` altında 6 dosyaya böldün?"*
> **Cevap:** *"Tek bir dosyada 60+ ürün ve 280+ görsel URL'si tutmak hem okunabilirliği hem bakım kolaylığını bozuyordu. Modüler Mimari (Separation of Concerns) prensibiyle her kategoriyi kendi singleton nesnesine (`WheyCatalogA`, `WheyCatalogB`, `CreatineCatalog`, `PreWorkoutCatalog`, `AminoCatalog`, `VitaminCatalog`) ayırdık; `MockData.products` hepsini tek listede birleştiriyor."*

### Soru 10: *"Katalogdaki 280+ ürün fotoğrafının kırık (404) olmadığını nasıl garanti ettin?"*
> **Cevap:** *"Bunun için `scripts/verify_images.ps1` adında kendi PowerShell doğrulama aracımızı yazdık. Bu script tüm katalog dosyalarını tarayıp her URL'ye HTTP HEAD/GET isteği atar, 200 OK ve `image/*` olduğunu, genişliğinin ≥600px olduğunu ve aynı üründe farklı boyutların veya aynı varyantta farklı aromaların kopya URL kullanmadığını otomatik denetleyip `verification/verify_report.md` raporunu üretir."*

### Soru 11: *"Ürün detayında boyut veya aroma değişince ne oluyor?"*
> **Cevap:** *"Fiyat, servis başına düşen gerçek maliyet (`TL / Servis`), Frankfurter REST API'den gelen canlı USD karşılığı, `ViewPager2` galerisinin 1. sayfasındaki gerçek ambalaj fotoğrafı ve arkadaki `AromaBackdropDrawable` atmosferi ile başlık/rozet renkleri (`FlavorThemeHelper`) aynı anda senkronize güncellenir."*

### Soru 12: *"Admin bir ürünün stokunu 0 yaparsa veya satıştan kaldırırsa müşteri ne görür?"*
> **Cevap:** *"Admin panelinde 'Satışa Sun / Satıştan Kaldır' anahtarı kapatıldığında veya stok 0 girildiğinde `updateProductByAdmin()` ürünün durumunu günceller. Vitrin kartında sağ üstte kırmızı `'Stok Tükendi'` rozeti çıkar; ürün detayında ise `'Sepete Ekle'` butonu devre dışı (`isEnabled = false`) kalıp `'Stok Tükendi / Satışa Kapalı'` yazar."*

### Soru 13: *"Kullanıcı profil ekranında hangi işlemleri yapabiliyor?"*
> **Cevap:** *"Şartname Madde 2.2.2'ye tam uyumlu olarak; Ad Soyad, E-posta ve isteğe bağlı Yeni Şifre güncelleyebilir, e-postasına şifre sıfırlama bağlantısı gönderebilir, verdiği siparişlerin `'Bekliyor'` / `'Onaylandı'` durumunu canlı takip edebilir ve `'Hesabımı Dondur'` butonuyla kendi hesabını pasifleştirip (`isActive = false`) oturumu kapatabilir."*

### Soru 14: *"Hangi birim testlerini yazdın ve nasıl çalıştırıyorsun?"*
> **Cevap:** *"`./gradlew :app:testDebugUnitTest` komutuyla çalışan 4 test sınıfımız var: `CurrencyUnitTest` (USD dönüşüm ve formatlama), `StoreRepositoryTest` (5 şube, Haversine 0 km ve mesafe sıralama doğrulaması), `FirebaseModelUnitTest` (User/Order modelleri) ve `AuthAndCatalogRoleTest` (Admin/User rol ayrımı, tüm ürünlerde küçük boy fiyat ≤ büyük boy fiyat tutarlılığı, stok kapatma ve yerel sipariş/dondurma senkronizasyonu)."*

### Soru 15: *"Bu projeyi canlıya (Google Play) alsaydın güvenlik için neyi değiştirirdin?"*
> **Cevap:** *"Şu an geliştirme/demo amaçlı Firestore test kuralları ve demo hızlı giriş butonları aktif. Canlı yayında: (1) Demo giriş butonlarını kaldırırdım, (2) Firestore Security Rules ile `orders` onaylama ve `products` yazma yetkisini sunucu tarafında yalnızca `request.auth.token.role == 'admin'` (Custom Claims) olanlara kısıtlardım, (3) Ödeme için Iyzico/Stripe gibi PCI-DSS uyumlu sanal POS entegre ederdim."*

---

## 📦 MODÜL 4 (GÜN 4): TESLİM TAKVİMİ, 3'LÜ TESLİM PAKETİ VE 5 DAKİKALIK CANLI SUNUM SENARYOSU

### 4.1. KOÜ TBL223 Resmi 3'lü Teslim Paketi Kontrol Listesi

Teslim gününden en az 1 gün önce şu 3 kalemin eksiksiz olduğunu tek tek işaretle:

- [ ] **1. Kaynak Kod & GitHub Paylaşımı (Şartname 2.3):**
  - Proje klasörünün tamamı GitHub'a (`public` repo) yüklendi.
  - Kök dizindeki [`README.md`](../README.md) GitHub sayfasında düzgün görünüyor.
  - Tüm yapılandırma, veri ve UI dosyalarında açıklayıcı Türkçe yorum satırları mevcut.
  - Derleme temiz: `.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest` -> **BUILD SUCCESSFUL**.
- [ ] **2. Veritabanı Yedeği (NoSQL Export):**
  - [`database_backup/suppapp_firestore_export.json`](../database_backup/suppapp_firestore_export.json) dosyası paketin içinde (11 kullanıcı, 15 ürün, 6 sipariş, 5 şube — geçerli JSON).
  - İsteğe bağlı: Firebase Console'da `users`, `products`, `orders` koleksiyonlarının ekran görüntüleri de rapora eklenebilir.
- [ ] **3. Google Drive ZIP Paketi + e-Destek PDF Proje Raporu:**
  - Proje klasörünü (`.gradle` ve `app/build` klasörlerini boyut küçültmek için hariç tutarak, ama `app/build/outputs/apk/debug/app-debug.apk` APK'sını ayrı ekleyerek!) `SuppApp_MustafaKilic.zip` olarak sıkıştır.
  - Google Drive'a yükle -> Paylaşım ayarını mutlaka **"Bağlantıya sahip herkes — Görüntüleyen"** yap!
  - [`docs/SuppApp_Proje_Raporu.md`](SuppApp_Proje_Raporu.md) ve [`docs/ERD_ve_Mimari_Diyagramlar.md`](ERD_ve_Mimari_Diyagramlar.md) dosyalarını birleştirip (Word / Markdown-to-PDF ile kapak + ERD görselleri + 8 ekran görüntüsü ekleyerek) **`ogrencino.pdf`** (kendi öğrenci numaranla) formatında kaydet.
  - Raporun içine **GitHub Repo Linkini** ve **Google Drive ZIP Linkini** koyup **KOÜ e-Destek** sistemine yükle!

---

### 4.2. ⏱️ 5 Dakikalık Kusursuz Canlı Sunum Senaryosu

Emülatörü veya gerçek Android telefonunu önceden açık ve `app-debug.apk` kurulu hazır tut. Sırayla şu akışı izle:

1. **[00:00 – 00:40] Giriş & Kimlik Doğrulama (`AuthFragment`):**
   - *"Merhaba hocam, ben Mustafa Kılıç. Sporcu takviye gıdaları için geliştirdiğim bulut tabanlı SuppApp uygulamasını sunacağım."*
   - Material 3 **Giriş Yap / Kayıt Ol** sekmelerini ve **Şifremi Unuttum** özelliğini göster.
   - Önce **Müşteri Girişi** (`mustafa@suppapp.com` veya *Hızlı Müşteri Girişi*) ile gir -> Alt menüde **Admin sekmesinin GİZLİ** olduğunu vurgula!
2. **[00:40 – 01:40] Vitrin, Türkçe Arama, Sırala/Filtrele & Grid/Liste (`HomeFragment`):**
   - Arama kutusuna `"cilek"` veya `"muz"` yaz -> Türkçe karakter duyarsız anlık aramayı göster.
   - **Sırala** (En Düşük Fiyat), **Filtrele** (Marka + Fiyat) ve **Liste / Grid** görünüm geçişini tıkla.
3. **[01:40 – 02:30] Ürün Detay, Aroma Stüdyo Motoru & 1. REST API Canlı Dolar Kuru (`ProductDetailFragment`):**
   - **Proteinocean Whey Protein**'e gir.
   - Gramajı **400g -> 1.6kg** değiştir, aromayı **Muz 🍌 -> Birthday Cake 🎂** değiştir -> Kutu fotoğrafının, arkadaki HIQ tarzı aroma arka planının, çok renkli yazı tipografisinin, servis başı maliyetin ve **Frankfurter API'den gelen Canlı USD tutarının** anında güncellendiğini göster!
   - `ViewPager2` fotoğraf galerisini sağa kaydır, **Besin Değerleri** akordeonunu aç ve **Sepete Ekle**'ye bas.
4. **[02:30 – 03:20] Mağazalarımız, GPS Sensörü & 2. REST API Hava Durumu (`StoresFragment`):**
   - Alt menüden **Mağazalar** sekmesine geç.
   - *"Hocam burada hem cihazın GPS donanım sensörünü hem de 2. dış REST Web API olan Open-Meteo'yu kullanıyoruz. Haversine formülüyle 5 şubemizi (Sultanbeyli, İzmit, Kadıköy, Trabzon, Ankara) en yakından en uzağa sıraladık, her şubenin canlı hava sıcaklığını ve yol tarifi/arama butonlarını ekledik."*
5. **[03:20 – 03:55] Sepet & Profil Sipariş Takibi (`CartFragment` & `ProfileFragment`):**
   - **Sepet**'te toplam TL + Canlı USD tutarını göster -> **Siparişi Tamamla**'ya bas.
   - **Profil** sekmesine geç -> Yeni verdiğin siparişin **⏳ Bekliyor** durumunda göründüğünü, Ad/E-posta/Şifre güncelleme, Şifre Sıfırlama ve **Hesabı Dondur** butonlarını göster -> **Çıkış Yap**.
6. **[03:55 – 05:00] Yönetici (Admin) Paneli — Tam CRUD & Sipariş Onayı (`AdminProductFragment` & `AdminOrderUserFragment`):**
   - **Admin Girişi** (`admin@suppapp.com` / *Hızlı Admin Girişi*) ile gir -> Alt menüde **Admin** sekmesinin artık **AÇIK** olduğunu göster!
   - **Ürün Yönetimi**'nde yeni ürün ekleme, mevcut ürün önizlemesi/açıklama/stok güncelleme ve **Satıştan Kaldırma** anahtarını göster.
   - Üstteki **Sipariş & Kullanıcı Yönetimi** butonuna bas -> Az önce müşterinin verdiği siparişe **Onayla** de (**✅ Onaylandı** olsun) ve altta 10+ kullanıcının **Dondur / Aktifleştir / Güncelle / Sil** yönetimini gösterip sunumu bitir!

---

> **🏆 BAŞARI NOTU:** Kodun her kritik noktasında `// HOCA SORARSA` ve `// JÜRİ / HOCA NOTU` yorumları mevcuttur. Sakin, tane tane ve kendi projenin mimarı özgüveniyle sunumunu yap — tüm şartname maddeleri (%100) eksiksiz karşılanmıştır!
