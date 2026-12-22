package com.example.suppapp.data

// Ürünün gramaj/boyut varyantı
data class ProductVariant(
    val name: String,
    val price: Double,
    val pricePerServing: String = "",
    val imageUrl: String = "",
    val flavorImages: Map<String, String> = emptyMap(),
    val galleryImages: List<String> = emptyList()
)

// Ana ürün veri modeli
data class Product(
    val id: String,
    val name: String,
    val category: String,
    val weight: String = "",
    val servings: Int = 0,
    val pricePerServing: Double = 0.0,
    val totalPrice: Double = 0.0,
    val imageUrl: String,
    val description: String,
    val nutritionFacts: String = "",
    val flavors: List<String> = emptyList(),
    val flavorImages: Map<String, String> = emptyMap(),
    val variants: List<ProductVariant> = emptyList(),
    val brand: String = "",
    val tag: String = "",
    val galleryImages: List<String> = emptyList()
) {
    // Int ID kullanan katalog kayıtları için ikincil yapıcı
    constructor(
        id: Int,
        name: String,
        category: String,
        weight: String = "",
        servings: Int = 0,
        pricePerServing: Double = 0.0,
        totalPrice: Double = 0.0,
        imageUrl: String = "",
        description: String = "",
        nutritionFacts: String = "",
        flavors: List<String> = emptyList(),
        flavorImages: Map<String, String> = emptyMap(),
        variants: List<ProductVariant> = emptyList(),
        brand: String = "",
        tag: String = "",
        galleryImages: List<String> = emptyList()
    ) : this(
        id = id.toString(),
        name = name,
        category = category,
        weight = weight.ifEmpty { (variants.firstOrNull()?.name ?: "") },
        servings = if (servings != 0) servings else (
            variants.firstOrNull()?.name?.let { Regex("(\\d+)\\s*Servis").find(it)?.groupValues?.get(1)?.toIntOrNull() } ?: 0
        ),
        pricePerServing = if (pricePerServing != 0.0) pricePerServing else (
            variants.firstOrNull()?.let { v ->
                val fromStr = Regex("([0-9]+(?:\\.[0-9]+)?)").find(v.pricePerServing)?.value?.toDoubleOrNull()
                if (fromStr != null) fromStr
                else {
                    val s = Regex("(\\d+)\\s*Servis").find(v.name)?.groupValues?.get(1)?.toDoubleOrNull()
                    if (s != null && s > 0) Math.round((v.price / s) * 100.0) / 100.0 else 0.0
                }
            } ?: 0.0
        ),
        totalPrice = if (totalPrice != 0.0) totalPrice else (variants.firstOrNull()?.price ?: 0.0),
        imageUrl = imageUrl,
        description = description,
        nutritionFacts = nutritionFacts.ifEmpty { description },
        flavors = flavors,
        flavorImages = flavorImages,
        variants = variants,
        brand = brand,
        tag = tag,
        galleryImages = galleryImages
    )
}
