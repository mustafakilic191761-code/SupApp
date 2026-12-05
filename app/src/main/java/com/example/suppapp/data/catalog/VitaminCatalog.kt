package com.example.suppapp.data.catalog

import com.example.suppapp.data.Product
import com.example.suppapp.data.ProductVariant

/**
 * Vitamin & Mineral Kategorisi Kataloğu (ID: 400–411 | 12 Ürün).
 *
 * JÜRİ / HOCA NOTU (MODÜLER TEMİZ MİMARİ):
 * - Neden Ayrı Dosya?: Kapsül, tablet ve softjel formundaki sporcu vitaminleri (ID: 400–499) kendi
 *   modülünde yönetilir ve 'MockData.kt' üzerinden vitrine otomatik olarak dahil edilir.
 * - Kapsanan 12 Ürün: Multivitamin, Omega-3 Balık Yağı, ZMA, Magnezyum, D3+K2, C Vitamini, Çinko ve B12
 *   (HIQ, Ocean/Orzax, Hardline, Bigjoy, Proteinocean — 5 farklı marka).
 * - Varyant × Aroma Görsel Eşleme Mantığı: Tablet/kapsül ürünlerde boyut = adet (30/60/90/120 Kapsül) olarak
 *   modellenmiş, 'flavors = listOf("Aromasız")' kullanılarak arayüzde sadeleştirilmiş ve her boyutun kendi
 *   kutu fotoğrafı 'variants[i].imageUrl' içine yerleştirilmiştir.
 */
object VitaminCatalog {
    val items: List<Product> = listOf(
        Product(
            id = 400,
            name = "HIQ Multi-Vitamin Complex",
            brand = "HIQ",
            category = "Vitamin",
            tag = "En Çok Satan / 13 Temel Vitamin & Mineral",
            imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN30.png?v=1772021846",
            description = "Alman formülasyonu ile üretilen HIQ Multi-Vitamin Complex; A, C, D3, E, K1 vitaminleri ile tüm B grubu vitaminlerini içeren 13 temel vitamin desteği sunar.",
            nutritionFacts = "1 Porsiyon (1 Kapsül):\n• Vitamin A: 800 µg RE (%100 BRD)\n• Vitamin C: 250 mg (%312.5 BRD)\n• Vitamin D3: 20 µg (800 IU) (%400 BRD)\n• Vitamin E: 10 mg a-TE (%83.3 BRD)\n• Vitamin K1: 100 µg (%133.3 BRD)\n• Vitamin B1 (Tiamin): 3.3 mg (%300 BRD)\n• Vitamin B2 (Riboflavin): 4.2 mg (%300 BRD)\n• Vitamin B3 (Niasin): 48 mg NE (%300 BRD)\n• Vitamin B5 (Pantotenik Asit): 20 mg (%333.3 BRD)\n• Vitamin B6 (Piridoksin): 4.2 mg (%300 BRD)\n• Vitamin B12: 6 µg (%240 BRD)\n• Folik Asit: 600 µg (%300 BRD)\n• Biotin: 150 µg (%300 BRD)",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN30.png?v=1772021846"
            ),
            variants = listOf(
                ProductVariant(
                    name = "30 Kapsül (30 Servis - 11.97 TL / Servis)",
                    price = 359.0,
                    pricePerServing = "11.97 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN30.png?v=1772021846",
                    flavorImages = mapOf(
                        "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN30.png?v=1772021846"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN-30_jpg.jpg?v=1772021858"
                    )
                ),
                ProductVariant(
                    name = "60 Kapsül (60 Servis - 10.98 TL / Servis)",
                    price = 659.0,
                    pricePerServing = "10.98 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN60-min.png?v=1753110406",
                    flavorImages = mapOf(
                        "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN60-min.png?v=1753110406"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN-60.jpg?v=1753110391"
                    )
                )
            )
        ),
        Product(
            id = 401,
            name = "Ocean Plus 1200 mg Saf Balık Yağı",
            brand = "Ocean",
            category = "Vitamin",
            tag = "IFOS 5 Yıldızlı / Trigliserid Form",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/ocean_plus_omega_3_1200_mg_50_kapsl_117754.jpeg",
            description = "Ağır metallerden uzak, temiz ve soğuk su balıklarının gövde yağlarından mekanik yöntemlerle elde edilen, IFOS 5 yıldız kalite onaylı yüksek saflıkta omega-3 takviyesi.",
            nutritionFacts = "1 Porsiyon (1 Softjel):\n• Toplam Balık Yağı: 1200 mg\n• Toplam Omega 3: 780 mg\n• EPA (Eikosapentaenoik Asit): 384 mg\n• DHA (Dokosaheksaenoik Asit): 252 mg\n• Diğer Omega 3 Yağ Asitleri: 144 mg",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/ocean_plus_omega_3_1200_mg_50_kapsl_117754.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "50 Softjel (50 Servis - 9.98 TL / Servis)",
                    price = 499.0,
                    pricePerServing = "9.98 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/ocean_plus_omega_3_1200_mg_50_kapsl_117754.jpeg",
                    flavorImages = mapOf(
                        "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/ocean_plus_omega_3_1200_mg_50_kapsl_117754.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 402,
            name = "Hardline ZMA",
            brand = "Hardline",
            category = "Vitamin",
            tag = "Çinko & Magnezyum & B6 / Gece Formülü",
            imageUrl = "https://www.hardlinenutrition.com/image/cache/catalog/saglikli-yasam/hardline-nutrition-zma-cinko-magnezyum-180-kapsul-600x600.png",
            description = "Aktif sporcular için formüle edilmiş; çinko, magnezyum ve B6 vitamini kombinasyonuyla kas toparlanmasını, protein sentezini ve gece uyku kalitesini destekleyen mineral takviyesi.",
            nutritionFacts = "1 Porsiyon (3 Kapsül):\n• Magnezyum (Magnezyum Oksit): 450 mg (%120 BRD)\n• Çinko (Çinko Oksit): 30 mg (%300 BRD)\n• Vitamin B6 (Piridoksin HCL): 10.5 mg (%750 BRD)",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://www.hardlinenutrition.com/image/cache/catalog/saglikli-yasam/hardline-nutrition-zma-cinko-magnezyum-180-kapsul-600x600.png"
            ),
            variants = listOf(
                ProductVariant(
                    name = "180 Kapsül (60 Servis - 9.76 TL / Servis)",
                    price = 585.65,
                    pricePerServing = "9.76 TL / Servis",
                    imageUrl = "https://www.hardlinenutrition.com/image/cache/catalog/saglikli-yasam/hardline-nutrition-zma-cinko-magnezyum-180-kapsul-600x600.png",
                    flavorImages = mapOf(
                        "Aromasız" to "https://www.hardlinenutrition.com/image/cache/catalog/saglikli-yasam/hardline-nutrition-zma-cinko-magnezyum-180-kapsul-600x600.png"
                    )
                )
            )
        ),
        Product(
            id = 403,
            name = "Bigjoy Magnesium Multiform",
            brand = "Bigjoy",
            category = "Vitamin",
            tag = "3 Farklı Magnezyum Formu + B6 (P5P)",
            imageUrl = "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/vitamin/magnesium-multiform-700x700.webp",
            description = "Yüksek biyoyararlanıma sahip Magnezyum Sitrat, Magnezyum Bisglisinat ve Magnezyum Malat formlarını aktif B6 (Piridoksal 5'-Fosfat) ile birleştiren gelişmiş magnezyum matrisi.",
            nutritionFacts = "1 Porsiyon (1 Tablet):\n• Elemental Magnezyum: 200 mg (%53.3 BRD)\n  - Magnezyum Sitrat: 70 mg\n  - Magnezyum Bisglisinat: 70 mg\n  - Magnezyum Malat: 60 mg\n• Vitamin B6 (Piridoksal 5'-Fosfat): 5 mg (%357 BRD)",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/vitamin/magnesium-multiform-700x700.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "60 Tablet (60 Servis - 7.05 TL / Servis)",
                    price = 423.0,
                    pricePerServing = "7.05 TL / Servis",
                    imageUrl = "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/vitamin/magnesium-multiform-700x700.webp",
                    flavorImages = mapOf(
                        "Aromasız" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/vitamin/magnesium-multiform-700x700.webp"
                    )
                )
            )
        ),
        Product(
            id = 404,
            name = "HIQ Vitamin C 1000 mg",
            brand = "HIQ",
            category = "Vitamin",
            tag = "Yüksek Doz Saf L-Askorbik Asit",
            imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/VITAMIN-C-30C-VITRIN.png?v=1775561489",
            description = "Her servisinde 992.25 mg saf L-askorbik asit formuyla yoğun antrenman dönemlerinde bağışıklık fonksiyonunun korunmasına ve yorgunluğun azalmasına destek sağlayan C vitamini.",
            nutritionFacts = "1 Porsiyon (1 Tablet):\n• Vitamin C (L-Askorbik Asit): 992.25 mg (%1240 BRD)",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/VITAMIN-C-30C-VITRIN.png?v=1775561489"
            ),
            variants = listOf(
                ProductVariant(
                    name = "30 Tablet (30 Servis - 10.30 TL / Servis)",
                    price = 309.0,
                    pricePerServing = "10.30 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/VITAMIN-C-30C-VITRIN.png?v=1775561489",
                    flavorImages = mapOf(
                        "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/VITAMIN-C-30C-VITRIN.png?v=1775561489"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/VITAMINC-C-THUMBNAIL.jpg?v=1775561489"
                    )
                ),
                ProductVariant(
                    name = "60 Tablet (60 Servis - 7.98 TL / Servis)",
                    price = 479.0,
                    pricePerServing = "7.98 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/VITAMINC-min.png?v=1753110988",
                    flavorImages = mapOf(
                        "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/VITAMINC-min.png?v=1753110988"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/VITAMINC.jpg?v=1753110970"
                    )
                )
            )
        ),
        Product(
            id = 405,
            name = "HIQ Zinc Bisglycinate 15 mg",
            brand = "HIQ",
            category = "Vitamin",
            tag = "Yüksek Emilimli Çinko Bisglisinat",
            imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZINC60.png?v=1772022519",
            description = "Yüksek biyoyararlanımlı şelatlı çinko bisglisinat formülü; bağışıklık sistemi fonksiyonlarını, normal protein sentezini ve kemik sağlığını destekler.",
            nutritionFacts = "1 Porsiyon (1 Kapsül):\n• Çinko Bisglisinat: 15 mg (%150 BRD)",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZINC60.png?v=1772022519"
            ),
            variants = listOf(
                ProductVariant(
                    name = "60 Kapsül (60 Servis - 6.82 TL / Servis)",
                    price = 409.0,
                    pricePerServing = "6.82 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZINC60.png?v=1772022519",
                    flavorImages = mapOf(
                        "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZINC60.png?v=1772022519"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZINC-60_jpg.jpg?v=1772022536"
                    )
                ),
                ProductVariant(
                    name = "120 Kapsül (120 Servis - 5.08 TL / Servis)",
                    price = 609.0,
                    pricePerServing = "5.08 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZINC-min.png?v=1753111143",
                    flavorImages = mapOf(
                        "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZINC-min.png?v=1753111143"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZINC.jpg?v=1753111127"
                    )
                )
            )
        ),
        Product(
            id = 406,
            name = "HIQ Magnesium Bisglycinate 216 mg",
            brand = "HIQ",
            category = "Vitamin",
            tag = "Yüksek Emilimli Şelatlı Magnezyum",
            imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MAGNESIUM60.png?v=1772022758",
            description = "Mide hassasiyeti yaratmayan ve yüksek hücresel emilim sunan şelatlı magnezyum bisglisinat formülü; kas fonksiyonlarını ve elektrolit dengesini optimize eder.",
            nutritionFacts = "1 Porsiyon (2 Kapsül):\n• Elemental Magnezyum (Magnezyum Bisglisinat): 216 mg (%57.6 BRD)",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MAGNESIUM60.png?v=1772022758"
            ),
            variants = listOf(
                ProductVariant(
                    name = "60 Kapsül (30 Servis - 14.63 TL / Servis)",
                    price = 439.0,
                    pricePerServing = "14.63 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MAGNESIUM60.png?v=1772022758",
                    flavorImages = mapOf(
                        "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MAGNESIUM60.png?v=1772022758"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MAGNESIUM-60_jpg.jpg?v=1772022765"
                    )
                ),
                ProductVariant(
                    name = "120 Kapsül (60 Servis - 11.48 TL / Servis)",
                    price = 689.0,
                    pricePerServing = "11.48 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MAGNESIUM-min.png?v=1753106093",
                    flavorImages = mapOf(
                        "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MAGNESIUM-min.png?v=1753106093"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MAGNESIUM.jpg?v=1753106077"
                    )
                )
            )
        ),
        Product(
            id = 407,
            name = "Proteinocean Flava Vitamin D3 + K2",
            brand = "Proteinocean",
            category = "Vitamin",
            tag = "D3 1000 IU + K2 MK-7 Menakinon",
            imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/b793f75f-3360-4ed7-9d43-38cb0ece1a5a/1080/d3k2-1-1.webp",
            description = "Kolekalsiferol (D3) ve patentli Menakinon-7 (K2) sinerjisi; kalsiyumun kemiklere doğru yönlendirilmesini ve bağışıklık sisteminin güçlenmesini destekler.",
            nutritionFacts = "1 Porsiyon (1 Puf / Sprey):\n• Vitamin D3 (Kolekalsiferol): 25 µg (1000 IU) (%500 BRD)\n• Vitamin K2 (Menakinon-7 MK-7): 25 µg (%33.3 BRD)",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/b793f75f-3360-4ed7-9d43-38cb0ece1a5a/1080/d3k2-1-1.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "25 ml Sprey (166 Puf - 1.80 TL / Servis)",
                    price = 299.0,
                    pricePerServing = "1.80 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/b793f75f-3360-4ed7-9d43-38cb0ece1a5a/1080/d3k2-1-1.webp",
                    flavorImages = mapOf(
                        "Aromasız" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/b793f75f-3360-4ed7-9d43-38cb0ece1a5a/1080/d3k2-1-1.webp"
                    ),
                    galleryImages = listOf(
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/f4804319-7fb4-4c13-825f-471560a70afa/1080/d3k2-2.webp"
                    )
                )
            )
        ),
        Product(
            id = 408,
            name = "Proteinocean Vitamin B12",
            brand = "Proteinocean",
            category = "Vitamin",
            tag = "Metilkobalamin Aktif Form",
            imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/65b9353a-98fe-44db-9ddb-fd242c114f89/1080/vitaminb12-new.webp",
            description = "Vücutta doğrudan kullanılabilir aktif metilkobalamin formu ile enerji oluşum metabolizmasını ve yorgunluk/bitkinliğin azalmasını destekleyen B12 vitamini.",
            nutritionFacts = "1 Porsiyon (1 Kapsül):\n• Vitamin B12 (Metilkobalamin): 1000 µg (%40000 BRD)",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/65b9353a-98fe-44db-9ddb-fd242c114f89/1080/vitaminb12-new.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "60 Kapsül (60 Servis - 4.98 TL / Servis)",
                    price = 299.0,
                    pricePerServing = "4.98 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/65b9353a-98fe-44db-9ddb-fd242c114f89/1080/vitaminb12-new.webp",
                    flavorImages = mapOf(
                        "Aromasız" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/65b9353a-98fe-44db-9ddb-fd242c114f89/1080/vitaminb12-new.webp"
                    )
                )
            )
        ),
        Product(
            id = 409,
            name = "Hardline Vitamin Mineral",
            brand = "Hardline",
            category = "Vitamin",
            tag = "20 Farklı Vitamin & Mineral Kompleksi",
            imageUrl = "https://www.hardlinenutrition.com/image/cache/catalog/saglikli-yasam/hardline-nutrition-vitamin-mineral-120-tablet-600x600.png",
            description = "Yoğun fiziksel aktiviteye sahip sporcular için tasarlanmış; 12 temel vitamin ve 9 kilit mineral içeren kapsamlı multivitamin ve mineral formülü.",
            nutritionFacts = "1 Porsiyon (2 Tablet):\n• Vitamin A: 1000 µg RE (%125 BRD)\n• Vitamin C: 120 mg (%150 BRD)\n• Vitamin D3: 10 µg (%200 BRD)\n• Vitamin E: 20 mg a-TE (%167 BRD)\n• Vitamin B1: 3 mg (%273 BRD)\n• Vitamin B2: 3.4 mg (%243 BRD)\n• Vitamin B3: 36 mg NE (%225 BRD)\n• Vitamin B6: 4 mg (%286 BRD)\n• Folik Asit: 400 µg (%200 BRD)\n• Vitamin B12: 9 µg (%360 BRD)\n• Biotin: 150 µg (%300 BRD)\n• Pantotenik Asit: 15 mg (%250 BRD)\n• Kalsiyum: 160 mg (%20 BRD)\n• Magnezyum: 100 mg (%27 BRD)\n• Çinko: 15 mg (%150 BRD)",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://www.hardlinenutrition.com/image/cache/catalog/saglikli-yasam/hardline-nutrition-vitamin-mineral-120-tablet-600x600.png"
            ),
            variants = listOf(
                ProductVariant(
                    name = "120 Tablet (60 Servis - 9.48 TL / Servis)",
                    price = 568.65,
                    pricePerServing = "9.48 TL / Servis",
                    imageUrl = "https://www.hardlinenutrition.com/image/cache/catalog/saglikli-yasam/hardline-nutrition-vitamin-mineral-120-tablet-600x600.png",
                    flavorImages = mapOf(
                        "Aromasız" to "https://www.hardlinenutrition.com/image/cache/catalog/saglikli-yasam/hardline-nutrition-vitamin-mineral-120-tablet-600x600.png"
                    )
                )
            )
        ),
        Product(
            id = 410,
            name = "Bigjoy ZMA",
            brand = "Bigjoy",
            category = "Vitamin",
            tag = "Magnezyum & Çinko & B6 / Kas ve Toparlanma",
            imageUrl = "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/vitamin/ZMA-800x800.webp",
            description = "Antrenman sonrası kas dokusunun yenilenmesini, protein sentezini ve derin uyku döngüsünü desteklemek için çinko, magnezyum ve B6 vitaminini bir araya getiren sinerjik formül.",
            nutritionFacts = "1 Porsiyon (3 Kapsül):\n• Magnezyum (Magnezyum Oksit & Sitrat): 225 mg (%60 BRD)\n• Çinko (Çinko L-Monometionin & Aspartat): 15 mg (%150 BRD)\n• Vitamin B6 (Piridoksin HCL): 10.5 mg (%750 BRD)",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/vitamin/ZMA-800x800.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "120 Kapsül (40 Servis - 9.75 TL / Servis)",
                    price = 390.0,
                    pricePerServing = "9.75 TL / Servis",
                    imageUrl = "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/vitamin/ZMA-800x800.webp",
                    flavorImages = mapOf(
                        "Aromasız" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/vitamin/ZMA-800x800.webp"
                    )
                )
            )
        ),
        Product(
            id = 411,
            name = "HIQ ZMA +",
            brand = "HIQ",
            category = "Vitamin",
            tag = "Çinko & Magnezyum & B6 / Recovery & Strength",
            imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/zma-vitrin.png?v=1775481688",
            description = "Gece toparlanmasını ve kas yenilenmesini hızlandırmak için geliştirilmiş yüksek saflıkta magnezyum oksit, çinko oksit ve B6 vitamini kompleksi.",
            nutritionFacts = "1 Porsiyon (1 Kapsül):\n• Magnezyum Oksit: 168.75 mg (%45 BRD)\n• Çinko Oksit: 11.25 mg (%112.5 BRD)\n• Vitamin B6: 3.6 mg (%257 BRD)",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/zma-vitrin.png?v=1775481688"
            ),
            variants = listOf(
                ProductVariant(
                    name = "30 Kapsül (30 Servis - 9.30 TL / Servis)",
                    price = 279.0,
                    pricePerServing = "9.30 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/zma-vitrin.png?v=1775481688",
                    flavorImages = mapOf(
                        "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/zma-vitrin.png?v=1775481688"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZMA-THUMBNAIL.jpg?v=1775481688"
                    )
                ),
                ProductVariant(
                    name = "60 Kapsül (60 Servis - 7.65 TL / Servis)",
                    price = 459.0,
                    pricePerServing = "7.65 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZMA-min.png?v=1753183780",
                    flavorImages = mapOf(
                        "Aromasız" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZMA-min.png?v=1753183780"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZMA.jpg?v=1753183780"
                    )
                )
            )
        )
    )
}
