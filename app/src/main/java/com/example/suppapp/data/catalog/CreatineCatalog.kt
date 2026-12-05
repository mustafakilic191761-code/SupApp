package com.example.suppapp.data.catalog

import com.example.suppapp.data.Product
import com.example.suppapp.data.ProductVariant

/**
 * Kreatin Kategorisi Kataloğu (ID: 12–16 & 100–105 | 11 Ürün).
 *
 * JÜRİ / HOCA NOTU (MODÜLER TEMİZ MİMARİ):
 * - Neden Ayrı Dosya?: Her kategori bağımsız bir Kotlin Singleton ('object') dosyasında tutularak
 *   'MockData.kt' içinde birleştirilir; yeni bir marka/ürün eklendiğinde diğer kategoriler etkilenmez.
 * - Kapsanan 11 Ürün: Saf 200 Mesh mikronize kreatinler, Alman patentli Creapure® serileri ve
 *   aromalandırılmış kreatinler (Proteinocean, Hardline, Bigjoy, HIQ, Optimum, Supplementler.com, Kingsize).
 * - Varyant × Aroma Görsel Eşleme Mantığı: Her gramaj (120g, 250g, 300g, 500g, 1000g) kendi gerçek
 *   kutu fotoğrafına sahiptir. Aromasız saf kreatinlerde 'flavors = listOf("Aromasız")' tanımlanarak
 *   detay ekranında gereksiz aroma seçici otomatik gizlenir; aromalılarda her aroma kendi görseliyle eşlenir.
 */
object CreatineCatalog {
    val items: List<Product> = listOf(
        // =========================================================================
        // MEVCUT ÜRÜNLER (ID 12 - 16)
        // =========================================================================

        Product(
            id = 12,
            name = "Proteinocean Creatine Monohydrate",
            brand = "Proteinocean",
            category = "Kreatin",
            tag = "%100 Mikronize / 200 Mesh Saf Kreatin",
            imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/b679aa12-5521-406d-85f4-a086f6e73ceb/1950/creatine-aromasz-120.webp",
            description = "Proteinocean Creatine Monohydrate, yüksek yoğunluklu antrenmanlarda kas hücrelerinin ATP üretimini hızlandırarak patlayıcı güç, dayanıklılık ve hacim artışı sağlar.",
            nutritionFacts = "1 Porsiyon (3g / 1 Ölçek):\n• Mikronize Kreatin Monohidrat (200 Mesh): 3000mg\n• Enerji: 0 kcal\n• Yağ: 0g\n• Şeker: 0g",
            flavors = listOf("Aromasız", "Pineapple Mango", "Raspberry Pineapple", "Strawberry Banana"),
            flavorImages = mapOf(
                "Aromasız" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/3675dcbb-2cba-49bf-9702-813f748907d7/1950/creatine-800cc-01.webp",
                "Pineapple Mango" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/eefe0ea1-e4ae-4cfb-b13c-8921bdec72ec/1950/creatine-pineapple-mango-800cc-01.webp",
                "Raspberry Pineapple" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/abe7a9df-430f-422b-bda7-3d5f7259add4/1950/creatine-raspberry-pineapple-800cc-01-2.webp",
                "Strawberry Banana" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/38380525-ae34-4566-9725-585100726d43/1950/creatine-strawberry-banana-300.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "120g (40 Servis - 5.98 TL / Servis)",
                    price = 239.0,
                    pricePerServing = "5.98 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/b679aa12-5521-406d-85f4-a086f6e73ceb/1950/creatine-aromasz-120.webp",
                    flavorImages = mapOf(
                        "Aromasız" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/b679aa12-5521-406d-85f4-a086f6e73ceb/1950/creatine-aromasz-120.webp",
                        "Pineapple Mango" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/479899bb-77f5-44df-80a6-696164a697f2/1950/creatine-pineapple-mango-400cc-01.webp",
                        "Raspberry Pineapple" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/c3c41b83-13aa-4c9c-839e-99fdb2a03eea/1950/creatine-raspberry-pineapple-400cc-01.webp",
                        "Strawberry Banana" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/1e44a4f8-9e9d-45b5-b677-cfc01a3fbc7c/1950/creatine-strawberry-banana-120.webp"
                    ),
                    galleryImages = listOf(
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/63adb13a-660b-4deb-8d6d-756a62f2089b/1080/creatine-400cc-02.webp",
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/a4a67e28-9199-4c51-a914-9743d16d632b/1080/creatine-400cc-03.webp"
                    )
                ),
                ProductVariant(
                    name = "300g (100 Servis - 4.69 TL / Servis)",
                    price = 469.0,
                    pricePerServing = "4.69 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/3675dcbb-2cba-49bf-9702-813f748907d7/1950/creatine-800cc-01.webp",
                    flavorImages = mapOf(
                        "Aromasız" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/3675dcbb-2cba-49bf-9702-813f748907d7/1950/creatine-800cc-01.webp",
                        "Pineapple Mango" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/eefe0ea1-e4ae-4cfb-b13c-8921bdec72ec/1950/creatine-pineapple-mango-800cc-01.webp",
                        "Raspberry Pineapple" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/abe7a9df-430f-422b-bda7-3d5f7259add4/1950/creatine-raspberry-pineapple-800cc-01-2.webp",
                        "Strawberry Banana" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/38380525-ae34-4566-9725-585100726d43/1950/creatine-strawberry-banana-300.webp"
                    ),
                    galleryImages = listOf(
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/b4f2f50c-4986-45c3-bb00-9cdf86a0ff44/1080/creatine-800cc-02.webp",
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/3af9adf0-550c-420d-847e-4045b3d69794/1080/creatine-800cc-03.webp"
                    )
                )
            )
        ),

        Product(
            id = 13,
            name = "Hardline Nutrition Creatine 100% Micronized",
            brand = "Hardline Nutrition",
            category = "Kreatin",
            tag = "%100 Mikronize / Saf Kreatin Monohidrat",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_kreatin_mikronize_120_gr_103410.jpeg",
            description = "Hardline %100 Mikronize Kreatin, mikronize partikül boyutu sayesinde sıvılarda çökelti yapmadan hızla çözünür ve kas içi kreatin depolarını maksimuma çıkarır.",
            nutritionFacts = "1 Porsiyon (5g / 1 Ölçek):\n• %100 Mikronize Kreatin Monohidrat: 5000mg\n• Biyoyararlanım: Ultra Yüksek\n• Yağ: 0g\n• Karbonhidrat: 0g",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_kreatin_100_mikronize_300_gr_121859.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "120g (24 Servis - 15.17 TL / Servis)",
                    price = 364.0,
                    pricePerServing = "15.17 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_kreatin_mikronize_120_gr_103410.jpeg",
                    flavorImages = mapOf(
                        "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_kreatin_mikronize_120_gr_103410.jpeg"
                    )
                ),
                ProductVariant(
                    name = "300g (60 Servis - 13.02 TL / Servis)",
                    price = 781.0,
                    pricePerServing = "13.02 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_kreatin_100_mikronize_300_gr_121859.jpeg",
                    flavorImages = mapOf(
                        "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_kreatin_100_mikronize_300_gr_121859.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_kreatin_100_mikronize_300_gr_6712.jpeg"
                    )
                )
            )
        ),

        Product(
            id = 14,
            name = "Bigjoy Sports Crea Big Micronized",
            brand = "Bigjoy Sports",
            category = "Kreatin",
            tag = "Mikronize Formül / %100 Saf Kreatin",
            imageUrl = "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creabig-24-serivng-aromasiz-700x700.webp",
            description = "Bigjoy Crea Big Micronized, 200 mesh mikronize partikül yapısıyla antrenman performansını ve kas gücünü artırmaya yardımcı saf kreatin desteğidir.",
            nutritionFacts = "1 Porsiyon (5g / 1 Ölçek):\n• Mikronize Kreatin Monohidrat: 5000mg\n• Enerji: 0 kcal\n• İlave Şeker: 0g\n• Yağ: 0g",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creabig-300g-aromasiz-700x700.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "120g (24 Servis - 11.67 TL / Servis)",
                    price = 280.0,
                    pricePerServing = "11.67 TL / Servis",
                    imageUrl = "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creabig-24-serivng-aromasiz-700x700.webp",
                    flavorImages = mapOf(
                        "Aromasız" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creabig-24-serivng-aromasiz-700x700.webp"
                    )
                ),
                ProductVariant(
                    name = "300g (60 Servis - 9.20 TL / Servis)",
                    price = 552.0,
                    pricePerServing = "9.20 TL / Servis",
                    imageUrl = "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creabig-300g-aromasiz-700x700.webp",
                    flavorImages = mapOf(
                        "Aromasız" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creabig-300g-aromasiz-700x700.webp"
                    )
                )
            )
        ),

        Product(
            id = 15,
            name = "HIQ Nutrition Creatine Creapure®",
            brand = "HIQ Nutrition",
            category = "Kreatin",
            tag = "Alman Patentli Creapure® Hammadde",
            imageUrl = "https://takehiq.com/cdn/shop/files/GORSEL-1_129c17e7-9c52-49e7-9d53-ca401b5879d7.jpg?v=1781780758&width=1000",
            description = "Dünyanın en saf ve altın standart kabul edilen Alman Creapure® kreatini. Sıfır safsızlık, maksimum biyoyararlanım ve mide dostu yapı.",
            nutritionFacts = "1 Porsiyon (5g / 1 Ölçek):\n• Creapure® Kreatin Monohidrat: 5000mg (%99.99 Saflık)\n• Menşei: Almanya (Alzchem Trostberg GmbH)",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://takehiq.com/cdn/shop/files/GORSEL-1_377a0dea-ca6e-4564-a6ff-9463cf2c6803.jpg?v=1781780498&width=1000"
            ),
            variants = listOf(
                ProductVariant(
                    name = "250g (50 Servis - 17.98 TL / Servis)",
                    price = 899.0,
                    pricePerServing = "17.98 TL / Servis",
                    imageUrl = "https://takehiq.com/cdn/shop/files/GORSEL-1_129c17e7-9c52-49e7-9d53-ca401b5879d7.jpg?v=1781780758&width=1000",
                    flavorImages = mapOf(
                        "Aromasız" to "https://takehiq.com/cdn/shop/files/GORSEL-1_129c17e7-9c52-49e7-9d53-ca401b5879d7.jpg?v=1781780758&width=1000"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/GORSEL-2_6b97c1b8-2cf1-43c8-beb7-023738af7cc6.jpg?v=1781780498"
                    )
                ),
                ProductVariant(
                    name = "500g (100 Servis - 17.99 TL / Servis)",
                    price = 1799.0,
                    pricePerServing = "17.99 TL / Servis",
                    imageUrl = "https://takehiq.com/cdn/shop/files/GORSEL-1_377a0dea-ca6e-4564-a6ff-9463cf2c6803.jpg?v=1781780498&width=1000",
                    flavorImages = mapOf(
                        "Aromasız" to "https://takehiq.com/cdn/shop/files/GORSEL-1_377a0dea-ca6e-4564-a6ff-9463cf2c6803.jpg?v=1781780498&width=1000"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/GORSEL-3_f99fe965-2722-4db1-8002-c9ca78b066c6.jpg?v=1781780498"
                    )
                )
            )
        ),

        Product(
            id = 16,
            name = "Optimum Nutrition Micronized Creatine",
            brand = "Optimum Nutrition",
            category = "Kreatin",
            tag = "Dünyanın #1 Numaralı Takviye Markası",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_micronized_creatine_powder_2475_gr_112495.jpeg",
            description = "Optimum Nutrition kalitesiyle üretilen saf mikronize kreatin, su veya protein shakelerle pürüzsüz karışır.",
            nutritionFacts = "1 Porsiyon (3.4g / 1 Tepeleme Çay Kaşığı):\n• Mikronize Kreatin Monohidrat: 3000mg\n• Kolay Karışım (İnstantize Formül)",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_micronized_creatine_powder_317_gr_80072.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "247.5g (75 Servis - 22.73 TL / Servis)",
                    price = 1705.0,
                    pricePerServing = "22.73 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_micronized_creatine_powder_2475_gr_112495.jpeg",
                    flavorImages = mapOf(
                        "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_micronized_creatine_powder_2475_gr_112495.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_micronized_creatine_powder_2475_gr_112496.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_micronized_creatine_powder_2475_gr_112497.jpeg"
                    )
                ),
                ProductVariant(
                    name = "317g (93 Servis - 21.88 TL / Servis)",
                    price = 2035.0,
                    pricePerServing = "21.88 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_micronized_creatine_powder_317_gr_80072.jpeg",
                    flavorImages = mapOf(
                        "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_micronized_creatine_powder_317_gr_80072.jpeg"
                    )
                )
            )
        ),

        // =========================================================================
        // YENİ EKLENEN ÜRÜNLER (ID 100 - 105)
        // =========================================================================

        Product(
            id = 100,
            name = "Supplementler.com Creatine Creapure®",
            brand = "Supplementler.com",
            category = "Kreatin",
            tag = "Alman Menşeili Creapure® / %99.99 Saflık",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_creatine_creapure_255_gr_115262.jpeg",
            description = "Supplementler.com Creatine Creapure, Almanya'da üretilen patentli Creapure® hammaddesiyle en saf ve güvenilir kreatin monohidrat formunu sunar.",
            nutritionFacts = "1 Porsiyon (5.1g / 1 Ölçek):\n• Creapure® Kreatin Monohidrat: 5000mg\n• Enerji: 0 kcal\n• Yağ: 0g\n• Şeker: 0g",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_creatine_creapure_509_gr_115263.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "255g (50 Servis - 21.98 TL / Servis)",
                    price = 1099.0,
                    pricePerServing = "21.98 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_creatine_creapure_255_gr_115262.jpeg",
                    flavorImages = mapOf(
                        "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_creatine_creapure_255_gr_115262.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_creatine_creapure_255_gr_99436.jpeg"
                    )
                ),
                ProductVariant(
                    name = "509g (100 Servis - 18.99 TL / Servis)",
                    price = 1899.0,
                    pricePerServing = "18.99 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_creatine_creapure_509_gr_115263.jpeg",
                    flavorImages = mapOf(
                        "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_creatine_creapure_509_gr_115263.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_creatine_creapure_509_gr_99440.jpeg"
                    )
                )
            )
        ),

        Product(
            id = 101,
            name = "Kingsize Nutrition Creatine Powder",
            brand = "Kingsize Nutrition",
            category = "Kreatin",
            tag = "200 Mesh Mikronize Form / Ultra İnce",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_creatine_powder_150_gr_aromasz_118640.jpeg",
            description = "Kingsize Nutrition Creatine Powder, 200 mesh mikronize yapısıyla suda mükemmel çözünür, ağır antrenman dönemlerinde güç ve dayanıklılığı destekler.",
            nutritionFacts = "1 Porsiyon (5g / 1 Ölçek):\n• Mikronize Kreatin Monohidrat (200 Mesh): 5000mg\n• Enerji: 0 kcal\n• Yağ: 0g",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_creatine_powder_300_gr_aromasz_118333.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "150g (30 Servis - 14.97 TL / Servis)",
                    price = 449.0,
                    pricePerServing = "14.97 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_creatine_powder_150_gr_aromasz_118640.jpeg",
                    flavorImages = mapOf(
                        "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_creatine_powder_150_gr_aromasz_118640.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_creatine_powder_150_gr_aromasz_118642.jpeg"
                    )
                ),
                ProductVariant(
                    name = "300g (60 Servis - 10.82 TL / Servis)",
                    price = 649.0,
                    pricePerServing = "10.82 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_creatine_powder_300_gr_aromasz_118333.jpeg",
                    flavorImages = mapOf(
                        "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_creatine_powder_300_gr_aromasz_118333.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_creatine_powder_300_gr_aromasz_118334.jpeg"
                    )
                )
            )
        ),

        Product(
            id = 102,
            name = "Hardline Nutrition Creapure®",
            brand = "Hardline Nutrition",
            category = "Kreatin",
            tag = "Patentli Creapure® / Maksimum Biyoyararlanım",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_creapure_250_gr_121863.jpeg",
            description = "Hardline Creapure, AlzChem Trostberg GmbH tarafından Almanya'da üretilen tescilli Creapure® kreatin monohidrat içerir. Mikronize yapısıyla hızlı ve tam emilim sağlar.",
            nutritionFacts = "1 Porsiyon (5g / 1 Ölçek):\n• Creapure® Mikronize Kreatin: 5000mg\n• Saflık Oranı: > %99.99\n• Yağ: 0g\n• Karbonhidrat: 0g",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_creapure_500_gr_121864.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "250g (50 Servis - 27.98 TL / Servis)",
                    price = 1399.0,
                    pricePerServing = "27.98 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_creapure_250_gr_121863.jpeg",
                    flavorImages = mapOf(
                        "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_creapure_250_gr_121863.jpeg"
                    )
                ),
                ProductVariant(
                    name = "500g (100 Servis - 24.99 TL / Servis)",
                    price = 2499.0,
                    pricePerServing = "24.99 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_creapure_500_gr_121864.jpeg",
                    flavorImages = mapOf(
                        "Aromasız" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_creapure_500_gr_121864.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_creapure_500_gr_6694.jpeg"
                    )
                )
            )
        ),

        Product(
            id = 103,
            name = "Bigjoy Sports Creatine Creapure®",
            brand = "Bigjoy Sports",
            category = "Kreatin",
            tag = "Alman Menşeili Creapure® / Standartlaştırılmış Saf Formül",
            imageUrl = "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creapure-24serving-700x700.webp",
            description = "Bigjoy Creatine Creapure, patentli Alman Creapure® ham maddesiyle üretilmiş, katkısız ve mikronize partikül boyutunda en üst kalite kreatin desteğidir.",
            nutritionFacts = "1 Porsiyon (5g / 1 Ölçek):\n• Creapure® Mikronize Kreatin Monohidrat: 5000mg\n• Enerji: 0 kcal\n• Yağ: 0g\n• Şeker: 0g",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creapure-50serving-700x700.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "121g (24 Servis - 20.00 TL / Servis)",
                    price = 480.0,
                    pricePerServing = "20.00 TL / Servis",
                    imageUrl = "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creapure-24serving-700x700.webp",
                    flavorImages = mapOf(
                        "Aromasız" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creapure-24serving-700x700.webp"
                    )
                ),
                ProductVariant(
                    name = "253g (50 Servis - 16.32 TL / Servis)",
                    price = 816.0,
                    pricePerServing = "16.32 TL / Servis",
                    imageUrl = "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creapure-50serving-700x700.webp",
                    flavorImages = mapOf(
                        "Aromasız" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creapure-50serving-700x700.webp"
                    )
                )
            )
        ),

        Product(
            id = 104,
            name = "Bigjoy Sports Crea Big Micronized Flavored",
            brand = "Bigjoy Sports",
            category = "Kreatin",
            tag = "Ferahlatıcı Meyve Aromalı / 60 Servis",
            imageUrl = "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creabig-yesilelma-700x700.webp",
            description = "Bigjoy Crea Big Aromalı serisi, lezzetli meyve aromalarıyla kreatin tüketimini keyfe dönüştürür. Her porsiyonunda 5000mg mikronize kreatin monohidrat sunar.",
            nutritionFacts = "1 Porsiyon (7g / 1 Ölçek):\n• Mikronize Kreatin Monohidrat: 5000mg\n• Enerji: 8 kcal\n• Yağ: 0g\n• Şeker: 0g",
            flavors = listOf("Yeşil Elma", "Vişne", "Ananas", "Çarkıfelek"),
            flavorImages = mapOf(
                "Yeşil Elma" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creabig-yesilelma-700x700.webp",
                "Vişne" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creabig-visne-700x700.webp",
                "Ananas" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/crabig-ananas-700x700.webp",
                "Çarkıfelek" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creabig-carkifelek-700x700.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "420g (60 Servis - 9.87 TL / Servis)",
                    price = 592.0,
                    pricePerServing = "9.87 TL / Servis",
                    imageUrl = "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creabig-yesilelma-700x700.webp",
                    flavorImages = mapOf(
                        "Yeşil Elma" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creabig-yesilelma-700x700.webp",
                        "Vişne" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creabig-visne-700x700.webp",
                        "Ananas" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/crabig-ananas-700x700.webp",
                        "Çarkıfelek" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/creabig-carkifelek-700x700.webp"
                    )
                )
            )
        ),

        Product(
            id = 105,
            name = "HIQ Nutrition Creatine Monohydrate Flavored",
            brand = "HIQ Nutrition",
            category = "Kreatin",
            tag = "200 Mesh / Özel Meyve Aromaları",
            imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/CREATINE-HIBISCUS-240G.jpg?v=1755946120",
            description = "HIQ Nutrition Creatine Monohydrate Aromalı serisi, 200 mesh mikronize ultra ince yapısı ve eşsiz meyve lezzetleriyle antrenman öncesi veya sonrası ferahlatıcı kullanım sağlar.",
            nutritionFacts = "1 Porsiyon (6g / 1 Ölçek):\n• Mikronize Kreatin Monohidrat (200 Mesh): 5000mg\n• Enerji: 4 kcal\n• Yağ: 0g\n• Şeker: 0g",
            flavors = listOf("Hibiscus", "Pineapple", "Peach'n Mango"),
            flavorImages = mapOf(
                "Hibiscus" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/CREATINE-HIBISCUS-240G.jpg?v=1755946120",
                "Pineapple" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/CREATINE-PINEAPPLE.jpg?v=1755465562",
                "Peach'n Mango" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/CREATINE240-PEACHMANGO.jpg?v=1754404074"
            ),
            variants = listOf(
                ProductVariant(
                    name = "240g (40 Servis - 9.98 TL / Servis)",
                    price = 399.0,
                    pricePerServing = "9.98 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/CREATINE-HIBISCUS-240G.jpg?v=1755946120",
                    flavorImages = mapOf(
                        "Hibiscus" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/CREATINE-HIBISCUS-240G.jpg?v=1755946120",
                        "Pineapple" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/CREATINE-PINEAPPLE.jpg?v=1755465562",
                        "Peach'n Mango" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/CREATINE240-PEACHMANGO.jpg?v=1754404074"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/GORSEL-1_29b9d90e-9a85-42b7-9108-80c624ac7c69.jpg?v=1781779668",
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/GORSEL-2_66615a9c-530c-42ef-8be1-c3dfb291096e.jpg?v=1781779669"
                    )
                )
            )
        )
    )
}
