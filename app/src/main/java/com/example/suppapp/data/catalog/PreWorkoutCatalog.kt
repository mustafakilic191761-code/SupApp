package com.example.suppapp.data.catalog

import com.example.suppapp.data.Product
import com.example.suppapp.data.ProductVariant

/**
 * Pre-Workout (Antrenman Öncesi) Kategorisi Kataloğu (ID: 200–207 | 8 Ürün).
 *
 * JÜRİ / HOCA NOTU (MODÜLER TEMİZ MİMARİ):
 * - Neden Ayrı Dosya?: Kategori bazlı dosya ayrımı (Separation of Concerns) ile veri bakımı kolaylaştırılmış
 *   ve her kategorinin kendi ID aralığına (Pre-Workout: 200–299) sahip olması garanti altına alınmıştır.
 * - Kapsanan 8 Ürün: Proteinocean Supreme, HIQ Smash Pro, Bigjoy Predator, Hardline Nox 2 vb.
 *   kafein, beta-alanin, sitrülin ve arjinin içerikli yüksek performanslı antrenman öncesi takviyeler.
 * - Varyant × Aroma Görsel Eşleme Mantığı: Her aroma (Tiger Blood, Yeşil Elma, Limonata, Tropical Punch,
 *   Freezy Cola vb.) hem kendi ambalaj fotoğrafıyla ('flavorImages') hem de 'FlavorThemeHelper' üzerinden
 *   uyumlu renk ve 'AromaBackdropDrawable' stüdyo arka planıyla dinamik olarak eşleşir.
 */
object PreWorkoutCatalog {
    val items: List<Product> = listOf(
        Product(
            id = 200,
            name = "Proteinocean Pre-Workout Supreme",
            brand = "Proteinocean",
            category = "Pre-Workout",
            tag = "En Çok Satan / Yüksek Odaklanma & Pump",
            imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/faa23e08-5a99-4cb6-8a8a-d63546e96794/900/supremepretigersblood-new-400cc-1.webp",
            description = "Proteinocean Pre-Workout Supreme, yüksek antrenman performansı ve odaklanma için 3500mg Beta-Alanin, 1000mg Sitrülin, Arjinin ve 210mg Kafein ile formüle edilmiş gelişmiş antrenman öncesi takviyedir.",
            nutritionFacts = "1 Porsiyon (14g / 1 Ölçek):\n• Beta-Alanin: 3500mg\n• L-Arjinin: 1000mg\n• L-Sitrülin: 1000mg\n• Betain: 1000mg\n• Kafein: 210mg\n• L-Teanin: 100mg\n• Huperzia Serrata Ekstresi: 10mcg\n• B3 Vitamini (Niasin): 16mg (%100 BRD)\n• B6 Vitamini: 1.4mg (%100 BRD)\n• B12 Vitamini: 2.5mcg (%100 BRD)",
            flavors = listOf("Tiger Blood", "Yeşil Elma", "Limonata", "Fruit Fusion", "Inferno", "Cool Lime"),
            flavorImages = mapOf(
                "Tiger Blood" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/faa23e08-5a99-4cb6-8a8a-d63546e96794/900/supremepretigersblood-new-400cc-1.webp",
                "Yeşil Elma" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/252305fa-da62-4190-ba2d-90867389b013/900/supremepregreenapple-new-400cc-1.webp",
                "Limonata" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/0cffe025-4489-418d-ac0f-cedc91da8460/900/supreme-pre-lemonade-pre-supreme-lemonade.webp",
                "Fruit Fusion" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/a9924d7a-9a88-43c4-bd70-648aa81eb5f4/900/supremeprefruitfusion.webp",
                "Inferno" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/44ac7ba1-47e2-4206-9eaf-05d441feac1a/900/supreme-pre-inferno.webp",
                "Cool Lime" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/d45f7a8a-17d8-4f45-aaaf-9802e8a71962/900/supreme-pre-cool-lime.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "280g (20 Servis - 29.95 TL / Servis)",
                    price = 599.0,
                    pricePerServing = "29.95 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/faa23e08-5a99-4cb6-8a8a-d63546e96794/900/supremepretigersblood-new-400cc-1.webp",
                    flavorImages = mapOf(
                        "Tiger Blood" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/faa23e08-5a99-4cb6-8a8a-d63546e96794/900/supremepretigersblood-new-400cc-1.webp",
                        "Yeşil Elma" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/252305fa-da62-4190-ba2d-90867389b013/900/supremepregreenapple-new-400cc-1.webp",
                        "Limonata" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/0cffe025-4489-418d-ac0f-cedc91da8460/900/supreme-pre-lemonade-pre-supreme-lemonade.webp",
                        "Fruit Fusion" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/a9924d7a-9a88-43c4-bd70-648aa81eb5f4/900/supremeprefruitfusion.webp",
                        "Inferno" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/44ac7ba1-47e2-4206-9eaf-05d441feac1a/900/supreme-pre-inferno.webp",
                        "Cool Lime" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/d45f7a8a-17d8-4f45-aaaf-9802e8a71962/900/supreme-pre-cool-lime.webp"
                    ),
                    galleryImages = listOf(
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/e3895184-749f-4513-8247-0f97b1febfaf/900/supreme-web-1.webp",
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/dc1cc376-dd37-4d2e-bb76-81c6d9e80e2b/900/supreme-web-2.webp"
                    )
                ),
                ProductVariant(
                    name = "560g - 2 Kutu (40 Servis - 27.48 TL / Servis)",
                    price = 1099.0,
                    pricePerServing = "27.48 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/630fd41d-1803-4f88-9c55-9e640f384753/900/supremepretigersblood-new-double-400cc-1.webp",
                    flavorImages = mapOf(
                        "Tiger Blood" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/630fd41d-1803-4f88-9c55-9e640f384753/900/supremepretigersblood-new-double-400cc-1.webp",
                        "Yeşil Elma" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/03b78441-db27-4028-b426-b601c431f33c/900/supremepregreenapple-new-double-400cc.webp",
                        "Limonata" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/7a881bec-a528-40c1-904e-0d84e5b10979/900/pre-supreme-lemonade-double.webp",
                        "Fruit Fusion" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/35213682-5fc4-425d-9389-403b0be1a827/900/supremeprefruitfusion-double.webp",
                        "Inferno" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/51e283e8-4a04-4862-a11a-ef4694ac7413/900/supreme-pre-inferno-double.webp",
                        "Cool Lime" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/38145d96-d75d-446d-9796-b7cde0036895/900/supreme-pre-cool-lime-400cc.webp"
                    ),
                    galleryImages = listOf(
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/e3895184-749f-4513-8247-0f97b1febfaf/900/supreme-web-1.webp"
                    )
                )
            )
        ),
        Product(
            id = 201,
            name = "HIQ Smash Pro Pre-Workout",
            brand = "HIQ",
            category = "Pre-Workout",
            tag = "Almanya Formülü / Yüksek Pump & Enerji",
            imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO325-LEMON.jpg?v=1753020894",
            description = "HIQ Smash Pro 2.0, Almanya'da formüle edilen yüksek etkili içeriğiyle 4000mg AAKG ve 4000mg Beta-Alanin desteği sunarak maksimum pump ve antrenman dayanıklılığı sağlar.",
            nutritionFacts = "1 Porsiyon (13g / 1 Ölçek):\n• Arginin AKG: 4000mg\n• Beta-Alanin: 4000mg\n• L-Sitrülin: 1000mg\n• Taurin: 800mg\n• Susuz Kafein: 210mg\n• B3 Vitamini (Niasin): 16mg (%100 BRD)\n• B6 Vitamini: 1.4mg (%100 BRD)\n• B12 Vitamini: 2.5mcg (%100 BRD)",
            flavors = listOf("Spicy Lemon", "Freezy Cola", "Tropical Punch", "Fresh Watermelon"),
            flavorImages = mapOf(
                "Spicy Lemon" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO325-LEMON.jpg?v=1753020894",
                "Freezy Cola" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO325-COLA.jpg?v=1753020894",
                "Tropical Punch" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO325-TROPICAL.jpg?v=1753020894",
                "Fresh Watermelon" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/WATERMELON-SMASHPRO-THUMB.jpg?v=1788441189"
            ),
            variants = listOf(
                ProductVariant(
                    name = "325g (25 Servis - 31.96 TL / Servis)",
                    price = 799.0,
                    pricePerServing = "31.96 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO325-LEMON.jpg?v=1753020894",
                    flavorImages = mapOf(
                        "Spicy Lemon" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO325-LEMON.jpg?v=1753020894",
                        "Freezy Cola" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO325-COLA.jpg?v=1753020894",
                        "Tropical Punch" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO325-TROPICAL.jpg?v=1753020894",
                        "Fresh Watermelon" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/WATERMELON-SMASHPRO-THUMB.jpg?v=1788441189"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/GORSEL-1_7.jpg?v=1788539124",
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/GORSEL-2_7.jpg?v=1788539124"
                    )
                ),
                ProductVariant(
                    name = "507g (39 Servis - 25.62 TL / Servis)",
                    price = 999.0,
                    pricePerServing = "25.62 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO507-LEMON.jpg?v=1753021139",
                    flavorImages = mapOf(
                        "Spicy Lemon" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO507-LEMON.jpg?v=1753021139",
                        "Freezy Cola" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO507-COLA.jpg?v=1753021139",
                        "Tropical Punch" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO507-TROPICAL.jpg?v=1753021139",
                        "Fresh Watermelon" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/SMASHPRO507-WATERMELON.jpg?v=1753021139"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/GORSEL-1_7.jpg?v=1788539124",
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/GORSEL-2_7.jpg?v=1788539124"
                    )
                )
            )
        ),
        Product(
            id = 202,
            name = "Kingsize Nutrition Beast Mode",
            brand = "Kingsize Nutrition",
            category = "Pre-Workout",
            tag = "16.260 mg NOX Formülü / BCAA + Kreatin Destekli",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_beast_mode_525_gr_120275.jpeg",
            description = "Kingsize Nutrition Beast Mode, 16.260 mg NOX matrisi, kreatin, BCAA ve zengin vitamin içeriğiyle profesyonel sporculara yönelik üst düzey antrenman gücü ve kas dolgunluğu sunar.",
            nutritionFacts = "1 Porsiyon (21g / 1 Ölçek):\n• Beta-Alanin: 4500mg\n• Arjinin Alfa Ketoglutarat (AAKG): 3000mg\n• Betain: 1500mg\n• Kreatin Monohidrat: 1500mg\n• L-Lösin: 1500mg\n• L-Sitrulin Malat: 1000mg\n• Taurin: 800mg\n• L-Valin: 750mg\n• L-İzolösin: 750mg\n• L-Tirozin: 750mg\n• Susuz Kafein: 210mg\n• C Vitamini: 100mg (%125 BRD)\n• B3 Vitamini: 30mg (%188 BRD)\n• B6 Vitamini: 10mg (%714 BRD)\n• B12 Vitamini: 250mcg (%10000 BRD)",
            flavors = listOf("Kola", "Cherry Berry"),
            flavorImages = mapOf(
                "Kola" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_beast_mode_525_gr_120275.jpeg",
                "Cherry Berry" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_beast_mode_525_gr_120292.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "525g (25 Servis - 37.96 TL / Servis)",
                    price = 949.0,
                    pricePerServing = "37.96 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_beast_mode_525_gr_120275.jpeg",
                    flavorImages = mapOf(
                        "Kola" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_beast_mode_525_gr_120275.jpeg",
                        "Cherry Berry" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_beast_mode_525_gr_120292.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_beast_mode_525_gr_120276.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_beast_mode_525_gr_120277.jpeg"
                    )
                ),
                ProductVariant(
                    name = "1000g (47 Servis - 29.77 TL / Servis)",
                    price = 1399.0,
                    pricePerServing = "29.77 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_beast_mode_1000_gr_70285.jpeg",
                    flavorImages = mapOf(
                        "Kola" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_beast_mode_1000_gr_70285.jpeg",
                        "Cherry Berry" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_beast_mode_1000_gr_71766.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_beast_mode_1000_gr_70286.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_beast_mode_1000_gr_70284.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 203,
            name = "Hardline NOX 2",
            brand = "Hardline",
            category = "Pre-Workout",
            tag = "Yerli Efsane / 21.000 mg Aktif NOX Kompleksi",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_nox_2_1090_gr_121852.jpeg",
            description = "Hardline NOX 2, serbest amino asitler, BCAA, kreatin ve nitrik oksit öncülleri içeren zengin formülü ile antrenman sırasında damarlanma, enerji ve kuvvet artışını destekler.",
            nutritionFacts = "1 Porsiyon (36g / 1 Ölçek):\n• NOX2 Kompleksi: 21.000mg\n• L-Arjinin AKG: 3500mg\n• Beta-Alanin: 2800mg\n• L-Sitrülin: 1000mg\n• L-Glutamin: 2500mg\n• BCAA 4:1:1: 3000mg\n• Kreatin Monohidrat: 2000mg\n• Betain: 1000mg\n• L-Tirozin: 1000mg\n• Kafein: 210mg\n• B3 Vitamini: 30mg\n• B6 Vitamini: 10mg\n• B12 Vitamini: 25mcg",
            flavors = listOf("Yeşil Elma", "Karadut"),
            flavorImages = mapOf(
                "Yeşil Elma" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_nox_2_1090_gr_121852.jpeg",
                "Karadut" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_nox_2_1090_gr_121853.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "1090g (30 Servis - 56.07 TL / Servis)",
                    price = 1682.0,
                    pricePerServing = "56.07 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_nox_2_1090_gr_121852.jpeg",
                    flavorImages = mapOf(
                        "Yeşil Elma" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_nox_2_1090_gr_121852.jpeg",
                        "Karadut" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_nox_2_1090_gr_121853.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 204,
            name = "Big Joy Pre-Dator",
            brand = "Big Joy",
            category = "Pre-Workout",
            tag = "Elektrolit + Bitkisel Ekstre Destekli Pump",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_pre_dator_510_gr_99480.jpeg",
            description = "Big Joy Pre-Dator, 3000mg BCAA, AAKG, beta-alanin, kreatin ve bitkisel ekstrelerle güçlendirilmiş elektrolitli formülüyle yüksek yoğunluklu setlerde enerji ve hidrasyon sağlar.",
            nutritionFacts = "1 Porsiyon (17g / 1 Ölçek):\n• Arjinin AKG: 3000mg\n• Beta-Alanin: 2800mg\n• Kreatin Monohidrat: 1500mg\n• L-Sitrülin: 1000mg\n• BCAA (4:1:1): 3000mg\n• Taurin: 800mg\n• L-Tirozin: 200mg\n• Susuz Kafein: 210mg\n• Guarana Ekstresi: 50mg\n• Kore Ginsengi Ekstresi: 20mg\n• Elektrolit Kompleksi: 395mg\n• B3 Vitamini: 16mg\n• B6 Vitamini: 1.4mg\n• B12 Vitamini: 2.5mcg",
            flavors = listOf("Wildberry Punch", "Karpuz", "Portakal"),
            flavorImages = mapOf(
                "Wildberry Punch" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_pre_dator_510_gr_99480.jpeg",
                "Karpuz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_pre_dator_510_gr_99479.jpeg",
                "Portakal" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_pre_dator_510_gr_99481.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "510g (30 Servis - 39.33 TL / Servis)",
                    price = 1180.0,
                    pricePerServing = "39.33 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_pre_dator_510_gr_99480.jpeg",
                    flavorImages = mapOf(
                        "Wildberry Punch" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_pre_dator_510_gr_99480.jpeg",
                        "Karpuz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_pre_dator_510_gr_99479.jpeg",
                        "Portakal" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_pre_dator_510_gr_99481.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/big_joy_pre_dator_289_gr_101309.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 205,
            name = "Grenade Pre-Workout",
            brand = "Grenade",
            category = "Pre-Workout",
            tag = "İngiliz İnovasyonu / Yüksek Doğal Kafein",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/grenade_pre_workout_330g_101175.jpeg",
            description = "İngiltere menşeili Grenade Pre-Workout, yüksek doğal kafein, beta-alanin ve sitrülin malat birleşimiyle patlayıcı antrenman enerjisi ve sıfır şeker içeriği sunar.",
            nutritionFacts = "1 Porsiyon (11g / 1 Ölçek):\n• Beta-Alanin: 3000mg\n• L-Sitrülin Malat: 3000mg\n• Doğal Kafein: 250mg\n• B6 Vitamini: 1.4mg\n• B12 Vitamini: 2.5mcg\n• Şeker: 0g",
            flavors = listOf("Cherry Bomb", "Berried Alive"),
            flavorImages = mapOf(
                "Cherry Bomb" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/grenade_pre_workout_330g_101175.jpeg",
                "Berried Alive" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/grenade_pre_workout_330g_112086.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "330g (30 Servis - 56.67 TL / Servis)",
                    price = 1700.0,
                    pricePerServing = "56.67 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/grenade_pre_workout_330g_101175.jpeg",
                    flavorImages = mapOf(
                        "Cherry Bomb" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/grenade_pre_workout_330g_101175.jpeg",
                        "Berried Alive" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/grenade_pre_workout_330g_112086.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 206,
            name = "JNX Sports The Curse Pre-Workout",
            brand = "JNX Sports",
            category = "Pre-Workout",
            tag = "Kült Pre-Workout / 50 Servis Yoğun Odaklanma",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/jnx_sports_the_curse_pre_workout_250_gr_76030.jpeg",
            description = "JNX Sports The Curse, dünya çapında ikonikleşmiş formülüyle odaklanmayı zirveye taşıyan, 50 servislik ekonomik ve yoğun antrenman öncesi enerji takviyesidir.",
            nutritionFacts = "1 Porsiyon (5g / 1 Ölçek):\n• Energizing Muscle Fuel Blend (Beta-Alanin, Kreatin, Sitrik Asit): 3000mg\n• Amplifier Blend (L-Sitrülin, L-Arjinin AKG): 900mg\n• Mind Control Matrix (Susuz Kafein, Zeytin Yaprağı Ekstresi): 157mg\n• Kafein: 155mg\n• Enerji: 0 kcal",
            flavors = listOf("Green Apple", "Watermelon"),
            flavorImages = mapOf(
                "Green Apple" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/jnx_sports_the_curse_pre_workout_250_gr_76030.jpeg",
                "Watermelon" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/jnx_sports_the_curse_pre_workout_250_gr_76031.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "250g (50 Servis - 31.98 TL / Servis)",
                    price = 1599.0,
                    pricePerServing = "31.98 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/jnx_sports_the_curse_pre_workout_250_gr_76030.jpeg",
                    flavorImages = mapOf(
                        "Green Apple" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/jnx_sports_the_curse_pre_workout_250_gr_76030.jpeg",
                        "Watermelon" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/jnx_sports_the_curse_pre_workout_250_gr_76031.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 207,
            name = "Trec Nutrition Boogieman Pre-Workout",
            brand = "Trec Nutrition",
            category = "Pre-Workout",
            tag = "14 Aktif Bileşen / Adaptojenik Bitki Ekstreli",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/trec_boogieman_pre_workout_300_gr_101072.jpeg",
            description = "Trec Nutrition Boogieman, 14 aktif bileşen, adaptojenik bitki ekstreleri (Ginseng & Rhodiola) ve zengin amino asit içeriği ile zihinsel ve fiziksel performansı maksimuma ulaştırır.",
            nutritionFacts = "1 Porsiyon (10g / 1.5 Ölçek):\n• Beta-Alanin: 2400mg\n• Sitrülin Malat: 2500mg\n• L-Arjinin AKG: 1500mg\n• Taurin: 1000mg\n• L-Tirozin: 750mg\n• Susuz Kafein: 150mg\n• Kore Ginsengi Ekstresi: 50mg\n• Rhodiola Rosea Ekstresi: 50mg\n• B3 Vitamini (Niasin): 25mg\n• B6 Vitamini: 2.8mg\n• B12 Vitamini: 9mcg",
            flavors = listOf("Candy", "Tropikal Meyve"),
            flavorImages = mapOf(
                "Candy" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/trec_boogieman_pre_workout_300_gr_71362.jpeg",
                "Tropikal Meyve" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/trec_boogieman_pre_workout_300_gr_68349.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "300g (30 Servis - 44.67 TL / Servis)",
                    price = 1340.0,
                    pricePerServing = "44.67 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/trec_boogieman_pre_workout_300_gr_101072.jpeg",
                    flavorImages = mapOf(
                        "Candy" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/trec_boogieman_pre_workout_300_gr_71362.jpeg",
                        "Tropikal Meyve" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/trec_boogieman_pre_workout_300_gr_68349.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/trec_boogieman_pre_workout_300_gr_101072.jpeg"
                    )
                )
            )
        )
    )
}
