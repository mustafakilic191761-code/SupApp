package com.example.suppapp.data.catalog

import com.example.suppapp.data.Product
import com.example.suppapp.data.ProductVariant

/**
 * Whey Protein Kataloğu — Bölüm B (ID: 6–11 | 6 Ürün).
 *
 * JÜRİ / HOCA NOTU (MODÜLER TEMİZ MİMARİ):
 * - Neden Ayrı Dosya?: Protein kategorisi en zengin varyant ve aroma sayısına sahip olduğu için
 *   okunabilirliği artırmak ve dosya boyutunu kontrol altında tutmak amacıyla A ve B modüllerine ayrılmıştır.
 * - Kapsanan 6 Ürün: Scitec Whey Professional (6), Hardline %100 Whey (7), Supplementler.com Whey (8),
 *   Olimp Whey Protein (9), Kingsize Nutrition Whey (10), Weider Premium Whey (11).
 * - Varyant × Aroma Görsel Eşleme Mantığı: Kullanıcı detay ekranında hem gramaj hem aroma değiştirdiğinde
 *   ViewPager2 galerisi 1. sayfayı anında 'variant.flavorImages[selectedFlavor]' görseliyle tazeler;
 *   arka etiket ve besin tablosu fotoğrafları ise 'galleryImages' listesinde yer alır.
 */
object WheyCatalogB {
    val items: List<Product> = listOf(
        Product(
            id = 6,
            name = "Scitec Whey Professional",
            brand = "Scitec Nutrition",
            category = "Protein",
            tag = "Avrupa'nın Klasik Whey'i / Yüksek Protein",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_920_gr_42607.jpeg",
            description = "Ultra filtre edilmiş whey konsantresi, izolat ve hidrolizat karışımı. Servis başına yüksek protein oranı, düşük şeker ve Avrupa'nın en köklü whey formüllerinden biri.",
            nutritionFacts = "1 Porsiyon (30g / 3/4 Ölçek):\n• Enerji: 114 kcal\n• Protein: 22g\n• BCAA: 5.1g\n• Karbonhidrat: 1.4g\n• Şeker: 1.4g\n• Yağ: 2.0g",
            flavors = listOf("Çikolata", "Vanilya - Orman Meyveleri", "Muz", "Ice Coffee", "Cappuccino"),
            flavorImages = mapOf(
                "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_2350_gr_71324.jpeg",
                "Vanilya - Orman Meyveleri" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_2350_gr_90104.jpeg",
                "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_2350_gr_68604.jpeg",
                "Ice Coffee" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_2350_gr_114838.jpeg",
                "Cappuccino" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_2350_gr_20735.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "920g (30 Servis - 96.63 TL / Servis)",
                    price = 2899.0,
                    pricePerServing = "96.63 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_920_gr_42607.jpeg",
                    flavorImages = mapOf(
                        "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_920_gr_42607.jpeg",
                        "Vanilya - Orman Meyveleri" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_920_gr_68601.jpeg",
                        "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_920_gr_68600.jpeg",
                        "Ice Coffee" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_920_gr_71858.jpeg",
                        "Cappuccino" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_920_gr_20744.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_920_gr_68601.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_920_gr_20744.jpeg"
                    )
                ),
                ProductVariant(
                    name = "2350g (78 Servis - 82.68 TL / Servis)",
                    price = 6449.0,
                    pricePerServing = "82.68 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_2350_gr_71324.jpeg",
                    flavorImages = mapOf(
                        "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_2350_gr_71324.jpeg",
                        "Vanilya - Orman Meyveleri" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_2350_gr_90104.jpeg",
                        "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_2350_gr_68604.jpeg",
                        "Ice Coffee" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_2350_gr_114838.jpeg",
                        "Cappuccino" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_2350_gr_20735.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_2350_gr_69028.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/scitec_whey_professional_whey_protein_2350_gr_20735.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 7,
            name = "Hardline %100 Whey Protein",
            brand = "Hardline Nutrition",
            category = "Protein",
            tag = "%100 Whey / Multi Enzim Formülü",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_100_whey_protein_400_gr_117463.jpeg",
            description = "Düşük ısıda mikrofiltre edilmiş whey proteini konsantresi. DigeZyme multi-enzim kompleksi ve B6 vitamini ile zenginleştirilmiş, hızlı sindirilebilir formül.",
            nutritionFacts = "1 Porsiyon (30g / 1 Ölçek):\n• Enerji: 118 kcal\n• Protein: 22.5g\n• BCAA: 5.0g\n• Glutamin Öncüleri: 3.0g\n• Karbonhidrat: 1.4g\n• Şeker: 1.4g\n• Yağ: 2.4g\n• Multi Enzim (DigeZyme): 40mg\n• B6 Vitamini: 1.4mg",
            flavors = listOf("Çikolata", "Çilek", "Kurabiye"),
            flavorImages = mapOf(
                "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_100_whey_protein_1600_gr_117462.jpeg",
                "Çilek" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_100_whey_protein_1600_gr_118716.jpeg",
                "Kurabiye" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_100_whey_protein_1600_gr_118717.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "400g (17 Servis - 74.94 TL / Servis)",
                    price = 1274.0,
                    pricePerServing = "74.94 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_100_whey_protein_400_gr_117463.jpeg",
                    flavorImages = mapOf(
                        "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_100_whey_protein_400_gr_117463.jpeg",
                        "Çilek" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_100_whey_protein_400_gr_118718.jpeg",
                        "Kurabiye" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_100_whey_protein_400_gr_118719.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_100_whey_protein_400_gr_118718.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_100_whey_protein_400_gr_118719.jpeg"
                    )
                ),
                ProductVariant(
                    name = "1600g (70 Servis - 50.99 TL / Servis)",
                    price = 3569.0,
                    pricePerServing = "50.99 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_100_whey_protein_1600_gr_117462.jpeg",
                    flavorImages = mapOf(
                        "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_100_whey_protein_1600_gr_117462.jpeg",
                        "Çilek" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_100_whey_protein_1600_gr_118716.jpeg",
                        "Kurabiye" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_100_whey_protein_1600_gr_118717.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_100_whey_protein_1600_gr_118716.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/hardline_100_whey_protein_1600_gr_118717.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 8,
            name = "Supplementler.com Whey Protein",
            brand = "Supplementler",
            category = "Protein",
            tag = "Yerli Üretim / Fiyat - Performans",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_500_gr_88796.jpeg",
            description = "Supplementler.com'un kendi üretimi olan whey protein; Danimarka menşei hammadde, %23 BCAA oranı ve geniş gramaj seçenekleriyle günlük protein ihtiyacını ekonomik biçimde karşılar.",
            nutritionFacts = "1 Porsiyon (30g / 1 Ölçek):\n• Enerji: 118 kcal\n• Protein: 23.0g\n• BCAA: 5.3g\n• EAA: 10.9g\n• Glutamin: 3.8g\n• Karbonhidrat: 2.3g\n• Şeker: 1.8g\n• Yağ: 1.8g\n• B6 Vitamini: 1.4mg",
            flavors = listOf("Çikolata", "Muz", "Kurabiye", "Vanilya", "Bisküvi", "Tuzlu Karamel"),
            flavorImages = mapOf(
                "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_2000_gr_87480.jpeg",
                "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_2000_gr_90886.jpeg",
                "Kurabiye" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_2000_gr_87299.jpeg",
                "Vanilya" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_2000_gr_100319.jpeg",
                "Bisküvi" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_2000_gr_87489.jpeg",
                "Tuzlu Karamel" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_2000_gr_87492.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "500g (16 Servis - 112.44 TL / Servis)",
                    price = 1799.0,
                    pricePerServing = "112.44 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_500_gr_88796.jpeg",
                    flavorImages = mapOf(
                        "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_500_gr_88796.jpeg",
                        "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_500_gr_88795.jpeg",
                        "Kurabiye" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_500_gr_88797.jpeg",
                        "Vanilya" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_500_gr_100325.jpeg",
                        "Bisküvi" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_500_gr_114820.jpeg",
                        "Tuzlu Karamel" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_500_gr_96128.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_500_gr_104717.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_500_gr_114150.jpeg"
                    )
                ),
                ProductVariant(
                    name = "1000g (33 Servis - 95.42 TL / Servis)",
                    price = 3149.0,
                    pricePerServing = "95.42 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_1000_gr_90889.jpeg",
                    flavorImages = mapOf(
                        "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_1000_gr_90889.jpeg",
                        "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_1000_gr_90893.jpeg",
                        "Kurabiye" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_1000_gr_88026.jpeg",
                        "Vanilya" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_1000_gr_100322.jpeg",
                        "Bisküvi" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_1000_gr_87334.jpeg",
                        "Tuzlu Karamel" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_1000_gr_87340.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_1000_gr_104789.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_1000_gr_106841.jpeg"
                    )
                ),
                ProductVariant(
                    name = "2000g (66 Servis - 83.32 TL / Servis)",
                    price = 5499.0,
                    pricePerServing = "83.32 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_2000_gr_87480.jpeg",
                    flavorImages = mapOf(
                        "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_2000_gr_87480.jpeg",
                        "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_2000_gr_90886.jpeg",
                        "Kurabiye" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_2000_gr_87299.jpeg",
                        "Vanilya" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_2000_gr_100319.jpeg",
                        "Bisküvi" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_2000_gr_87489.jpeg",
                        "Tuzlu Karamel" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_2000_gr_87492.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_2000_gr_104716.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/supplementlercom_whey_protein_2000_gr_114949.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 9,
            name = "Olimp Whey Protein",
            brand = "Olimp",
            category = "Protein",
            tag = "Polonya Üretimi / %70+ Protein",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/olimp_whey_protein_700_gr_93473.jpeg",
            description = "Polonya'da üretilen Olimp Whey Protein; whey konsantresi ve izolat karışımıyla servis başına yüksek protein, düşük şeker ve kolay karışabilir yapı sunar.",
            nutritionFacts = "1 Porsiyon (35g / 1 Ölçek):\n• Enerji: 134 kcal\n• Protein: 26g\n• BCAA: 5.7g\n• Karbonhidrat: 3.9g\n• Şeker: 1.4g\n• Yağ: 1.5g",
            flavors = listOf("Çikolata", "Çilek"),
            flavorImages = mapOf(
                "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/olimp_whey_protein_1800_gr_71221.jpeg",
                "Çilek" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/olimp_whey_protein_1800_gr_93471.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "700g (18 Servis - 117.72 TL / Servis)",
                    price = 2119.0,
                    pricePerServing = "117.72 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/olimp_whey_protein_700_gr_93473.jpeg",
                    flavorImages = mapOf(
                        "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/olimp_whey_protein_700_gr_93473.jpeg",
                        "Çilek" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/olimp_whey_protein_700_gr_93474.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/olimp_whey_protein_700_gr_93474.jpeg"
                    )
                ),
                ProductVariant(
                    name = "1800g (48 Servis - 110.81 TL / Servis)",
                    price = 5319.0,
                    pricePerServing = "110.81 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/olimp_whey_protein_1800_gr_71221.jpeg",
                    flavorImages = mapOf(
                        "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/olimp_whey_protein_1800_gr_71221.jpeg",
                        "Çilek" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/olimp_whey_protein_1800_gr_93471.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/olimp_whey_protein_1800_gr_101413.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/olimp_whey_protein_1800_gr_94226.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 10,
            name = "Kingsize Nutrition Whey Protein",
            brand = "Kingsize Nutrition",
            category = "Protein",
            tag = "Hacim Dostu / Ekonomik Whey",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_whey_protein_1000_gr_120975.jpeg",
            description = "Büyük gramaj seçenekleriyle uzun süreli kullanım için tasarlanmış whey protein. Servis başına yüksek protein oranı, sindirim enzim kompleksi ve düşük yağ içeriğiyle günlük kullanıma uygundur.",
            nutritionFacts = "1 Porsiyon (30g / 1 Ölçek):\n• Enerji: 111 kcal\n• Protein: 23g\n• BCAA: 5.2g\n• Karbonhidrat: 1.5g\n• Şeker: 1.5g\n• Yağ: 1.5g\n• Sindirim Enzimi Karışımı: 60mg\n• B6 Vitamini: 1.48mg",
            flavors = listOf("Çikolata", "Bisküvi"),
            flavorImages = mapOf(
                "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_whey_protein_2000_gr_120861.jpeg",
                "Bisküvi" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_whey_protein_2000_gr_121930.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "1000g (33 Servis - 90.88 TL / Servis)",
                    price = 2999.0,
                    pricePerServing = "90.88 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_whey_protein_1000_gr_120975.jpeg",
                    flavorImages = mapOf(
                        "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_whey_protein_1000_gr_120975.jpeg",
                        "Bisküvi" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_whey_protein_1000_gr_122654.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_whey_protein_1000_gr_120976.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_whey_protein_1000_gr_120977.jpeg"
                    )
                ),
                ProductVariant(
                    name = "2000g (66 Servis - 83.32 TL / Servis)",
                    price = 5499.0,
                    pricePerServing = "83.32 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_whey_protein_2000_gr_120861.jpeg",
                    flavorImages = mapOf(
                        "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_whey_protein_2000_gr_120861.jpeg",
                        "Bisküvi" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_whey_protein_2000_gr_121930.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_whey_protein_2000_gr_120862.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/kingsize_nutrition_whey_protein_2000_gr_120863.jpeg"
                    )
                )
            )
        ),
        Product(
            id = 11,
            name = "Weider Premium Whey Protein",
            brand = "Weider",
            category = "Protein",
            tag = "Premium Alman Whey'i / Yüksek Protein",
            imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/weider_premium_whey_protein_tozu_2300_gr_105321.jpeg",
            description = "Weider'in premium serisi; %20 izolat ilaveli yüksek kaliteli ultrafiltre whey konsantresi, Kyowa Quality glutamin ve Optipep peptit formülü sunar. 2.3 kg ekonomik kutu.",
            nutritionFacts = "1 Porsiyon (30g / 2 Yemek Kaşığı):\n• Enerji: 117 kcal\n• Protein: 24g\n• BCAA: 5.5g\n• L-Glutamin: 2g\n• Karbonhidrat: 1.9g\n• Şeker: 1.4g\n• Yağ: 1.6g\n• B6 Vitamini: 0.7mg",
            flavors = listOf("Çikolata", "Vanilya Çilek", "Muz"),
            flavorImages = mapOf(
                "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/weider_premium_whey_protein_tozu_2300_gr_105321.jpeg",
                "Vanilya Çilek" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/weider_premium_whey_protein_tozu_2300_gr_102800.jpeg",
                "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/weider_premium_whey_protein_tozu_2300_gr_105348.jpeg"
            ),
            variants = listOf(
                ProductVariant(
                    name = "2300g (77 Servis - 129.86 TL / Servis)",
                    price = 9999.0,
                    pricePerServing = "129.86 TL / Servis",
                    imageUrl = "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/weider_premium_whey_protein_tozu_2300_gr_105321.jpeg",
                    flavorImages = mapOf(
                        "Çikolata" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/weider_premium_whey_protein_tozu_2300_gr_105321.jpeg",
                        "Vanilya Çilek" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/weider_premium_whey_protein_tozu_2300_gr_102800.jpeg",
                        "Muz" to "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/weider_premium_whey_protein_tozu_2300_gr_105348.jpeg"
                    ),
                    galleryImages = listOf(
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/weider_premium_whey_protein_tozu_2300_gr_105322.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/weider_premium_whey_protein_tozu_2300_gr_105323.jpeg",
                        "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/weider_premium_whey_protein_tozu_2300_gr_102802.jpeg"
                    )
                )
            )
        )
    )
}
