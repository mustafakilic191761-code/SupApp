// ============================================================================
// SuppApp — Uygulama Modülü Gradle Yapılandırması (app/build.gradle.kts)
// Geliştirici: Mustafa Kılıç (KOÜ TBL223 Mobil Uygulama Geliştirme)
// ============================================================================

plugins {
    // HOCA SORARSA (NE İŞE YARAR?): Android uygulamasını (APK/AAB) derlemek için ana Android Gradle Plugin'ini aktif eder.
    alias(libs.plugins.android.application)
    // HOCA SORARSA (NE İŞE YARAR?): 'app/google-services.json' dosyasını okuyarak projeyi Firebase Cloud (Auth & Firestore) projesine bağlar.
    alias(libs.plugins.google.services)
}

android {
    // HOCA SORARSA (NE İŞE YARAR?): Uygulamanın Kotlin/Java paket adını ve üretilen R (Kaynaklar) ile ViewBinding sınıflarının alan adını belirler.
    namespace = "com.example.suppapp"

    // HOCA SORARSA (NE İŞE YARAR?): Uygulamanın derlenirken kullandığı en güncel Android API seviyesidir (API 37).
    compileSdk {
        version = release(37)
    }

    defaultConfig {
        // HOCA SORARSA (NE İŞE YARAR?): Uygulamayı Android cihazlarda ve Google Play Store'da benzersiz şekilde tanımlayan kimliktir.
        applicationId = "com.example.suppapp"
        // HOCA SORARSA (NE İŞE YARAR?): Uygulamanın çalışabileceği en düşük Android sürümüdür (API 24 = Android 7.0 Nougat ve üzeri).
        minSdk = 24
        // HOCA SORARSA (NE İŞE YARAR?): Uygulamanın tam uyumlu olarak test edilip hedeflendiği Android API seviyesidir.
        targetSdk = 37
        // HOCA SORARSA (NE İŞE YARAR?): Dahili sürüm numarası (her güncellemede tam sayı olarak artar) ve kullanıcıya görünen sürüm adıdır.
        versionCode = 1
        versionName = "1.0"

        // HOCA SORARSA (NE İŞE YARAR?): Cihaz/Emülatör üzerinde çalışan Android Instrumentation (UI) testlerinin çalıştırıcı motorudur.
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            // HOCA SORARSA (NE İŞE YARAR?): Yayın (Release) sürümünde kullanılmayan kodları temizleyip APK boyutunu küçülten optimizasyon ayarıdır.
            optimization {
                enable = true
                packageScope = setOf("androidx.**", "kotlin.**", "kotlinx.**")
            }
        }
    }

    // HOCA SORARSA (NE İŞE YARAR?): Projenin Java 11 dil özellikleri ve JVM 11 bayt kodu uyumluluğu ile derlenmesini sağlar.
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_11
        targetCompatibility = JavaVersion.VERSION_11
    }

    buildFeatures {
        // HOCA SORARSA (NE İŞE YARAR?): XML layout bileşenlerine 'findViewById' yazmadan tip-güvenli (null-safe) erişim sağlayan ViewBinding özelliğini açar.
        viewBinding = true
    }
}

dependencies {
    // HOCA SORARSA (NE İŞE YARAR?): Activity yaşam döngüsü, geri tuşu yönetimi ve Kotlin uzantı fonksiyonlarını sağlar.
    implementation(libs.androidx.activity.ktx)

    // HOCA SORARSA (NE İŞE YARAR?): Eski Android sürümlerinde de modern tema (AppCompatDelegate.MODE_NIGHT_NO) ve arayüz uyumluluğu sunar.
    implementation(libs.androidx.appcompat)

    // HOCA SORARSA (NE İŞE YARAR?): Ekran tasarımlarında iç içe katman olmadan esnek ve performanslı hizalama (ConstraintLayout) yapmamızı sağlar.
    implementation(libs.androidx.constraintlayout)

    // HOCA SORARSA (NE İŞE YARAR?): Android çekirdek API'lerini daha kısa ve güvenli Kotlin sözdizimiyle (KTX) kullanmamızı sağlar.
    implementation(libs.androidx.core.ktx)

    // HOCA SORARSA (NE İŞE YARAR?): Material Design 3 bileşenlerini (CardView, TabLayout, Chip, TextInputLayout, BottomNavigationView) projeye ekler.
    implementation(libs.material)

    // HOCA SORARSA (NE İŞE YARAR?): Single-Activity mimarisinde 8 Fragment ekranı arasındaki geçişleri (nav_graph.xml) yönetir.
    implementation(libs.androidx.navigation.fragment.ktx)

    // HOCA SORARSA (NE İŞE YARAR?): Alt menüyü (BottomNavigationView) Navigation Controller ile otomatik senkronize eder.
    implementation(libs.androidx.navigation.ui.ktx)

    // HOCA SORARSA (NE İŞE YARAR?): Ürün detay ekranında sağa-sola kaydırılabilir çoklu ambalaj ve besin tablosu fotoğraf galerisini (ViewPager2) sağlar.
    implementation(libs.androidx.viewpager2)

    // HOCA SORARSA (NE İŞE YARAR?): Kotlin tabanlı modern görsel yükleme kütüphanesidir; 280+ CDN ürün fotoğrafını önbellekler ve beyaz arka plan dekupe (Transformation) işlemini yürütür.
    implementation(libs.coil)

    // HOCA SORARSA (NE İŞE YARAR?): Firebase BOM (Bill of Materials); tüm Firebase kütüphanelerinin birbiriyle tam uyumlu tek bir sürüm setinde çalışmasını garanti eder.
    implementation(platform(libs.firebase.bom))

    // HOCA SORARSA (NE İŞE YARAR?): Firebase Authentication; gerçek e-posta/şifre kayıt, giriş, oturum yönetimi ve şifre sıfırlama e-postası işlemlerini yürütür.
    implementation(libs.firebase.auth)

    // HOCA SORARSA (NE İŞE YARAR?): Google Cloud Firestore NoSQL bulut veritabanı; 'users', 'products' ve 'orders' koleksiyonlarında gerçek zamanlı CRUD işlemlerini yapar.
    implementation(libs.firebase.firestore)

    // HOCA SORARSA (NE İŞE YARAR?): Tip-güvenli HTTP REST Web API istemcisidir; Frankfurter Canlı Döviz Kuru (USD/TRY) ve Open-Meteo Canlı Hava Durumu API'lerine istek atar.
    implementation(libs.retrofit)

    // HOCA SORARSA (NE İŞE YARAR?): Dış REST API'lerden dönen JSON verilerini otomatik olarak Kotlin veri sınıflarına (CurrencyResponse, WeatherResponse) dönüştürür.
    implementation(libs.converter.gson)

    // HOCA SORARSA (NE İŞE YARAR?): JVM üzerinde çalışan yerel birim testlerini (CurrencyUnitTest, StoreRepositoryTest, AuthAndCatalogRoleTest) çalıştırmak için JUnit 4 kütüphanesidir.
    testImplementation(libs.junit)

    // HOCA SORARSA (NE İŞE YARAR?): Android cihaz/emülatör üzerinde otomatik kullanıcı arayüzü (UI) tıklama ve görünüm testleri yazmak için Espresso kütüphanesidir.
    androidTestImplementation(libs.androidx.espresso.core)

    // HOCA SORARSA (NE İŞE YARAR?): JUnit 4 testlerini Android Instrumentation ortamında çalıştırmaya yarayan AndroidX test uzantısıdır.
    androidTestImplementation(libs.androidx.junit)
}
