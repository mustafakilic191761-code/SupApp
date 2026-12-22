package com.example.suppapp.data.model

// Kullanıcı veri modeli
data class User(
    val uid: String = "",
    val name: String = "",
    val email: String = "",
    val role: String = "user",
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis()
) {
    fun isAdmin(): Boolean = role.equals("admin", ignoreCase = true)
}
