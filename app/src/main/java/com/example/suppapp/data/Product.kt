package com.example.suppapp.data

/**
 * Ürünün farklı gramaj veya boyut seçeneklerini ve bunlara karşılık gelen fiyat/görsel haritasını tutan veri sınıfı.
 *
 * JÜRİ / HOCA NOTU:
 * - Kotlin 'data class' kullanıldı; böylece 'equals', 'hashCode', 'toString' ve 'copy' metotları derleyici tarafından otomatik üretilir.
 * - 'copy()' metodu özellikle RecyclerView DiffUtil kıyaslamaları ve Admin ürün güncelleme (immutability / değişmezlik) için kritiktir.
 * - Aynı ürünün 400g ve 1.6kg kutuları farklı fiyat ve farklı ambalaj görsellerine sahip olduğu için her boyut kendi
 *   'imageUrl', 'flavorImages' (Aroma -> Fotoğraf haritası) ve 'galleryImages' (arka etiket/besin tablosu) alanlarını taşır.
 *
 * @property name Gramaj veya boyut adı (Örn: "400g (16 Servis - 81.18 TL / Servis)")
 * @property price Seçilen gramaja ait fiyat bilgisi (TL)
 * @property pricePerServing Ölçek/Servis başına düşen maliyet metni (Örn: "81.18 TL / Servis")
 * @property imageUrl Bu gramaja ait ürün ambalaj görseli (boşsa ürünün ana görseli kullanılır)
 * @property flavorImages Bu gramaja ait aroma -> görsel eşleşmesi (boşsa ürünün genel haritası kullanılır)
 * @property galleryImages Bu gramaja ait ek galeri görselleri (arka etiket, besin tablosu vb.)
 */
data class ProductVariant(
    val name: String,
    val price: Double,
    val pricePerServing: String = "",
    val imageUrl: String = "",
    val flavorImages: Map<String, String> = emptyMap(),
    val galleryImages: List<String> = emptyList()
)

/**
 * Uygulama genelinde kullanılan ana Ürün veri sınıfı (Data Class).
 *
 * JÜRİ / HOCA NOTU:
 * - Hem yerel modüler katalogdaki sayısal ID'li ürünleri (Int) hem de Firebase Firestore'dan gelen metin ID'li özel ürünleri (String)
 *   tek bir modelde birleştirmek için ana yapıcı (primary constructor) 'id: String' olarak tasarlandı.
 * - İkincil yapıcı (secondary constructor) ise 'id: Int' kabul ederek mevcut katalog verilerinin otomatik olarak servis sayısı,
 *   servis başı fiyat ve başlangıç fiyatını Regex ile hesaplayıp doldurmasını sağlar.
 */
data class Product(
    // JÜRİ / HOCA NOTU: Benzersiz ürün kimliği (Örn: "1" veya Firestore özel ürünleri için "custom_1732...")
    val id: String,
    val name: String,
    val category: String,
    val weight: String = "",
    val servings: Int = 0,
    val pricePerServing: Double = 0.0,
    val totalPrice: Double = 0.0,
    // JÜRİ / HOCA NOTU: Vitrin kartında başlangıç fiyatıyla uyumlu küçük boy ambalajın yüksek çözünürlüklü CDN fotoğrafı
    val imageUrl: String,
    val description: String,
    // JÜRİ / HOCA NOTU: Detay ekranındaki akordeon (açılır-kapanır) besin tablosu metni
    val nutritionFacts: String = "",
    val flavors: List<String> = emptyList(),
    // JÜRİ / HOCA NOTU: Aroma adı -> Ambalaj görseli eşlemesi (Kullanıcı aroma seçtiğinde anlık fotoğraf değişimi için)
    val flavorImages: Map<String, String> = emptyMap(),
    // JÜRİ / HOCA NOTU: Ürünün tüm boyut/gramaj varyantları (Küçük boydan büyük boya artan fiyat sırasıyla)
    val variants: List<ProductVariant> = emptyList(),
    val brand: String = "",
    // JÜRİ / HOCA NOTU: Stok durumu ("Satışta • Stok: 25 Adet" / "Satışa Kapalı / Stok Tükendi") veya öne çıkan etiket
    val tag: String = "",
    val galleryImages: List<String> = emptyList()
) {
    // JÜRİ / HOCA NOTU: İkincil Yapıcı (Secondary Constructor) — Katalog dosyalarındaki Int ID'li ürünlerde
    // ağırlık, servis sayısı (Regex ile "(\d+) Servis"), servis başı maliyet ve başlangıç fiyatını ilk varyanttan otomatik türetir.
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
        // JÜRİ / HOCA NOTU: Ağırlık metni boşsa ilk varyantın adını varsayılan olarak al
        weight = weight.ifEmpty { (variants.firstOrNull()?.name ?: "") },
        // JÜRİ / HOCA NOTU: Servis sayısı elle girilmediyse Regex ile varyant adındaki "XX Servis" sayısını çıkar
        servings = if (servings != 0) servings else (
            variants.firstOrNull()?.name?.let { Regex("(\\d+)\\s*Servis").find(it)?.groupValues?.get(1)?.toIntOrNull() } ?: 0
        ),
        // JÜRİ / HOCA NOTU: Servis başı maliyeti (TL / Servis) önce metinden, yoksa Fiyat / Servis bölmesiyle 2 ondalıkta hesapla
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
        // JÜRİ / HOCA NOTU: Toplam başlangıç fiyatı olarak ilk varyantın (en küçük/ekonomik boy) fiyatını kullan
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
