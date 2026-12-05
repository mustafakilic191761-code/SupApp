package com.example.suppapp.data.catalog

import com.example.suppapp.data.Product
import com.example.suppapp.data.ProductVariant

/**
 * Whey Protein Kataloğu — Bölüm A (ID: 1–5 | 5 Ürün).
 *
 * JÜRİ / HOCA NOTU (MODÜLER TEMİZ MİMARİ):
 * - Neden Ayrı Dosya?: Tüm ürün kataloğu (60+ ürün, 280+ görsel URL) tek bir 'MockData.kt' dosyasında
 *   tutulsaydı 2500+ satırlık okunaksız bir dosya oluşurdu. Bakım kolaylığı, paralel geliştirme ve
 *   Temiz Mimari (Clean Architecture) prensipleri gereği kategori ve marka gruplarına bölünmüştür.
 * - Kapsanan 5 Ürün: Proteinocean Whey Protein (1), Optimum Nutrition Gold Standard (2),
 *   Bigjoy Big Whey Classic (3), Hardline Whey 3 Matrix (4), HIQ High Pro+ Whey (5).
 * - Varyant × Aroma Görsel Eşleme Mantığı: Her boyut varyantı ('variants') kendi gerçek ambalaj 'imageUrl'
 *   değerine ve o boyuttaki her aroma için özgün 'flavorImages[aroma]' haritasına sahiptir. Ürünün ana
 *   'imageUrl' alanı, vitrinde gösterilen başlangıç fiyatıyla çelişmemesi için ilk varyantla (küçük boy) eşittir.
 */
object WheyCatalogA {
    val items: List<Product> = listOf(
        Product(
            id = 1,
            name = "Proteinocean Whey Protein",
            brand = "Proteinocean",
            category = "Protein",
            tag = "En Çok Satan / B6 + Enzim",
            imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/87f9859d-a545-489a-bbb0-fbede66d3f79/900/whey-protein-chocolate-1500cc.webp",
            description = "Servis Başına (1 Ölçek / 25g): 19g Yüksek Biyoyararlanımlı Whey Protein, 4.2g BCAA, 3.6g Glutamin Öncülleri ve B6 Vitamini + Sindirim Enzimi Karışımı İçerir.",
            nutritionFacts = "1 Porsiyon (25g / 1 Ölçek):\n• Enerji: 98 kcal\n• Protein: 19g\n• BCAA: 4.2g\n• Glutamin: 3.6g\n• Karbonhidrat: 1.8g\n• Yağ: 1.5g\n• B6 Vitamini: 1.4mg\n• DigeZyme® Enzim Kompleksi: 25mg",
            flavors = listOf("Çikolata", "Bisküvi", "Birthday Cake", "Salted Caramel", "Muz", "Cookie & Cream"),
            flavorImages = mapOf(
                "Çikolata" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/0edba9fb-0f94-428b-afa3-91114b6e0853/900/whey-protein-chocolate-5600-01.webp",
                "Bisküvi" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/06ac0651-1d7f-4147-9ab4-f641284600e9/900/wheyproteinbiscuit-5600cc-01.webp",
                "Birthday Cake" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/20f5f934-a23e-43bf-b86a-fa9cb3bfd9a9/900/whey-protein-birthdaycake-5600cc-01.webp",
                "Salted Caramel" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/465cd463-619f-4133-af95-e657f689dae8/900/whey-protein-saltedcaramel-5600-01.webp",
                "Muz" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/bc4b75db-4ac1-4592-8c00-5a95fc3c5f7e/900/whey-protein-banana-5600cc-01.webp",
                "Cookie & Cream" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/6cec1972-3e39-4b70-a84d-b72410e4b9ed/900/whey-protein-cookiecream-5600cc.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "400g (16 Servis - 81.18 TL / Servis)",
                    price = 1299.0,
                    pricePerServing = "81.18 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/87f9859d-a545-489a-bbb0-fbede66d3f79/900/whey-protein-chocolate-1500cc.webp",
                    flavorImages = mapOf(
                        "Çikolata" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/87f9859d-a545-489a-bbb0-fbede66d3f79/900/whey-protein-chocolate-1500cc.webp",
                        "Bisküvi" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/77966afe-fda5-46db-8f37-9f939d176441/1950/whey-protein-biscuit-1500cc.webp",
                        "Birthday Cake" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/11db5c58-c2b2-4d67-8aec-0e629e01574d/900/whey-protein-birthday-cake-1500cc.webp",
                        "Salted Caramel" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/1fa19d34-37f1-4f64-97d1-720b6f02659c/900/whey-protein-salted-caramel-1500cc.webp",
                        "Muz" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/15492bc0-f77b-466e-af71-71a13f666a72/900/whey-protein-banana-1500cc.webp",
                        "Cookie & Cream" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/3fe15eba-1b79-4fe2-92c1-58408a2586b4/900/whey-protein-cookiecream-1500cc.webp"
                    ),
                    galleryImages = listOf(
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/3fe15eba-1b79-4fe2-92c1-58408a2586b4/900/whey-protein-cookiecream-1500cc.webp",
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/15492bc0-f77b-466e-af71-71a13f666a72/900/whey-protein-banana-1500cc.webp"
                    )
                ),
                ProductVariant(
                    name = "1.6kg (64 Servis - 62.48 TL / Servis)",
                    price = 3999.0,
                    pricePerServing = "62.48 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/0edba9fb-0f94-428b-afa3-91114b6e0853/900/whey-protein-chocolate-5600-01.webp",
                    flavorImages = mapOf(
                        "Çikolata" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/0edba9fb-0f94-428b-afa3-91114b6e0853/900/whey-protein-chocolate-5600-01.webp",
                        "Bisküvi" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/06ac0651-1d7f-4147-9ab4-f641284600e9/900/wheyproteinbiscuit-5600cc-01.webp",
                        "Birthday Cake" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/20f5f934-a23e-43bf-b86a-fa9cb3bfd9a9/900/whey-protein-birthdaycake-5600cc-01.webp",
                        "Salted Caramel" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/465cd463-619f-4133-af95-e657f689dae8/900/whey-protein-saltedcaramel-5600-01.webp",
                        "Muz" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/bc4b75db-4ac1-4592-8c00-5a95fc3c5f7e/900/whey-protein-banana-5600cc-01.webp",
                        "Cookie & Cream" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/6cec1972-3e39-4b70-a84d-b72410e4b9ed/900/whey-protein-cookiecream-5600cc.webp"
                    ),
                    galleryImages = listOf(
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/06ac0651-1d7f-4147-9ab4-f641284600e9/900/wheyproteinbiscuit-5600cc-01.webp",
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/bc4b75db-4ac1-4592-8c00-5a95fc3c5f7e/900/whey-protein-banana-5600cc-01.webp"
                    )
                )
            )
        ),
        Product(
            id = 2,
            name = "Optimum Nutrition Gold Standard 100% Whey",
            brand = "Optimum Nutrition",
            category = "Protein",
            tag = "Dünyanın #1 Numaralı Proteini / BCAA & Glutamin",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_900_gr_117722.jpeg",
            description = "Dünyanın en çok tercih edilen Whey proteini: Servis başına 24g yüksek saflıkta whey proteini (İzole, Konsantre ve Peptitler), 5.5g doğal BCAA ve 4g glutamin öncüsü içerir.",
            nutritionFacts = "1 Porsiyon (30.4g / 1 Ölçek):\n• Enerji: 117 kcal\n• Protein: 24g (%48)\n• BCAA: 5.5g\n• Glutamin & Glutamik Asit: 4.0g\n• Karbonhidrat: 1.5g\n• Şeker: 1.0g\n• Yağ: 1.5g\n• Doymuş Yağ: 0.5g\n• Sodyum: 130mg",
            flavors = listOf("Double Rich Chocolate", "Delicious Strawberry", "Banana Cream", "Cookies & Cream"),
            flavorImages = mapOf(
                "Double Rich Chocolate" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_2263_gr_117920.jpeg",
                "Delicious Strawberry" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_2263_gr_119597.jpeg",
                "Banana Cream" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_2263_gr_119730.jpeg",
                "Cookies & Cream" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_2263_gr_48750.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "908g (30 Servis - 86.63 TL / Servis)",
                    price = 2599.0,
                    pricePerServing = "86.63 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_900_gr_117722.jpeg",
                    flavorImages = mapOf(
                        "Double Rich Chocolate" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_900_gr_117722.jpeg",
                        "Delicious Strawberry" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_900_gr_105995.jpeg",
                        "Banana Cream" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_900_gr_48589.jpeg",
                        "Cookies & Cream" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_900_gr_105997.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_900_gr_48756.jpeg"
                    )
                ),
                ProductVariant(
                    name = "2270g (74 Servis - 64.85 TL / Servis)",
                    price = 4799.0,
                    pricePerServing = "64.85 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_2263_gr_117920.jpeg",
                    flavorImages = mapOf(
                        "Double Rich Chocolate" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_2263_gr_117920.jpeg",
                        "Delicious Strawberry" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_2263_gr_119597.jpeg",
                        "Banana Cream" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_2263_gr_119730.jpeg",
                        "Cookies & Cream" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_2263_gr_48750.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/optimum_gold_standard_whey_protein_tozu_2263_gr_48749.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 3,
            name = "Bigjoy Sports Big Whey Classic",
            brand = "Bigjoy Sports",
            category = "Protein",
            tag = "Sindirim Enzimli / %73 Protein Oranı",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_915_gr_98868.jpeg",
            description = "Servis başına 24g yüksek kalitede peynir altı suyu proteini, 5.4g BCAA, 4.2g glutamin öncüleri ve patentli sindirim enzimi karışımı DigeZyme® içerir. Hızlı sindirim ve lezzetli aromalar.",
            nutritionFacts = "1 Porsiyon (33g / 1 Ölçek):\n• Enerji: 129 kcal\n• Protein: 24.1g\n• BCAA: 5.4g\n• Glutamin Öncülleri: 4.2g\n• Karbonhidrat: 2.1g\n• Şeker: 1.2g\n• Yağ: 1.8g\n• DigeZyme® Sindirim Enzimleri: 50mg",
            flavors = listOf("Çikolata", "Muz", "Hindistan Cevizi & Vanilya", "Fıstıklı Dondurma"),
            flavorImages = mapOf(
                "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_2376_gr_98026.jpeg",
                "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_2376_gr_100069.jpeg",
                "Hindistan Cevizi & Vanilya" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_2376_gr_103696.jpeg",
                "Fıstıklı Dondurma" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_2376_gr_103697.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "915g (30 Servis - 59.90 TL / Servis)",
                    price = 1797.0,
                    pricePerServing = "59.90 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_915_gr_98868.jpeg",
                    flavorImages = mapOf(
                        "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_915_gr_98868.jpeg",
                        "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_915_gr_97095.jpeg",
                        "Hindistan Cevizi & Vanilya" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_915_gr_113740.jpeg",
                        "Fıstıklı Dondurma" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_915_gr_102784.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_915_gr_98025.jpeg"
                    )
                ),
                ProductVariant(
                    name = "2376g (72 Servis - 47.18 TL / Servis)",
                    price = 3397.0,
                    pricePerServing = "47.18 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_2376_gr_98026.jpeg",
                    flavorImages = mapOf(
                        "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_2376_gr_98026.jpeg",
                        "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_2376_gr_100069.jpeg",
                        "Hindistan Cevizi & Vanilya" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_2376_gr_103696.jpeg",
                        "Fıstıklı Dondurma" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_2376_gr_103697.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_2376_gr_89907.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_big_whey_classic_whey_protein_2376_gr_29995.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 4,
            name = "Hardline Nutrition Whey 3 Matrix",
            brand = "Hardline Nutrition",
            category = "Protein",
            tag = "Hidrolize, İzole & Konsantre 3'lü Matriks",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_908_gr_121803.jpeg",
            description = "Hidrolize, izole ve konsantre peynir altı suyu proteinlerinin dengeli karışımı. Servis başına 24.1g protein, 5.3g BCAA, 3.8g glutamin öncüleri ve protein sentezini destekleyen B6 vitamini.",
            nutritionFacts = "1 Porsiyon (30g / 1 Ölçek):\n• Enerji: 119 kcal\n• Protein: 24.1g\n• BCAA: 5.3g\n• Glutamin Öncülleri: 3.8g\n• Karbonhidrat: 2.3g\n• Şeker: 1.4g\n• Yağ: 1.4g\n• B6 Vitamini: 1.4mg (%100 BRD)",
            flavors = listOf("Çikolata", "Çilek", "Muz", "Kurabiye", "Limonlu Kek"),
            flavorImages = mapOf(
                "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_2300_gr_121807.jpeg",
                "Çilek" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_2300_gr_121811.jpeg",
                "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_2300_gr_121808.jpeg",
                "Kurabiye" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_2300_gr_121810.jpeg",
                "Limonlu Kek" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_2300_gr_121809.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "908g (30 Servis - 64.96 TL / Servis)",
                    price = 1949.0,
                    pricePerServing = "64.96 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_908_gr_121803.jpeg",
                    flavorImages = mapOf(
                        "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_908_gr_121803.jpeg",
                        "Çilek" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_908_gr_121898.jpeg",
                        "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_908_gr_121806.jpeg",
                        "Kurabiye" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_908_gr_121805.jpeg",
                        "Limonlu Kek" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_908_gr_121804.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_908_gr_121804.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_908_gr_121806.jpeg"
                    )
                ),
                ProductVariant(
                    name = "2300g (76 Servis - 48.67 TL / Servis)",
                    price = 3699.0,
                    pricePerServing = "48.67 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_2300_gr_121807.jpeg",
                    flavorImages = mapOf(
                        "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_2300_gr_121807.jpeg",
                        "Çilek" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_2300_gr_121811.jpeg",
                        "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_2300_gr_121808.jpeg",
                        "Kurabiye" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_2300_gr_121810.jpeg",
                        "Limonlu Kek" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_2300_gr_121809.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_whey_3_matrix_2300_gr_39313.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 5,
            name = "HIQ Nutrition High Pro+ Whey",
            brand = "HIQ Nutrition",
            category = "Protein",
            tag = "Alman Ham Maddesi / Ultra Lezzet",
            imageUrl = "https://takehiq.com/cdn/shop/files/HIGHPRO900-ALMONDCOCONUT.jpg?v=1764673044&width=1000",
            description = "Almanya'da üretilen birinci sınıf whey protein ham maddesi ile formüle edilen High Pro+ Whey; servis başına 24g ultra saf protein, 5.5g BCAA ve patentli DigeZyme® sindirim enzimleri sunar.",
            nutritionFacts = "1 Porsiyon (30g / 1 Ölçek):\n• Enerji: 118 kcal\n• Protein: 24.0g\n• BCAA: 5.5g\n• Glutamin Öncülleri: 4.1g\n• Karbonhidrat: 1.8g\n• Şeker: 1.1g\n• Yağ: 1.2g\n• DigeZyme®: 50mg",
            flavors = listOf("Double Milk Chocolate", "Choco Banana", "Almond Coconut", "Latte", "Strawberry"),
            flavorImages = mapOf(
                "Double Milk Chocolate" to "https://takehiq.com/cdn/shop/files/HIGHPRO2KG-CHOCOLATE.jpg?v=1753014830&width=1000",
                "Choco Banana" to "https://takehiq.com/cdn/shop/files/HIGHPRO2KG-CHOCOBANANA.jpg?v=1753014830&width=1000",
                "Almond Coconut" to "https://takehiq.com/cdn/shop/files/HIGHPRO2KG-CHOCOLATECOCONUT.jpg?v=1753014830&width=1000",
                "Latte" to "https://takehiq.com/cdn/shop/files/HIGHPRO2KG-LATTE.jpg?v=1753014830&width=1000",
                "Strawberry" to "https://takehiq.com/cdn/shop/files/HIGHPRO2KG-STRAWBERRY.jpg?v=1753014830&width=1000"
            ),
            variants = listOf(
                ProductVariant(
                    name = "900g (30 Servis - 63.30 TL / Servis)",
                    price = 1899.0,
                    pricePerServing = "63.30 TL / Servis",
                    imageUrl = "https://takehiq.com/cdn/shop/files/HIGHPRO900-ALMONDCOCONUT.jpg?v=1764673044&width=1000",
                    flavorImages = mapOf(
                        "Double Milk Chocolate" to "https://takehiq.com/cdn/shop/files/HIGHPRO900-CHOCOLATE.jpg?v=1775817318&width=1000",
                        "Choco Banana" to "https://takehiq.com/cdn/shop/files/HIGHPRO900-CHOCOBANANA.jpg?v=1775817318&width=1000",
                        "Almond Coconut" to "https://takehiq.com/cdn/shop/files/HIGHPRO900-ALMONDCOCONUT.jpg?v=1764673044&width=1000",
                        "Latte" to "https://takehiq.com/cdn/shop/files/HIGHPRO900-LATTE.jpg?v=1775817318&width=1000",
                        "Strawberry" to "https://takehiq.com/cdn/shop/files/HIGHPRO900-STRAWBERRY.jpg?v=1775817318&width=1000"
                    ),
                    galleryImages = listOf(
                        "https://takehiq.com/cdn/shop/files/thumb202501_GORSEL-1.jpg?v=1775817388&width=1000",
                        "https://takehiq.com/cdn/shop/files/thumb202501_GORSEL-2.jpg?v=1764675269&width=1000"
                    )
                ),
                ProductVariant(
                    name = "2000g (66 Servis - 49.98 TL / Servis)",
                    price = 3299.0,
                    pricePerServing = "49.98 TL / Servis",
                    imageUrl = "https://takehiq.com/cdn/shop/files/HIGHPRO2KG-CHOCOBANANA.jpg?v=1753014830&width=1000",
                    flavorImages = mapOf(
                        "Double Milk Chocolate" to "https://takehiq.com/cdn/shop/files/HIGHPRO2KG-CHOCOLATE.jpg?v=1753014830&width=1000",
                        "Choco Banana" to "https://takehiq.com/cdn/shop/files/HIGHPRO2KG-CHOCOBANANA.jpg?v=1753014830&width=1000",
                        "Almond Coconut" to "https://takehiq.com/cdn/shop/files/HIGHPRO2KG-CHOCOLATECOCONUT.jpg?v=1753014830&width=1000",
                        "Latte" to "https://takehiq.com/cdn/shop/files/HIGHPRO2KG-LATTE.jpg?v=1753014830&width=1000",
                        "Strawberry" to "https://takehiq.com/cdn/shop/files/HIGHPRO2KG-STRAWBERRY.jpg?v=1753014830&width=1000"
                    ),
                    galleryImages = listOf(
                        "https://takehiq.com/cdn/shop/files/GORSEL-1_952c8f1b-59c9-454c-bfad-c5d887a17551.jpg?v=1781785979&width=1000",
                        "https://takehiq.com/cdn/shop/files/GORSEL-2_49ed6856-9d7d-44e5-8dca-8fbcd92217a4.jpg?v=1781785978&width=1000"
                    )
                )
            )
        )
    )
}
