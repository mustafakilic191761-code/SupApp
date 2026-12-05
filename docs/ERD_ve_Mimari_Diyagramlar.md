# SuppApp — Varlık-İlişki Diyagramı (ERD), Sistem Akış Diyagramları ve Algoritma Pseudocode Dokümanı

**Üniversite:** Kocaeli Üniversitesi — Teknoloji Fakültesi  
**Bölüm:** Bilişim Sistemleri Mühendisliği  
**Ders:** TBL223 Mobil Uygulama Geliştirme  
**Hazırlayan:** Mustafa Kılıç  

---

## 1. Varlık-İlişki Diyagramı (Entity-Relationship Diagram - ERD)

SuppApp uygulaması, **Firebase Cloud Firestore NoSQL** belge tabanlı veritabanı mimarisini ve yerel katalog-sepet modellerini hibrit olarak kullanmaktadır. Aşağıdaki ERD diyagramı; `USERS`, `PRODUCTS`, `PRODUCT_VARIANTS`, `ORDERS`, `ORDER_ITEMS` ve `STORES` varlıkları arasındaki veri şemasını ve kardinalite ilişkilerini göstermektedir.

```mermaid
erDiagram
    USERS ||--o{ ORDERS : "places (1:N)"
    PRODUCTS ||--|{ PRODUCT_VARIANTS : "contains (1:N)"
    ORDERS ||--|{ ORDER_ITEMS : "includes (1:N)"
    PRODUCTS ||--o{ ORDER_ITEMS : "referenced_in (1:N)"

    USERS {
        string uid PK "Firebase Auth Benzersiz ID"
        string name "Kullanici Ad Soyad"
        string email "E-posta Adresi"
        string role "Rol: admin veya user"
        boolean isActive "Hesap Durumu: true (Aktif) / false (Dondurulmus)"
        long createdAt "Kayit Zaman Damgasi (Epoch ms)"
    }

    PRODUCTS {
        string id PK "Urun Benzersiz ID"
        string name "Urun Adi"
        string brand "Marka Adi"
        string category "Kategori (Protein, Kreatin, Pre-Workout, Amino Asit, Vitamin)"
        string tag "One Cikan Etiket"
        double totalPrice "Baz Varyant Fiyati (TL)"
        double pricePerServing "Servis Basi Maliyet (TL)"
        int servings "Toplam Servis Sayisi"
        string imageUrl "VarsayilanYuksek Cozunurluklu CDN Gorseli"
        string description "Detayli Urun Aciklamasi"
        string nutritionFacts "Akordeon Besin Degerleri Tablosu"
        list flavors "Mevcut Aroma Secenekleri"
    }

    PRODUCT_VARIANTS {
        string variantName PK "Boyut ve Servis Metni (Orn: 908g - 30 Servis)"
        string productId FK "Bagli Oldugu Urun ID"
        double price "Secili Boyut Fiyati (TL)"
        string pricePerServing "Birim Maliyet Metni (TL / Servis veya Kapsul)"
        string imageUrl "Boyuta Ozel Ambalaj Gorsel URL"
        map flavorImages "Aroma -> Ambalaj Gorsel Haritasi"
        list galleryImages "Besin Tablosu ve Arka Etiket Galeri URL Listesi"
    }

    ORDERS {
        string id PK "Firestore Siparis Belge ID"
        string userId FK "Siparisi Veren Kullanici UID"
        string userName "Musteri Ad Soyad"
        double totalPrice "Toplam Siparis Tutari (TL)"
        string status "Durum: Bekliyor veya Onaylandi"
        long orderDate "Siparis Tarihi (Epoch ms)"
    }

    ORDER_ITEMS {
        string orderId FK "Bagli Oldugu Siparis ID"
        string productId FK "Satin Alinan Urun ID"
        string productName "Urun Adi"
        string brand "Marka"
        string flavor "Secilen Aroma"
        string variant "Secilen Gramaj / Boyut"
        double price "Birim Fiyat (TL)"
        int quantity "Adet"
        string imageUrl "Secili Varyant Ambalaj Gorseli"
    }

    STORES {
        int id PK "Sube Benzersiz ID"
        string name "Sube Adi (Sultanbeyli, Izmit, Kadikoy, Trabzon, Ankara)"
        string city "Il"
        string district "Ilce"
        string address "Acik Adres"
        double latitude "GPS Enlem Koordinati"
        double longitude "GPS Boylam Koordinati"
        string phone "Sube Telefon Numarasi"
        string workingHours "Calisma Saatleri"
        double distanceKm "Kullaniciya Olan Anlik Mesafe (Haversine km)"
        double liveTempCelsius "Open-Meteo Canli Hava Sicakligi (C)"
    }
```

---

## 2. Uygulama Genel İşleyiş ve Mimari Akış Diyagramı (Flowchart)

Aşağıdaki akış diyagramı; kullanıcının uygulamayı başlatmasından itibaren kimlik doğrulama, rol tabanlı yönlendirme, dış REST API sorguları (Frankfurter USD/TRY Döviz Kuru ve Open-Meteo Hava Durumu), GPS tabanlı en yakın mağaza hesaplama ve sipariş onaylama süreçlerini adım adım göstermektedir.

```mermaid
flowchart TD
    Start(["Uygulama Baslatildi (MainActivity)"]) --> SeedCheck["Firestore Otomatik Veri Tohumlama Kontrolu (seedInitialDataIfNeeded)"]
    SeedCheck --> AuthScreen["Giris ve Kayit Ekrani (AuthFragment)"]

    AuthScreen --> AuthChoice{"Islem Secimi"}
    AuthChoice -->|"Giris Yap"| LoginReq["Firebase Auth signInWithEmailAndPassword"]
    AuthChoice -->|"Kayit Ol"| RegReq["Firebase Auth createUserWithEmailAndPassword"]
    AuthChoice -->|"Sifremi Unuttum"| ResetReq["Firebase Auth sendPasswordResetEmail"]

    ResetReq --> AuthScreen

    RegReq --> CreateUserDoc["Firestore 'users/{uid}' Belgesi Olustur (admin@suppapp.com ise role=admin)"]
    CreateUserDoc --> RoleCheck

    LoginReq --> CheckActive{"Firestore Kullanici isActive == true mu?"}
    CheckActive -->|"Hayir (Dondurulmus Hesap)"| FrozenBlock["Oturumu Kapat (signOut) ve Dondurulmus Hesap Uyarisi Goster"]
    FrozenBlock --> AuthScreen
    CheckActive -->|"Evet (Aktif)"| RoleCheck{"Kullanici Rolu Nedir?"}

    RoleCheck -->|"role == admin"| ShowAdminNav["BottomNavigationView'da Admin Sekmesini Aktif Et"]
    RoleCheck -->|"role == user"| HideAdminNav["Admin Sekmesini Gizle (Standart Musteri Menusu)"]

    ShowAdminNav --> HomeScreen["Vitrin Ekrani (HomeFragment)"]
    HideAdminNav --> HomeScreen

    HomeScreen --> HomeActions{"Kullanici Etkilesimi"}
    HomeActions -->|"Kategori / Marka Arama"| FilterList["63 Urunluk Katalogda Anlik Filtreleme"]
    FilterList --> HomeScreen

    HomeActions -->|"Urun Secimi"| DetailScreen["Urun Detay Ekrani (ProductDetailFragment)"]
    DetailScreen --> CurrencyAPI["REST API 1: Frankfurter API'den Canli USD/TRY Kurunu Cek"]
    DetailScreen --> VariantSelect["Gramaj / Boyut ve Aroma Secimi"]
    VariantSelect --> UpdateGallery["ViewPager2 Galerisini, Servis Basi Maliyeti ve Canli USD Fiyatini Guncelle"]
    UpdateGallery --> AddToCart["Sepete Ekle (MockData.cartItems)"]

    HomeActions -->|"Magazalarimiz Sekmesi"| StoresScreen["Magazalarimiz Ekrani (StoresFragment)"]
    StoresScreen --> GPSPerm{"GPS Konum Izni Var mi?"}
    GPSPerm -->|"Evet"| GetGPS["Cihaz GPS Sensorunden Enlem/Boylam Al"]
    GPSPerm -->|"Hayir"| DefaultLoc["Varsayilan Konum Kullan ve Izni Iste"]
    GetGPS --> HaversineCalc["Haversine Formulu ile 5 Subenin Mesafesini (km) Hesapla ve Sirala"]
    DefaultLoc --> HaversineCalc
    HaversineCalc --> WeatherAPI["REST API 2: Open-Meteo API'den Her Subenin Canli Hava Sicakligini Cek"]

    HomeActions -->|"Sepetim Sekmesi"| CartScreen["Sepet Ekrani (CartFragment)"]
    AddToCart --> CartScreen
    CartScreen --> CartUSD["Toplam TL Tutarini ve Canli USD Karsiligini Hesapla"]
    CartUSD --> Checkout["Siparisi Tamamla Butonu"]
    Checkout --> WriteOrder["Firestore 'orders' Koleksiyonuna Yeni Siparis Belgesi Yaz (Durum: Bekliyor)"]

    HomeActions -->|"Profil Sekmesi"| ProfileScreen["Profil Ekrani (ProfileFragment)"]
    ProfileScreen --> ProfileOps{"Profil Islemi"}
    ProfileOps -->|"Bilgileri Guncelle"| UpdateProfile["Firestore 'users/{uid}' Ad Soyad Guncelle"]
    ProfileOps -->|"Hesabi Dondur"| FreezeAcc["Firestore isActive=false Yap ve Oturumu Kapat"]
    FreezeAcc --> AuthScreen

    HomeActions -->|"Admin Sekmesi (Sadece Admin)"| AdminScreen["Admin Paneli (AdminProductFragment & AdminOrderUserFragment)"]
    AdminScreen --> AdminOps{"Yonetici Islemi"}
    AdminOps -->|"Yeni Urun Ekle / Stok Guncelle"| AdminCRUD["Firestore 'products' Koleksiyonuna ve Canli Kataloga Urun Ekle"]
    AdminOps -->|"Siparis Onayla"| ApproveOrder["Firestore 'orders/{orderId}' Durumunu 'Onaylandi' Yap"]
    AdminOps -->|"Kullanici Denetimi"| ViewUsers["Firestore 'users' Koleksiyonundaki 10+ Kullaniciyi Listele"]
```

---

## 3. REST API ve Bulut Haberleşme Sıra Diyagramı (Sequence Diagram)

```mermaid
sequenceDiagram
    actor User as Kullanici (Mustafa Kilic)
    participant UI as Android UI (Fragments)
    participant Repo as Repository Katmani
    participant Firebase as Firebase Auth & Firestore
    participant Frankfurter as Frankfurter Currency API
    participant OpenMeteo as Open-Meteo Weather API

    User->>UI: Giris Yap (E-posta & Sifre)
    UI->>Firebase: signInWithEmailAndPassword()
    Firebase-->>UI: AuthResult (UID)
    UI->>Firebase: Firestore GET users/{uid}
    Firebase-->>UI: User Document (role, isActive)
    
    alt isActive == false
        UI->>Firebase: signOut()
        UI-->>User: "Hesabiniz dondurulmustur" Hatasi
    else isActive == true
        UI-->>User: Ana Ekrana Yonlendir (Admin ise Admin Menusu Acik)
    end

    User->>UI: Urun Detay Ekranini Ac
    UI->>Repo: CurrencyRepository.getUsdTryRate()
    Repo->>Frankfurter: HTTP GET /latest?from=USD&to=TRY
    Frankfurter-->>Repo: JSON {"rates": {"TRY": 50.43}}
    Repo-->>UI: Canli Kur (50.43)
    UI-->>User: TL Fiyati + Canli USD Karsiligi + Aroma/Boyut Galerisi

    User->>UI: Magazalarimiz Ekranini Ac (GPS Aktif)
    UI->>Repo: StoreRepository.getStoresWithDistance(userLat, userLon)
    Repo-->>UI: Mesafeye Gore Siralanmis 5 Sube (Sultanbeyli, Izmit, Kadikoy, Trabzon, Ankara)
    loop Her Sube Icin
        UI->>Repo: fetchStoreLiveWeather(store)
        Repo->>OpenMeteo: HTTP GET /v1/forecast?latitude=...&longitude=...&current_weather=true
        OpenMeteo-->>Repo: JSON {"current_weather": {"temperature": 18.4}}
        Repo-->>UI: Anlik Sube Sicakligi (°C)
    end
    UI-->>User: En Yakin Subeler, Km Mesafeleri ve Canli Hava Durumu
```

---

## 4. Kritik Algoritmalar için Pseudocode (Sözde Kod)

### 4.1. Algoritma 1: Dinamik Varyant, Aroma Görsel Senkronizasyonu ve Canlı Döviz (USD/TRY) Hesaplama

```text
ALGORITHM UpdateProductDetailAndCurrency
INPUT:
    product: Product
    selectedVariant: ProductVariant
    selectedFlavor: String
OUTPUT:
    Updates UI Price, Unit Cost, Live USD Price, and ViewPager2 Image Gallery

BEGIN
    // 1. Fiyat ve Servis Başı Birim Maliyet Güncellemesi
    currentPriceTry <- selectedVariant.price
    DISPLAY FormatCurrencyTRY(currentPriceTry) ON tvProductPrice

    IF selectedVariant.pricePerServing IS NOT EMPTY THEN
        DISPLAY "Servis Başı: " + selectedVariant.pricePerServing ON tvPricePerServing
    ELSE
        servingsCount <- ParseServingsFromText(selectedVariant.name)
        unitCost <- currentPriceTry / servingsCount
        DISPLAY Format("Servis Başı: %.2f TL / Servis", unitCost) ON tvPricePerServing
    END IF

    // 2. Frankfurter REST Web API ile Canlı USD Karşılığı Hesaplama
    CALL CurrencyRepository.getUsdTryRate() WITH CALLBACK(usdTryRate):
        IF usdTryRate <= 0 THEN
            usdTryRate <- 50.43 // Güvenli Fallback Kuru
        END IF
        priceInUsd <- currentPriceTry / usdTryRate
        DISPLAY Format("≈ $%.2f USD (Canlı Kur: 1$ = %.2f ₺)", priceInUsd, usdTryRate) ON tvUsdPrice
    END CALLBACK

    // 3. Seçili Boyut × Aroma Kombinasyonuna Göre Galeri Görsellerini Belirleme
    primaryImageUrl <- ""
    IF selectedFlavor != "Aromasız" AND selectedVariant.flavorImages CONTAINS selectedFlavor THEN
        primaryImageUrl <- selectedVariant.flavorImages[selectedFlavor]
    ELSE IF selectedVariant.imageUrl IS NOT EMPTY THEN
        primaryImageUrl <- selectedVariant.imageUrl
    ELSE IF product.flavorImages CONTAINS selectedFlavor THEN
        primaryImageUrl <- product.flavorImages[selectedFlavor]
    ELSE
        primaryImageUrl <- product.imageUrl
    END IF

    // 4. Galeri Listesini Oluştur ve ViewPager2'yi İlk Sayfaya Döndür
    galleryList <- NEW List<String>()
    ADD primaryImageUrl TO galleryList
    FOR EACH extraImg IN selectedVariant.galleryImages DO
        IF extraImg != primaryImageUrl AND extraImg NOT IN galleryList THEN
            ADD extraImg TO galleryList
        END IF
    END FOR

    GalleryAdapter.submitList(galleryList)
    ViewPager2.setCurrentItem(0, smoothScroll = FALSE)
    UpdateDotIndicators(activeIndex = 0, totalCount = galleryList.size)
END
```

---

### 4.2. Algoritma 2: Haversine Küresel Mesafe Formülü ile GPS Tabanlı En Yakın Mağaza Sıralama

```text
ALGORITHM CalculateAndSortStoresByGpsDistance
INPUT:
    userLat: Double (Kullanıcının GPS Enlemi)
    userLon: Double (Kullanıcının GPS Boylamı)
    storesList: List<StoreLocation> (Sultanbeyli, İzmit, Kadıköy, Trabzon, Ankara)
OUTPUT:
    sortedStores: List<StoreLocation> (En yakından en uzağa sıralanmış şubeler)

CONSTANT EARTH_RADIUS_KM = 6371.0

BEGIN
    FOR EACH store IN storesList DO
        dLat <- DegreesToRadians(store.latitude - userLat)
        dLon <- DegreesToRadians(store.longitude - userLon)

        lat1Rad <- DegreesToRadians(userLat)
        lat2Rad <- DegreesToRadians(store.latitude)

        // Haversine Küresel Trigonometri Denklemi
        a <- SIN(dLat / 2)^2 + COS(lat1Rad) * COS(lat2Rad) * SIN(dLon / 2)^2
        c <- 2 * ATAN2(SQRT(a), SQRT(1 - a))

        distanceKm <- EARTH_RADIUS_KM * c
        store.distanceKm <- RoundToOneDecimal(distanceKm)

        // Open-Meteo REST API üzerinden Şube Konumunun Canlı Hava Sıcaklığını Çek
        ASYNC CALL OpenMeteoService.getCurrentWeather(store.latitude, store.longitude) WITH CALLBACK(response):
            IF response IS SUCCESSFUL THEN
                store.liveTempCelsius <- response.currentWeather.temperature
            ELSE
                store.liveTempCelsius <- 19.5 // Güvenli Varsayılan Sıcaklık
            END IF
            NotifyStoreAdapterItemChanged(store)
        END ASYNC
    END FOR

    // Mesafeye göre artan sırada (En Yakın -> En Uzak) sırala
    sortedStores <- SortAscending(storesList, BY = store.distanceKm)
    RETURN sortedStores
END
```

---

### 4.3. Algoritma 3: Rol Tabanlı Firebase Yetkilendirme (Admin/User) ve Hesap Dondurma (Pasifleştirme)

```text
ALGORITHM AuthenticateAndVerifyAccountState
INPUT:
    email: String
    password: String
OUTPUT:
    Authentication Result (Success with User Role OR Error Message)

BEGIN
    authResult <- CALL FirebaseAuth.signInWithEmailAndPassword(email, password)
    IF authResult IS FAILURE THEN
        RETURN Error("Giriş başarısız: E-posta veya şifre hatalı.")
    END IF

    uid <- authResult.user.uid
    userDoc <- CALL Firestore.collection("users").document(uid).get()

    IF userDoc EXISTS THEN
        isActive <- userDoc.getBoolean("isActive")
        IF isActive == FALSE THEN
            // Dondurulmuş hesapların sisteme girişi engellenir
            CALL FirebaseAuth.signOut()
            RETURN Error("Hesabınız dondurulmuştur (pasif). Lütfen yönetici ile iletişime geçin.")
        END IF

        role <- userDoc.getString("role")
        IF email == "admin@suppapp.com" AND role != "admin" THEN
            role <- "admin"
            CALL Firestore.collection("users").document(uid).update("role", "admin")
        END IF

        RETURN Success(User(uid, name, email, role, isActive = TRUE))
    ELSE
        // İlk kez giriş yapan kullanıcı için varsayılan belge oluştur
        assignedRole <- IF (email == "admin@suppapp.com") THEN "admin" ELSE "user"
        newUser <- User(uid, email.prefix, email, assignedRole, isActive = TRUE)
        CALL Firestore.collection("users").document(uid).set(newUser)
        RETURN Success(newUser)
    END IF
END
```
