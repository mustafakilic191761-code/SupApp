# SuppApp Backend Firebase Servisleri ve Veri Modelleri Doğrulama Raporu (Wave 5)

Bu rapor, SuppApp projesinin gerçek Firebase (Authentication & Cloud Firestore NoSQL) bulut altyapısına bağlanması için `backend` tarafından geliştirilen veri modellerini, rol tabanlı erişim kontrolünü ve merkezi `FirebaseManager` yönetim sınıfını belgeler.

---

## 1. Geliştirilen Dosyalar ve Mimarisi

### A. Veri Modelleri (`app/src/main/java/com/example/suppapp/data/model/`)
1. **`User.kt`**:
   - `uid`: Firebase Auth benzersiz kullanıcı kimliği.
   - `name`: Kullanıcının tam adı ve soyadı.
   - `email`: Kullanıcı e-posta adresi.
   - `role`: Kullanıcı yetki seviyesi (`"admin"` | `"user"`). `isAdmin()` yardımcı metodu eklendi.
   - `isActive`: Hesap durumu (`true`: aktif, `false`: dondurulmuş).
   - `createdAt`: Hesap oluşturulma zaman damgası (milisaniye).
2. **`Order.kt`**:
   - `OrderItem`: Siparişteki tekil ürün (`productId`, `productName`, `brand`, `flavor`, `variant`, `price`, `quantity`, `imageUrl`).
   - `Order`: `id`, `userId`, `userName`, `items`, `totalPrice`, `status` (`"Bekliyor"` | `"Onaylandı"`), `orderDate`.

### B. Firebase Yöneticisi (`app/src/main/java/com/example/suppapp/data/firebase/FirebaseManager.kt`)
- **`register(name, email, password, callback)`**:
  - Firebase Auth hesabı açar.
  - Eğer e-posta `admin@suppapp.com` ise otomatik olarak `role = "admin"`, diğer kullanıcılara `role = "user"` atar.
  - Firestore `users/{uid}` koleksiyonuna kullanıcı belgesini yazar.
  - Auth profili `displayName` alanını kullanıcının adıyla günceller.
- **`login(email, password, callback)`**:
  - Firebase Auth ile giriş yapar.
  - Firestore `users/{uid}` belgesini okur.
  - **Hesap Dondurma Kontrolü**: Eğer `isActive == false` ise oturumu derhal kapatır (`auth.signOut()`) ve `Result.failure("Bu hesap dondurulmuştur. Lütfen destek ekibi ile iletişime geçin.")` döner.
  - Eğer `admin@suppapp.com` giriş yaparsa ve Firestore'da henüz admin değilse rolünü otomatik olarak `role = "admin"` seviyesine yükseltir.
  - `cachedUser` nesnesini günceller ve başarı döner.
- **`sendPasswordResetEmail(email, callback)`**:
  - Firebase Auth üzerinden gerçek şifre sıfırlama e-postası tetikler.
- **`updateProfile(name, email, callback)`**:
  - Firestore `users/{uid}` belgesindeki ad ve e-posta alanlarını günceller; Auth `displayName` alanını senkronize eder.
- **`freezeAccount(callback)`**:
  - Firestore `users/{uid}` belgesinde `isActive = false` yapar ve oturumu kapatır (`auth.signOut()`).
- **`createOrder(items, totalPrice, callback)`**:
  - `CartItem` listesini Firestore uyumlu `OrderItem` listesine dönüştürür.
  - Firestore `orders` koleksiyonunda otomatik ID ile yeni sipariş oluşturur (`status = "Bekliyor"`).
- **`getOrders(callback)`**:
  - Firestore `orders` koleksiyonunu `orderDate` azalan sırada çeker.
- **`approveOrder(orderId, callback)`**:
  - İlgili sipariş belgesinin `status` alanını `"Onaylandı"` yapar.
- **`getUsers(callback)`**:
  - Firestore `users` koleksiyonundaki tüm kayıtlı kullanıcıları çeker.
- **`getCurrentUserRole(callback)`**:
  - Kullanıcı rolünü (`"admin"`, `"user"` veya `"guest"`) asenkron olarak döner.
- **`fetchCurrentUser(callback)`** ve **`logout()`**:
  - Aktif kullanıcıyı yenileme ve oturumu temizleme metotları.

---

## 2. Test ve Derleme Doğrulaması

1. **Birim Testleri (`FirebaseModelUnitTest.kt`)**:
   - `userModel_adminRole_isAdminReturnsTrue`: Admin rol doğrulaması ✅
   - `userModel_normalUser_isAdminReturnsFalse`: Normal kullanıcı rol doğrulaması ✅
   - `userModel_frozenAccount_isActiveIsFalse`: Dondurulmuş hesap doğrulaması ✅
   - `orderModel_defaultStatus_isBekliyor`: Varsayılan sipariş durumu ("Bekliyor") doğrulaması ✅
2. **Gradle Derlemesi**:
   - `.\gradlew :app:compileDebugKotlin` -> BUILD SUCCESSFUL (0 hata)
   - `.\gradlew :app:testDebugUnitTest` -> BUILD SUCCESSFUL (28 actionable tasks, tüm testler geçti)
