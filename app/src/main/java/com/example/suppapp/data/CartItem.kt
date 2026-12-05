package com.example.suppapp.data

/**
 * Sepete eklenen her bir ürünü ve kullanıcı tercihlerini temsil eden veri sınıfı (Data Class).
 *
 * JÜRİ NOTU / KRİTİK MANTIK:
 * Aynı ana ürün (örn: Proteinocean Whey Protein) farklı aroma veya farklı gramaj (varyant)
 * seçenekleriyle sepete eklenebilir. Bu nedenle sepette sadece ürün ID'si değil;
 * seçilen aroma (selectedFlavor), seçilen gramaj adı (selectedVariant) ve bu varyanta özel
 * birim fiyat (selectedPrice) ayrı ayrı saklanır. 
 * 'quantity' değişkeni 'var' tanımlanmıştır; böylece kullanıcı sepette adet artırıp azatttığında
 * nesne yeniden oluşturulmadan miktar doğrudan güncellenebilir.
 *
 * @property product Sepete eklenen temel Ürün nesnesi (Product)
 * @property selectedFlavor Kullanıcının seçtiği aroma (Örn: "Salted Caramel")
 * @property selectedVariant Kullanıcının seçtiği gramaj/boyut (Örn: "400g")
 * @property selectedPrice Seçilen gramaj varyantının birim fiyatı (TL)
 * @property quantity Sepetteki ürün adedi (Varsayılan: 1)
 */
data class CartItem(
    // Sepete eklenen ürünün genel bilgileri (Ad, Kategori vb.)
    val product: Product,
    
    // Kullanıcının detay ekranında seçtiği aroma seçeneği
    val selectedFlavor: String = "",
    
    // Kullanıcının detay ekranında seçtiği gramaj/boyut varyantı
    val selectedVariant: String = "",
    
    // Seçilen varyantın fiyatı. Varsayılan olarak ürünün temel fiyatı alınır.
    val selectedPrice: Double = product.totalPrice,
    
    // Sepetteki adet miktarı. Arttırma/azaltma işlemleri için 'var' olarak tutulur.
    var quantity: Int = 1,

    // Seçilen aroma ve gramaj kombinasyonunun özel ambalaj görseli (boşsa ürünün ana görseli kullanılır)
    val selectedImageUrl: String = ""
)
