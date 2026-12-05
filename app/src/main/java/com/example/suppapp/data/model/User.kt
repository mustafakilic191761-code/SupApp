package com.example.suppapp.data.model

/**
 * SuppApp Firebase Firestore Kullanıcı Veri Modeli.
 *
 * @property uid Firebase Authentication benzersiz kullanıcı kimliği
 * @property name Kullanıcının tam adı ve soyadı
 * @property email Kayıtlı e-posta adresi
 * @property role Kullanıcı rolü ("admin" veya "user")
 * @property isActive Hesabın aktiflik durumu (false ise hesap dondurulmuştur)
 * @property createdAt Hesabın oluşturulma zaman damgası (milisaniye)
 */
data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val role: String = "user", // "admin" | "user"
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
) {
    fun isAdmin(): Boolean = role.equals("admin", ignoreCase = true)
}
