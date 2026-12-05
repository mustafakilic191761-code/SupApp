package com.example.suppapp.data.model

/**
 * Sipariş içerisindeki tekil ürün kalemi.
 */
data class OrderItem(
    val productId: String = "",
    val productName: String = "",
    val brand: String = "",
    val flavor: String = "",
    val variant: String = "",
    val price: Double = 0.0,
    val quantity: Int = 1,
    val imageUrl: String = ""
)

/**
 * SuppApp Firebase Firestore Sipariş Veri Modeli.
 *
 * @property id Firestore sipariş belgesi benzersiz kimliği
 * @property userId Siparişi veren kullanıcının Auth UID'si
 * @property userName Siparişi veren kullanıcının adı
 * @property items Sepetteki ürün kalemleri listesi
 * @property totalPrice Sipariş toplam tutarı (TL)
 * @property status Sipariş durumu ("Bekliyor" | "Onaylandı")
 * @property orderDate Sipariş verilme tarihi (milisaniye)
 */
data class Order(
    val id: String = "",
    val userId: String = "",
    val userName: String = "",
    val items: List<OrderItem> = emptyList(),
    val totalPrice: Double = 0.0,
    val status: String = "Bekliyor", // "Bekliyor" | "Onaylandı"
    val orderDate: Long = System.currentTimeMillis()
)
