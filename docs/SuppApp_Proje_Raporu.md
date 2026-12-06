# T.C. KOCAELİ ÜNİVERSİTESİ - TEKNOLOJİ FAKÜLTESİ
## Bilişim Sistemleri Mühendisliği Bölümü
### TBL223 Mobil Uygulama Geliştirme Dersi Proje Raporu

## SuppApp: Sporcu Takviye Gıdaları Mobil Alışveriş ve Mağaza Yönetim Uygulaması

| Bilgi | Değer |
|---|---|
| Hazırlayan | Mustafa Kılıç |
| Öğrenci No | 251307013 |
| GitHub Deposu | https://github.com/mustafakilic191761-code/SupApp |
| Google Drive (ZIP) | https://drive.google.com/file/d/17fa22BQ5R6aDIaUgddPhzfyZtfv7quQ2/view?usp=sharing |

---

## ÖZET

Bu projede sporcu takviye ürünleri (protein tozu, kreatin, pre-workout, amino asit, vitamin ve gainer) satan bir mağaza için Android tabanlı mobil alışveriş ve yönetim uygulaması olan SuppApp geliştirilmiştir. Uygulama Kotlin diliyle yazılmış olup kullanıcı girişi ve rol ayrımı (yönetici ve müşteri) için Firebase Authentication, verilerin bulutta tutulması için ise Cloud Firestore veritabanı kullanılmıştır. Ürün detay ve sepet ekranlarında TL fiyatlarının güncel dolar karşılığını göstermek amacıyla Frankfurter döviz API servisi, fiziksel mağaza şubelerinin hava sıcaklığını göstermek amacıyla da Open-Meteo hava durumu API servisi Retrofit kütüphanesi ile projeye bağlanmıştır. Ayrıca cihazın GPS konum bilgisinden yararlanılarak kullanıcının beş farklı şubeye olan uzaklığı Haversine formülü ile hesaplanmış ve şubeler yakından uzağa doğru sıralanmıştır. Yönetici hesabıyla giriş yapıldığında ürün ekleme, güncelleme, stok kapatma, silme, müşteri siparişlerini onaylama ve kayıtlı kullanıcıları yönetme işlemleri uygulama içinden yapılabilmektedir.

Anahtar Kelimeler: Android, Kotlin, Firebase Authentication, Cloud Firestore, Retrofit, REST API, GPS, Mobil Uygulama.

---

## 1. GİRİŞ

Sporcu besinleri alışverişinde aynı ürünün farklı gramajları ve aromaları bulunduğundan, kullanıcıların toplam fiyat yanında servis başına düşen ücreti görmesi karar verme açısından önem taşımaktadır. Birçok alışveriş uygulamasında kullanıcı gramajı veya aromayı değiştirdiğinde ekrandaki ürün kutusu aynı kalmakta, seçilen boyuta ait ambalaj ve içerik bilgisi net olarak incelenememektedir. Buna ek olarak ithal hammaddeli ürünlerde döviz karşılığını görmek ve ürünü elden teslim alabilmek için en yakın fiziksel mağazayı bulmak kullanıcıların sık ihtiyaç duyduğu özellikler arasındadır.

Bu çalışmanın amacı, TBL223 Mobil Uygulama Geliştirme dersi kapsamında hem müşterilerin hem de mağaza yöneticisinin kullanabileceği bulut veritabanlı bir Android uygulaması hazırlamaktır. Müşteri tarafında kategori filtreleme, arama, sıralama, boyut ve aromaya göre değişen ürün görselleri, sepet yönetimi, sipariş takibi ve profil işlemleri yer almaktadır. Yönetici tarafında ise envanterdeki ürünleri düzenleme, satışa açıp kapatma, yeni ürün ekleme, gelen siparişleri onaylama ve kullanıcı hesaplarını kontrol etme işlevleri bir araya getirilmiştir.

---

## 2. YÖNTEM

### 2.1. Uygulama Mimarisi ve Kullanılan Teknolojiler

Proje Android Studio ortamında Kotlin programlama dili ile geliştirilmiştir. Uygulamada tek bir ana etkinlik (MainActivity) üzerinde çalışan sekiz farklı ekran (Fragment) yapısı tercih edilmiş ve ekran geçişleri Jetpack Navigation bileşeni ile yönetilmiştir. Arayüz elemanlarına erişim için ViewBinding kullanılmış, alt gezinme menüsündeki yönetici sekmesi ise giriş yapan hesabın rolüne göre gizlenip açılacak şekilde ayarlanmıştır.

| Teknoloji / Kütüphane | Sürüm | Projede Kullanım Amacı |
|---|---|---|
| Kotlin ve Android SDK | 2.3.21 / API 37 | Uygulama iş mantığının yazılması (minimum Android 7.0 - API 24 desteği) |
| Material Design 3 | 1.10.0 | Kart yapıları, sekmeler, kategori çipleri, giriş kutuları ve alt menü tasarımı |
| Jetpack Navigation | 2.8.8 | Sekiz ekran arasındaki geçişlerin ve ürün kimliği aktarımının yönetimi |
| Firebase Authentication | BOM 33.7.0 | E-posta ve şifre ile kayıt olma, giriş yapma ve şifre sıfırlama işlemleri |
| Cloud Firestore | BOM 33.7.0 | Kullanıcılar, ürünler ve siparişlerin tutulduğu NoSQL bulut veritabanı |
| Retrofit 2 ve Gson | 2.11.0 | Döviz kuru ve hava durumu REST API servislerinden JSON veri çekilmesi |
| Coil ve ViewPager2 | 2.7.0 / 1.1.0 | Ürün fotoğraflarının internetten yüklenmesi ve kaydırılabilir ürün galerisi |
| Android LocationManager | SDK 37 | Cihazın GPS sensöründen enlem ve boylam koordinatlarının alınması |

### 2.2. Veritabanı Yapısı ve Varlık-İlişki Diyagramı (ERD)

Veritabanı olarak belge tabanlı çalışan Google Cloud Firestore kullanılmıştır. Sistemde kullanıcı kayıtları `users`, ürün verileri `products`, müşteri siparişleri `orders` koleksiyonlarında saklanmakta; mağaza bilgileri ise uygulama verisi ve yedek dosyasında `stores` yapısında tutulmaktadır. Bir kullanıcı birden fazla sipariş verebilmekte (1:N), her sipariş birden fazla ürün kalemi içermekte (1:N) ve her ürünün kendi altında farklı gramaj varyantları yer almaktadır.

![Şekil 1. Veritabanı varlık-ilişki diyagramı (ERD)](../Ekran_Goruntuleri/09_Veritabani_ERD_Diyagrami.png)

### 2.3. Sistem İşleyişi ve Akış Diyagramı

Uygulama açıldığında kullanıcı giriş veya kayıt ekranı ile karşılaşır. Giriş işlemi sonrasında Firestore üzerinden kullanıcının aktiflik durumu ve rolü okunur. Hesabı dondurulmuş olan kullanıcıların girişi engellenir; aktif kullanıcılardan müşteri rolünde olanlar alışveriş ekranlarına, yönetici rolünde olanlar ise ek olarak yönetim paneline erişir.

![Şekil 2. Uygulama genel akış diyagramı](../Ekran_Goruntuleri/10_Sistem_Akis_Diyagrami.png)

### 2.4. Temel Algoritmalar (Pseudocode)

Mağazalar ekranında kullanıcının GPS konumuna göre beş şubenin (Sultanbeyli, İzmit, Kadıköy, Trabzon ve Ankara) mesafesini bulmak için küresel Haversine formülü kullanılmıştır. Ardından her şubenin koordinatı için Open-Meteo servisinden sıcaklık bilgisi çekilir.

```text
SABIT R = 6371.0 // Dunya yaricapi (km)
HER sube ICIN subelerListesi:
    dLat = radyan(sube.enlem - kullaniciEnlem)
    dLon = radyan(sube.boylam - kullaniciBoylam)
    a = sin(dLat/2)^2 + cos(radyan(kullaniciEnlem)) * cos(radyan(sube.enlem)) * sin(dLon/2)^2
    sube.mesafeKm = 2 * R * atan2(karekok(a), karekok(1 - a))
    sube.sicaklik = OpenMeteoAPI.sicaklikGetir(sube.enlem, sube.boylam)
SIRALA subelerListesi ARTAN(sube.mesafeKm)
```

Giriş işleminde kimlik doğrulaması yapıldıktan sonra hesabın pasif (dondurulmuş) olup olmadığı ve kullanıcı rolü aşağıdaki adımlarla kontrol edilir.

```text
FONKSIYON GirisVeRolKontrolu(eposta, sifre):
    sonuc = FirebaseAuth.girisYap(eposta, sifre)
    EGER sonuc BASARISIZ ISE DONDUR Hata("E-posta veya sifre hatali")
    belge = Firestore.koleksiyon("users").belge(sonuc.uid).oku()
    EGER belge.isActive == false ISE:
        FirebaseAuth.cikisYap()
        DONDUR Hata("Hesap dondurulmus durumdadir")
    EGER belge.role == "admin" ISE AltMenudeAdminSekmesiniGoster()
    DONDUR Basarili(belge)
```

---

## 3. DENEYSEL SONUÇLAR

Geliştirilen uygulama Android Studio emülatöründe (API 37) çalıştırılarak tüm müşteri ve yönetici senaryoları test edilmiştir.

### 3.1. Uygulama Ekranlarının İşlevleri

1. Giriş ve kayıt ekranında kullanıcılar yeni hesap açabilmekte, mevcut hesaplarıyla oturum açabilmekte ve şifre sıfırlama bağlantısı talep edebilmektedir.
2. Ana vitrin ekranında ürünler kategorilere göre ayrılmakta, arama çubuğu ile ürün veya marka aranabilmekte, fiyata ve isme göre sıralama ile liste veya ızgara görünümü seçilebilmektedir.
3. Ürün detay ekranında gramaj ve aroma değiştirildiğinde ilgili kutunun fotoğrafı, servis başı fiyatı ve Frankfurter API'den alınan güncel dolar karşılığı ekranda güncellenmektedir.
4. Mağazalar ekranında GPS konumuna göre en yakın şube üstte gösterilmekte, Open-Meteo API ile şubenin hava sıcaklığı yazdırılmakta ve haritada yol tarifi ya da telefonla arama başlatılabilmektedir.
5. Sepet ekranında ürün adedi artırılıp azaltılabilmekte, toplam tutarın TL ve USD karşılığı görülerek sipariş Firestore veritabanına kaydedilebilmektedir.
6. Profil ekranında kullanıcı ad-soyad, e-posta ve şifresini güncelleyebilmekte, geçmiş siparişlerinin onay durumunu görebilmekte ve isterse hesabını dondurabilmektedir.
7. Admin ürün yönetimi ekranında yönetici yeni ürün ekleyebilmekte, mevcut ürünlerin fiyat, stok, açıklama ve fotoğrafını değiştirebilmekte veya ürünü satıştan kaldırıp silebilmektedir.
8. Admin sipariş ve kullanıcı ekranında bekleyen müşteri siparişleri onaylanabilmekte ve sistemdeki ondan fazla kayıtlı kullanıcının bilgileri güncellenip hesapları dondurulabilmektedir.

### 3.2. Test ve Gereksinim Doğrulama Özeti

| Kontrol Edilen Özellik | Uygulanan Yöntem | Gözlenen Sonuç |
|---|---|---|
| Kimlik doğrulama ve roller | Firebase Auth ve Firestore | Kayıt, giriş, şifre sıfırlama ve admin/müşteri menü ayrımı çalıştı. |
| Yönetici ve müşteri CRUD | Uygulama içi form ve diyaloglar | Ürün ekleme/silme/güncelleme, sipariş onayı ve hesap dondurma doğrulandı. |
| Dış REST API servisleri (2 adet) | Retrofit 2 HTTP GET istekleri | Canlı USD/TRY kuru ve şube hava sıcaklıkları çekildi; çevrimdışı yedek değerler çalıştı. |
| GPS sensörü ve mesafe hesabı | LocationManager ve Haversine | Konum izni alındı, 5 şube kullanıcıya olan km uzaklığına göre sıralandı. |
| Veri miktarı ve veritabanı yedeği | Katalog ve Firestore JSON çıktısı | 63 ürün, 11 kullanıcı, 6 sipariş ve 5 şube kaydı yedek dosyasında doğrulandı. |
| Birim testleri ve derleme | JUnit 4 ve Gradle assembleDebug | 5 test sınıfındaki 21 birim testi hata almadan geçti ve APK üretildi. |

---

## 4. SONUÇ

Bu proje çalışması ile mobil uygulama geliştirme sürecinde arayüz tasarımı, ekranlar arası veri aktarımı, bulut tabanlı NoSQL veritabanı kullanımı, dış web servislerinden JSON veri çekilmesi ve telefonun GPS donanımının kullanılması pratik olarak uygulanmıştır. Özellikle asenkron çalışan ağ isteklerinde internet bağlantısı kesildiğinde uygulamanın kapanmaması için varsayılan değerlerin tanımlanması ve çalışma zamanında konum izni alınması konularında önemli deneyim kazanılmıştır. İlerleyen aşamalarda uygulamaya çevrimiçi kartla ödeme adımı, kargo takip numarası bildirimi ve barkod okutarak ürün bulma özellikleri eklenerek proje daha kapsamlı hale getirilebilir.

---

## 5. KAYNAKÇA

1. Google Developers, "Guide to app architecture," Android Documentation. Erişim: https://developer.android.com/topic/architecture
2. Firebase, "Firebase Authentication and Cloud Firestore for Android," Google Cloud. Erişim: https://firebase.google.com/docs/android/setup
3. Square Inc., "Retrofit HTTP client documentation." Erişim: https://square.github.io/retrofit/
4. Frankfurter, "Currency data and exchange rates API." Erişim: https://www.frankfurter.app/docs/
5. Open-Meteo, "Weather forecast REST API documentation." Erişim: https://open-meteo.com/en/docs
6. Google Material, "Material Design 3 guidelines for Android." Erişim: https://m3.material.io/
7. R. W. Sinnott, "Virtues of the Haversine," Sky and Telescope, cilt 68, no. 2, s. 159, 1984.
