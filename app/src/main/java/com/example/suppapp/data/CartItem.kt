package com.example.suppapp.data

// Sepete eklenen ürün ve seçilen varyant bilgileri
data class CartItem(
    val product: Product,
    val selectedFlavor: String = "",
    val selectedVariant: String = "",
    val selectedPrice: Double = product.totalPrice,
    var quantity: Int = 1,
    val selectedImageUrl: String = ""
)
