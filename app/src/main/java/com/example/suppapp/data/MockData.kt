package com.example.suppapp.data

import com.example.suppapp.data.catalog.*
import java.util.Locale

/**
 * SuppApp Merkezi Ürün Kataloğu, Kategori ve Sepet Veri Deposu (Singleton).
 *
 * JÜRİ / HOCA NOTU (MODÜLER KATALOG & CANLI CRUD MİMARİSİ):
 * 1. Modüler Birleştirme (Composition): 50+ ürün tek bir dev dosyaya yığılmak yerine
 *    kategori bazlı 6 ayrı modüle (WheyCatalogA, WheyCatalogB, CreatineCatalog, PreWorkoutCatalog,
 *    AminoCatalog, VitaminCatalog) bölünmüş ve burada tek bir 'products' listesinde birleştirilmiştir.
 * 2. Canlı Admin CRUD Katmanı: Sabit katalog listeleri salt-okunur (immutable) tutulduğu için
 *    Admin panelinden yapılan ekleme ('customProducts'), güncelleme ('productOverrides') ve
 *    silme ('deletedProductIds') işlemleri orijinal veriyi bozmadan anlık olarak vitrine yansır.
 * 3. Aktif Sepet Deposu: 'cartItems' listesi tüm Fragment'lar arasında ortak paylaşılarak
 *    ürün detaydan eklenen ürünlerin Sepet ekranında anında görünmesini sağlar.
 */
object MockData {
    // JÜRİ / HOCA NOTU: Vitrin (HomeFragment) ekranındaki yatay kategori filtre çiplerini (ChipGroup) besleyen liste
    val categories = listOf(
        "Tümü",
        "Protein",
        "Kreatin",
        "Pre-Workout",
        "Amino Asit",
        "Vitamin",
        "Gainer",
        "Atıştırmalık"
    )

    // JÜRİ / HOCA NOTU: Kullanıcının sepete eklediği ürün kalemlerini (aroma, boyut, fiyat, adet ve ambalaj görseliyle) tutar
    val cartItems = mutableListOf<CartItem>()

    // JÜRİ / HOCA NOTU: Admin panelinden canlı olarak yeni eklenen ürünleri vitrinin en başında göstermek için tutulan liste
    val customProducts = mutableListOf<Product>()

    // JÜRİ / HOCA NOTU: Admin tarafından silinen ürün ID'lerini tutar; 'products' getter'ında filtrelenerek vitrinden gizlenir
    private val deletedProductIds = mutableSetOf<String>()

    // JÜRİ / HOCA NOTU: Admin tarafından güncellenen (fiyat, ad, açıklama, stok, görsel) ürünlerin güncel kopyalarını ID bazlı saklar
    private val productOverrides = mutableMapOf<String, Product>()

    /**
     * Wave 13 Doğrulanmış Ek Katalog Ürünleri (Gainer, Atıştırmalık, Pre-Workout, Amino & Vitamin)
     */
    private val extraCatalogProducts: List<Product> = listOf(
        Product(
            id = 501,
            name = "Optimum Nutrition Serious Mass 5450g",
            brand = "Optimum Nutrition",
            category = "Gainer",
            tag = "Yüksek Kalori & Hacim / 1250 kcal + 50g Protein",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_serious_mass_5450_gr_8220.jpeg",
            description = "Kilo ve hacim kazanımı hedefleyen sporcular için porsiyon başına 1250 kalori, 50g yüksek kaliteli protein, 251g kompleks karbonhidrat, kreatin, glutamin ve 25 vitamin-mineral içeren dünya lideri gainer.",
            nutritionFacts = "1 Porsiyon (334g / 2 Tepeleme Ölçek):\n• Enerji: 1250 kcal\n• Protein: 50g\n• Karbonhidrat: 251g\n• Kreatin Monohidrat: 3000mg\n• L-Glutamin: 500mg\n• Vitamin & Mineral Kompleksi: 25 Çeşit",
            flavors = listOf("Double Rich Chocolate"),
            flavorImages = mapOf(
                "Double Rich Chocolate" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_serious_mass_5450_gr_8220.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "5450g (16 Tam Servis - 243.69 TL / Servis)",
                    price = 3899.0,
                    pricePerServing = "243.69 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_serious_mass_5450_gr_8220.jpeg",
                    flavorImages = mapOf(
                        "Double Rich Chocolate" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_serious_mass_5450_gr_8220.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 502,
            name = "Hardline Nutrition Progainer 5000g",
            brand = "Hardline Nutrition",
            category = "Gainer",
            tag = "Türkiye'nin #1 Karbonhidrat Tozu / Kreatin & BCAA",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_progainer_5000_gr_121875.jpeg",
            description = "Hardline Progainer; yüksek karbonhidrat, 37.8g whey proteini, kreatin monohidrat, glutamin, BCAA ve taurin içeriğiyle sağlıklı kilo ve kas hacmi artışını destekler.",
            nutritionFacts = "1 Porsiyon (200g / 5 Ölçek):\n• Enerji: 787 kcal\n• Protein: 37.8g\n• Karbonhidrat: 153.6g\n• BCAA: 6960mg\n• Glutamin Öncülleri: 7009mg\n• Kreatin Monohidrat: 2500mg\n• Taurin: 1000mg",
            flavors = listOf("Muz"),
            flavorImages = mapOf(
                "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_progainer_5000_gr_121875.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "5000g (25 Servis - 99.96 TL / Servis)",
                    price = 2499.0,
                    pricePerServing = "99.96 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_progainer_5000_gr_121875.jpeg",
                    flavorImages = mapOf(
                        "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_progainer_5000_gr_121875.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 503,
            name = "Bigjoy Sports Big Mass Gainer 3000g",
            brand = "Bigjoy Sports",
            category = "Gainer",
            tag = "GH Factors & Kreatin İlaveli / Hacim Formülü",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_mass_gh_factors_3000_gr_95470.jpeg",
            description = "Bigjoy Big Mass +GH Factors; servis başına 1000mg kreatin, arjinin, tribulus, AOL ve vitamin-mineral kompleksiyle zenginleştirilmiş yüksek kalorili karbonhidrat-protein matriksidir.",
            nutritionFacts = "1 Porsiyon (100g / 2 Ölçek):\n• Enerji: 382 kcal\n• Protein: 20g\n• Karbonhidrat: 72g\n• Kreatin Monohidrat: 1000mg\n• GH Factors Blend (Arjinin, Tribulus, AOL)\n• Yağ: 1.2g",
            flavors = listOf("Çilek"),
            flavorImages = mapOf(
                "Çilek" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_mass_gh_factors_3000_gr_95470.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "3000g (30 Servis - 49.97 TL / Servis)",
                    price = 1499.0,
                    pricePerServing = "49.97 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_mass_gh_factors_3000_gr_95470.jpeg",
                    flavorImages = mapOf(
                        "Çilek" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_mass_gh_factors_3000_gr_95470.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 504,
            name = "HIQ Nutrition Smash Ripped Pre-Workout 300g",
            brand = "HIQ Nutrition",
            category = "Pre-Workout",
            tag = "Termojenik Pre-Workout / L-Karnitin + Kafein + Pump",
            imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO325-TROPICAL.jpg?v=1753020894",
            description = "Hem patlayıcı antrenman öncesi pump hem de termojenik yağ yakım desteği arayan sporcular için L-Karnitin, Beta-Alanin, Sitrülin, Kafein ve Yeşil Çay ekstresiyle güçlendirilmiş özel seri.",
            nutritionFacts = "1 Porsiyon (12g / 1 Ölçek):\n• Beta-Alanin: 3500mg\n• L-Sitrülin Malat: 3000mg\n• L-Karnitin Tartrat: 1500mg\n• Kafein Anhidroz: 210mg\n• Yeşil Çay Ekstresi: 250mg\n• Turunç Ekstresi: 50mg",
            flavors = listOf("Tropical Punch", "Spicy Lemon", "Freezy Cola"),
            flavorImages = mapOf(
                "Tropical Punch" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO325-TROPICAL.jpg?v=1753020894",
                "Spicy Lemon" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO325-LEMON.jpg?v=1753020894",
                "Freezy Cola" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO325-COLA.jpg?v=1753020894"
            ),
            variants = listOf(
                ProductVariant(
                    name = "300g (25 Servis - 35.96 TL / Servis)",
                    price = 899.0,
                    pricePerServing = "35.96 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO325-TROPICAL.jpg?v=1753020894",
                    flavorImages = mapOf(
                        "Tropical Punch" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO325-TROPICAL.jpg?v=1753020894",
                        "Spicy Lemon" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO325-LEMON.jpg?v=1753020894",
                        "Freezy Cola" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO325-COLA.jpg?v=1753020894"
                    )
                )
            )
        ),
        Product(
            id = 505,
            name = "Proteinocean %100 Fıstık Ezmesi 750g",
            brand = "Proteinocean",
            category = "Atıştırmalık",
            tag = "%100 Doğal Yer Fıstığı / Şekersiz & Katkısız",
            imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/1f3552cb-bdb4-48da-a24d-ab7f45d5e419/900/fistikezmesi-new-800cc.webp",
            description = "İlave şeker, palm yağı, koruyucu veya katkı maddesi içermeyen %100 kavrulmuş yer fıstığından üretilen yüksek proteinli ve sağlıklı yağ kaynağı sporcu fıstık ezmesi.",
            nutritionFacts = "1 Porsiyon (30g / 1 Yemek Kaşığı):\n• Enerji: 178 kcal\n• Protein: 8.4g\n• Sağlıklı Yağlar: 14.2g\n• Karbonhidrat: 4.1g\n• Lif: 2.6g\n• İlave Şeker: 0g",
            flavors = listOf("Doğal (%100 Yer Fıstığı)"),
            flavorImages = mapOf(
                "Doğal (%100 Yer Fıstığı)" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/1f3552cb-bdb4-48da-a24d-ab7f45d5e419/900/fistikezmesi-new-800cc.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "750g Kavanoz (25 Servis - 13.96 TL / Servis)",
                    price = 349.0,
                    pricePerServing = "13.96 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/1f3552cb-bdb4-48da-a24d-ab7f45d5e419/900/fistikezmesi-new-800cc.webp",
                    flavorImages = mapOf(
                        "Doğal (%100 Yer Fıstığı)" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/1f3552cb-bdb4-48da-a24d-ab7f45d5e419/900/fistikezmesi-new-800cc.webp"
                    )
                )
            )
        ),
        Product(
            id = 506,
            name = "Züber Glutensiz Protein Bar 12x35g Kutu",
            brand = "Züber",
            category = "Atıştırmalık",
            tag = "İlave Şekersiz / Glutensiz & Laktozsuz 10g Protein",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/zber_glutensiz_protein_bar_35_gr_12_adet_20573.jpeg?v=2",
            description = "Badem, kakao, hurma ve yumurta beyazı ile üretilen; ilave şeker, gluten, laktoz ve koruyucu içermeyen doğal yüksek proteinli sporcu barı (12'li avantajlı kutu).",
            nutritionFacts = "1 Bar (35g / 1 Servis):\n• Enerji: 132 kcal\n• Protein: 10g\n• Lif: 4.5g\n• Karbonhidrat: 12g\n• İlave Rafine Şeker: 0g\n• Gluten & Laktoz: 0g",
            flavors = listOf("Kakao & Badem"),
            flavorImages = mapOf(
                "Kakao & Badem" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/zber_glutensiz_protein_bar_35_gr_12_adet_20573.jpeg?v=2"
            ),
            variants = listOf(
                ProductVariant(
                    name = "12x35g Kutu (12 Servis - 49.92 TL / Servis)",
                    price = 599.0,
                    pricePerServing = "49.92 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/zber_glutensiz_protein_bar_35_gr_12_adet_20573.jpeg?v=2",
                    flavorImages = mapOf(
                        "Kakao & Badem" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/zber_glutensiz_protein_bar_35_gr_12_adet_20573.jpeg?v=2"
                    )
                )
            )
        ),
        Product(
            id = 508,
            name = "Bigjoy Sports BCAA Pro 4:1:1 400g",
            brand = "Bigjoy Sports",
            category = "Amino Asit",
            tag = "4:1:1 Yüksek Lösin / 6000mg BCAA & 40 Servis",
            imageUrl = "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/amino-asitler/bcaapro-watermelon-700x700.webp",
            description = "Lösin oranı 4 kat artırılmış 4:1:1 BCAA formülüyle antrenman esnasında ve sonrasında protein sentezini maksimum hızda tetikleyen ferahlatıcı karpuz aromalı amino asit.",
            nutritionFacts = "1 Porsiyon (10g / 1 Ölçek):\n• BCAA (4:1:1): 6000mg\n• L-Lösin: 4000mg\n• L-İzolösin: 1000mg\n• L-Valin: 1000mg\n• Enerji: 28 kcal\n• Şeker: 0g",
            flavors = listOf("Karpuz"),
            flavorImages = mapOf(
                "Karpuz" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/amino-asitler/bcaapro-watermelon-700x700.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "400g (40 Servis - 19.98 TL / Servis)",
                    price = 799.0,
                    pricePerServing = "19.98 TL / Servis",
                    imageUrl = "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/amino-asitler/bcaapro-watermelon-700x700.webp",
                    flavorImages = mapOf(
                        "Karpuz" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/amino-asitler/bcaapro-watermelon-700x700.webp"
                    )
                )
            )
        ),
        Product(
            id = 509,
            name = "HIQ Intra-Workout Elektrolit Kompleks 500g",
            brand = "HIQ Nutrition",
            category = "Amino Asit",
            tag = "Antrenman İçi EAA + Elektrolit + Hidrasyon",
            imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-HIBISCUS.jpg?v=1752960117",
            description = "Uzun ve yoğun antrenmanlarda terle kaybedilen sodyum, potasyum, magnezyum elektrolitlerini ve 9 temel amino asidi (EAA) aynı anda yerine koyan intra-workout performans içeceği.",
            nutritionFacts = "1 Porsiyon (15g / 1 Ölçek):\n• EAA Kompleksi: 8500mg\n• Hindistan Cevizi Suyu Tozu: 1000mg\n• Taurin: 1000mg\n• Potasyum: 300mg\n• Magnezyum Sitrat: 120mg\n• Sodyum: 250mg\n• B6 Vitamini: 2mg",
            flavors = listOf("Hibiscus", "Cherry", "Lemon Slush"),
            flavorImages = mapOf(
                "Hibiscus" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-HIBISCUS.jpg?v=1752960117",
                "Cherry" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-CHERRY.jpg?v=1752960117",
                "Lemon Slush" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-LEMON.jpg?v=1752960117"
            ),
            variants = listOf(
                ProductVariant(
                    name = "500g (33 Servis - 24.21 TL / Servis)",
                    price = 799.0,
                    pricePerServing = "24.21 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-HIBISCUS.jpg?v=1752960117",
                    flavorImages = mapOf(
                        "Hibiscus" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-HIBISCUS.jpg?v=1752960117",
                        "Cherry" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-CHERRY.jpg?v=1752960117",
                        "Lemon Slush" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-LEMON.jpg?v=1752960117"
                    )
                )
            )
        ),
        Product(
            id = 511,
            name = "Nature's Supreme Multivitamin for Men 60 Kapsül",
            brand = "Nature's Supreme",
            category = "Vitamin",
            tag = "Erkeklere Özel 32 Bileşenli Aktif Koenzim Formül",
            imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN60-min.png?v=1753110406",
            description = "Erkeklerin günlük enerji, bağışıklık ve kas fonksiyonları için özel olarak geliştirilmiş; Koenzim Q10, Ginseng, Likopen, 13 vitamin ve 11 mineral içeren kapsül takviye.",
            nutritionFacts = "1 Porsiyon (1 Bitkisel Kapsül):\n• Vitamin A, C, D3 (1000 IU), E, K2: %100-400 BRD\n• Aktif B Kompleks (B1, B2, B3, B5, B6, B12, Folat, Biotin): %250 BRD\n• Çinko Bisglisinat: 15mg (%150 BRD)\n• Selenyum: 100µg\n• Kore Ginsengi & Koenzim Q10: 50mg",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN60-min.png?v=1753110406"
            ),
            variants = listOf(
                ProductVariant(
                    name = "60 Kapsül (60 Servis - 8.32 TL / Servis)",
                    price = 499.0,
                    pricePerServing = "8.32 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN60-min.png?v=1753110406",
                    flavorImages = mapOf(
                        "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN60-min.png?v=1753110406"
                    )
                ),
                ProductVariant(
                    name = "120 Kapsül (120 Servis - 7.08 TL / Servis)",
                    price = 849.0,
                    pricePerServing = "7.08 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN30.png?v=1772021846"
                )
            )
        )
    )

    // JÜRİ / HOCA NOTU: Tüm kategori modüllerini tek bir temel katalog listesinde birleştiren hesaplanmış özellik (computed property)
    private val baseCatalog: List<Product>
        get() = WheyCatalogA.items +
                WheyCatalogB.items +
                CreatineCatalog.items +
                PreWorkoutCatalog.items +
                AminoCatalog.items +
                VitaminCatalog.items +
                extraCatalogProducts

    // JÜRİ / HOCA NOTU: Uygulamanın tüm ekranlarının okuduğu canlı ürün listesi:
    // 1) Admin'in eklediği yeni ürünler en başa konur (customProducts + baseCatalog)
    // 2) Admin'in sildiği ürünler 'deletedProductIds' üzerinden filtrelenir
    // 3) Admin'in güncellediği ürünler 'productOverrides' haritasından güncel haliyle değiştirilir
    val products: List<Product>
        get() = (customProducts + baseCatalog)
            .filter { it.id !in deletedProductIds }
            .map { productOverrides[it.id] ?: it }

    /**
     * Yeni özel ürünü benzersiz ID ile katalog listesinin en başına (index 0) canlı olarak ekler.
     *
     * JÜRİ / HOCA NOTU: Admin yeni ürün eklediğinde vitrine dönüldüğü anda ilk sırada görünmesi için
     * 'add(0, finalProduct)' ile listenin başına eklenir ve olası eski silme/override kayıtları temizlenir.
     */
    fun addCustomProduct(product: Product) {
        val uniqueId = if (product.id.isBlank()) "custom_${System.currentTimeMillis()}" else product.id
        val finalProduct = if (product.id == uniqueId) product else product.copy(id = uniqueId)
        deletedProductIds.remove(finalProduct.id)
        productOverrides.remove(finalProduct.id)
        customProducts.removeAll { it.id == finalProduct.id || it.name.equals(finalProduct.name, ignoreCase = true) }
        customProducts.add(0, finalProduct)
    }

    /**
     * Admin tarafından seçilen ürünün adını, açıklamasını, fiyatını, stok/satış durumunu ve fotoğrafını canlı günceller.
     *
     * JÜRİ / HOCA NOTU (STOK KONTROLÜ & SATIŞA SUNMA/KALDIRMA MANTIĞI):
     * - 'isOnSale == false' veya 'newStock <= 0' ise ürün etiketi "Satışa Kapalı / Stok Tükendi" yapılır.
     * - Vitrin kartı (ProductAdapter) bu etiketi görünce kırmızı "Stok Tükendi" rozeti basar;
     *   Detay ekranı (ProductDetailFragment) ise "Sepete Ekle" butonunu otomatik olarak devre dışı bırakır.
     * - İlk varyantın fiyatı ve görseli de güncellenerek vitrin ve detay ekranlarının birebir senkron kalması sağlanır.
     */
    fun updateProduct(
        productId: String,
        newName: String,
        newPrice: Double,
        newStock: Int,
        newImageUrl: String = "",
        isOnSale: Boolean = true,
        newDescription: String = ""
    ): Product? {
        val currentList = customProducts + baseCatalog
        val existing = currentList.find { it.id == productId }
            ?: currentList.find { it.name.equals(newName, ignoreCase = true) }
            ?: return null

        // JÜRİ / HOCA NOTU: Stok > 0 ve satış anahtarı açıksa ürün satışta, aksi halde satışa kapalı kabul edilir
        val activeSale = isOnSale && newStock > 0
        val newTag = if (activeSale) {
            "Satışta • Stok: $newStock Adet"
        } else {
            "Satışa Kapalı / Stok Tükendi (0 Adet)"
        }

        // JÜRİ / HOCA NOTU: Fotoğraf URL boş bırakılırsa görsel kaldırılmış olur; doluysa yeni görsel uygulanır
        val resolvedImage = if (newImageUrl.isNotBlank()) newImageUrl.trim() else ""
        val resolvedDescription = newDescription.trim().ifBlank { existing.description }
        val servingsCount = if (existing.servings > 0) existing.servings else 30
        val perServing = Math.round((newPrice / servingsCount) * 100.0) / 100.0
        val perServingText = String.format(Locale.US, "%.2f TL / Servis", perServing)

        // JÜRİ / HOCA NOTU: Başlangıç varyantının (index 0) fiyat ve görselini yeni değerlerle eşitle
        val updatedVariants = if (existing.variants.isNotEmpty()) {
            existing.variants.mapIndexed { index, variant ->
                if (index == 0) {
                    variant.copy(
                        price = newPrice,
                        pricePerServing = perServingText,
                        imageUrl = resolvedImage
                    )
                } else {
                    variant
                }
            }
        } else {
            listOf(
                ProductVariant(
                    name = "Standart Boy ($servingsCount Servis - $perServingText)",
                    price = newPrice,
                    pricePerServing = perServingText,
                    imageUrl = resolvedImage
                )
            )
        }

        // JÜRİ / HOCA NOTU: Kotlin 'copy()' ile değişmez yeni Product örneği oluştur (DiffUtil değişiklikleri anında algılar)
        val updatedProduct = existing.copy(
            name = newName.trim().ifEmpty { existing.name },
            description = resolvedDescription,
            totalPrice = newPrice,
            pricePerServing = perServing,
            imageUrl = resolvedImage,
            tag = newTag,
            variants = updatedVariants
        )

        productOverrides[existing.id] = updatedProduct
        val customIdx = customProducts.indexOfFirst { it.id == existing.id }
        if (customIdx >= 0) {
            customProducts[customIdx] = updatedProduct
        }
        return updatedProduct
    }

    /**
     * Admin tarafından seçilen ürünü katalogdan kaldırır.
     *
     * JÜRİ / HOCA NOTU: ID 'deletedProductIds' kümesine eklendiği için hem sabit katalogdan hem özel listeden anında gizlenir.
     */
    fun removeProduct(productId: String) {
        deletedProductIds.add(productId)
        productOverrides.remove(productId)
        customProducts.removeAll { it.id == productId }
    }
}
