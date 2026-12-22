package com.example.suppapp.data.model

// Sipariş içindeki tekil ürün kalemi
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

// Sipariş veri modeli
data class Order(
    val id: String = "",
    val userId: String = "",
    val userName: String = "",
    val items: List<OrderItem> = emptyList(),
    val totalPrice: Double = 0.0,
    val status: String = "Bekliyor",
    val orderDate: Long = System.currentTimeMillis()
)
