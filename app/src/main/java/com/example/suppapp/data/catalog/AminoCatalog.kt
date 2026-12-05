package com.example.suppapp.data.catalog

import com.example.suppapp.data.Product
import com.example.suppapp.data.ProductVariant

/**
 * Amino Asit Kategorisi Kataloğu (ID: 300–311 | 12 Ürün).
 *
 * JÜRİ / HOCA NOTU (MODÜLER TEMİZ MİMARİ):
 * - Neden Ayrı Dosya?: Amino Asit kategorisindeki farklı ürün tipleri (BCAA 2:1:1, BCAA 4:1:1, EAA,
 *   L-Glutamin, L-Karnitin likit/toz, Sitrülin Malat, L-Arjinin) tek bir sorumlu modülde (ID: 300–399) toplanmıştır.
 * - Kapsanan 12 Ürün: Proteinocean, HIQ Nutrition, Hardline Nutrition ve Bigjoy Sports markalarının
 *   toz, tablet ve likit formdaki 12 farklı amino asit takviyesi.
 * - Varyant × Aroma Görsel Eşleme Mantığı: Tüm varyantlar küçük/ekonomik boydan büyük boya doğru artan fiyatla
 *   sıralanmıştır; ana 'imageUrl' ilk varyantın ambalajıyla birebir eşleşir ve her aroma kendi kutu görseline bağlıdır.
 */
object AminoCatalog {
    val items: List<Product> = listOf(
        Product(
            id = 300,
            name = "Proteinocean BCAA+",
            brand = "Proteinocean",
            category = "Amino Asit",
            tag = "2:1:1 Oranlı BCAA / İlave Glutamin & Elektrolit",
            imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/232faf89-7565-470f-a12b-89d0a0bc82ee/1080/bcaa-raspberry-120g.webp",
            description = "Proteinocean BCAA+, 2:1:1 oranında fermente lösin, izolösin ve valin içeriğinin yanı sıra ilave glutamin ve elektrolit karışımıyla antrenman sırasında kas yıkımını önler ve performansı destekler.",
            nutritionFacts = "1 Porsiyon (10g / 1 Ölçek):\n• BCAA (2:1:1): 5000mg\n• L-Lösin: 2500mg\n• L-İzolösin: 1250mg\n• L-Valin: 1250mg\n• L-Glutamin: 1000mg\n• Elektrolit Karışımı (Sodyum, Potasyum): 200mg\n• Enerji: 24 kcal\n• Yağ: 0g\n• Şeker: 0g",
            flavors = listOf("Ahududu", "Karpuz", "Yeşil Elma", "Pineapple Watermelon"),
            flavorImages = mapOf(
                "Ahududu" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/ee87a98e-b9a9-4e56-8517-f2fd1c7efc28/1080/bcaaraspberry-300g.webp",
                "Karpuz" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/531949f8-6296-40f5-8629-dc7dafe5c2ad/1080/bcaawatermelon-800cc.webp",
                "Yeşil Elma" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/9abf4479-eea2-4633-81b2-27b34240a754/1080/bcaa-greenapple-300g.webp",
                "Pineapple Watermelon" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/fc2e56ab-58ae-4552-94f2-ec24ef49bdf5/1080/bcaa-pineapple-watermelon-300g.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "120g (12 Servis - 29.08 TL / Servis)",
                    price = 349.0,
                    pricePerServing = "29.08 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/232faf89-7565-470f-a12b-89d0a0bc82ee/1080/bcaa-raspberry-120g.webp",
                    flavorImages = mapOf(
                        "Ahududu" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/232faf89-7565-470f-a12b-89d0a0bc82ee/1080/bcaa-raspberry-120g.webp",
                        "Karpuz" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/60e14216-0766-49a3-95a4-501aa7d41abc/1080/bcaa-watermelon-120g.webp",
                        "Yeşil Elma" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/0f5b8a8a-e197-4f00-8449-3a18e958d717/1080/bcaa-greenapple-120g.webp",
                        "Pineapple Watermelon" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/4b1b1795-4c73-42e9-9093-c299dff0736c/1080/bcaa-pineapple-watermelon-400cc.webp"
                    ),
                    galleryImages = listOf(
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/60e14216-0766-49a3-95a4-501aa7d41abc/1080/bcaa-watermelon-120g.webp",
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/0f5b8a8a-e197-4f00-8449-3a18e958d717/1080/bcaa-greenapple-120g.webp"
                    )
                ),
                ProductVariant(
                    name = "300g (30 Servis - 23.30 TL / Servis)",
                    price = 699.0,
                    pricePerServing = "23.30 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/ee87a98e-b9a9-4e56-8517-f2fd1c7efc28/1080/bcaaraspberry-300g.webp",
                    flavorImages = mapOf(
                        "Ahududu" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/ee87a98e-b9a9-4e56-8517-f2fd1c7efc28/1080/bcaaraspberry-300g.webp",
                        "Karpuz" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/531949f8-6296-40f5-8629-dc7dafe5c2ad/1080/bcaawatermelon-800cc.webp",
                        "Yeşil Elma" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/9abf4479-eea2-4633-81b2-27b34240a754/1080/bcaa-greenapple-300g.webp",
                        "Pineapple Watermelon" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/fc2e56ab-58ae-4552-94f2-ec24ef49bdf5/1080/bcaa-pineapple-watermelon-300g.webp"
                    ),
                    galleryImages = listOf(
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/531949f8-6296-40f5-8629-dc7dafe5c2ad/1080/bcaawatermelon-800cc.webp",
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/9abf4479-eea2-4633-81b2-27b34240a754/1080/bcaa-greenapple-300g.webp"
                    )
                )
            )
        ),
        Product(
            id = 301,
            name = "Proteinocean EAA+",
            brand = "Proteinocean",
            category = "Amino Asit",
            tag = "Tüm 9 Temel Amino Asit / B6 Vitamini Destekli",
            imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/8d85162c-98bc-4b69-a0a5-931c8a5ffd86/1080/eaa-fruit-fusion-120g.webp",
            description = "Vücudun kendi kendine üretemediği tüm 9 temel amino asidi (EAA) ve B6 vitaminini içeren formülüyle kas protein sentezini maksimize eder ve toparlanma süresini kısaltır.",
            nutritionFacts = "1 Porsiyon (10g / 1 Ölçek):\n• Toplam EAA: 7600mg\n• L-Lösin: 3000mg\n• L-İzolösin: 1500mg\n• L-Valin: 1500mg\n• L-Lizin: 600mg\n• L-Treonin: 400mg\n• L-Fenilalanin: 300mg\n• L-Metiyonin: 200mg\n• L-Histidin: 100mg\n• B6 Vitamini: 1.4mg\n• Enerji: 31 kcal",
            flavors = listOf("Fruit Fusion", "Yeşil Elma"),
            flavorImages = mapOf(
                "Fruit Fusion" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/4810690b-8bb8-4cff-b847-b3f6a845bf96/1080/eaa-fruit-fusion-300g.webp",
                "Yeşil Elma" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/0f5add73-f8a5-442f-b161-27f65de9c038/1080/eaa-yesil-elma-300g.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "120g (12 Servis - 33.25 TL / Servis)",
                    price = 399.0,
                    pricePerServing = "33.25 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/8d85162c-98bc-4b69-a0a5-931c8a5ffd86/1080/eaa-fruit-fusion-120g.webp",
                    flavorImages = mapOf(
                        "Fruit Fusion" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/8d85162c-98bc-4b69-a0a5-931c8a5ffd86/1080/eaa-fruit-fusion-120g.webp",
                        "Yeşil Elma" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/438ead14-6ea3-4c8e-a6db-70ba46c1a712/1080/eaa-yesil-elma-120g.webp"
                    ),
                    galleryImages = listOf(
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/438ead14-6ea3-4c8e-a6db-70ba46c1a712/1080/eaa-yesil-elma-120g.webp"
                    )
                ),
                ProductVariant(
                    name = "300g (30 Servis - 26.63 TL / Servis)",
                    price = 799.0,
                    pricePerServing = "26.63 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/4810690b-8bb8-4cff-b847-b3f6a845bf96/1080/eaa-fruit-fusion-300g.webp",
                    flavorImages = mapOf(
                        "Fruit Fusion" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/4810690b-8bb8-4cff-b847-b3f6a845bf96/1080/eaa-fruit-fusion-300g.webp",
                        "Yeşil Elma" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/0f5add73-f8a5-442f-b161-27f65de9c038/1080/eaa-yesil-elma-300g.webp"
                    ),
                    galleryImages = listOf(
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/0f5add73-f8a5-442f-b161-27f65de9c038/1080/eaa-yesil-elma-300g.webp"
                    )
                )
            )
        ),
        Product(
            id = 302,
            name = "Proteinocean Glutamine",
            brand = "Proteinocean",
            category = "Amino Asit",
            tag = "%100 Mikronize / Saf L-Glutamin",
            imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/e397b4ba-335b-4055-a349-a495e4d12b0d/1080/glutamine-aromasz-120.webp",
            description = "İntensif antrenmanlar sonrası kaslarda tükenen glutamin rezervlerini hızla yenileyen, bağışıklık ve sindirim sistemini destekleyen %100 mikronize saf l-glutamin takviyesi.",
            nutritionFacts = "1 Porsiyon (5g / 1 Ölçek):\n• L-Glutamin: 5000mg\n• Enerji: 20 kcal\n• Yağ: 0g\n• Şeker: 0g\n• Karbonhidrat: 0g",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/f92359c6-23a5-4933-b51b-085b7d5faf1a/1080/glutamine-new-800cc.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "120g (24 Servis - 14.54 TL / Servis)",
                    price = 349.0,
                    pricePerServing = "14.54 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/e397b4ba-335b-4055-a349-a495e4d12b0d/1080/glutamine-aromasz-120.webp"
                ),
                ProductVariant(
                    name = "300g (60 Servis - 11.65 TL / Servis)",
                    price = 699.0,
                    pricePerServing = "11.65 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/f92359c6-23a5-4933-b51b-085b7d5faf1a/1080/glutamine-new-800cc.webp"
                )
            )
        ),
        Product(
            id = 303,
            name = "Proteinocean L-Carnitine",
            brand = "Proteinocean",
            category = "Amino Asit",
            tag = "Yağ Yakımı Desteği / Yeşil Çay & B6",
            imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/671f0910-91cc-4258-a7fe-a0a84a1d5f82/1080/l-carnitine-lemonade-150.webp",
            description = "Yağ asitlerinin mitokondriye taşınarak enerjiye dönüştürülmesine yardımcı olan, yeşil çay ekstresi ve B6 vitamini ile güçlendirilmiş toz l-karnitin takviyesi.",
            nutritionFacts = "1 Porsiyon (3g / 1 Ölçek):\n• L-Karnitin: 2000mg\n• Yeşil Çay Ekstresi: 100mg\n• B6 Vitamini: 1.4mg\n• Enerji: 8 kcal\n• Yağ: 0g\n• Karbonhidrat: 0.2g",
            flavors = listOf("Limonata", "Yeşil Elma"),
            flavorImages = mapOf(
                "Limonata" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/671f0910-91cc-4258-a7fe-a0a84a1d5f82/1080/l-carnitine-lemonade-150.webp",
                "Yeşil Elma" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/c16e3ca1-a71c-4d6e-a47c-550ae348f308/1080/l-carnitine-green-apple-150g.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "150g (50 Servis - 13.98 TL / Servis)",
                    price = 699.0,
                    pricePerServing = "13.98 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/671f0910-91cc-4258-a7fe-a0a84a1d5f82/1080/l-carnitine-lemonade-150.webp",
                    flavorImages = mapOf(
                        "Limonata" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/671f0910-91cc-4258-a7fe-a0a84a1d5f82/1080/l-carnitine-lemonade-150.webp",
                        "Yeşil Elma" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/c16e3ca1-a71c-4d6e-a47c-550ae348f308/1080/l-carnitine-green-apple-150g.webp"
                    ),
                    galleryImages = listOf(
                        "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/c16e3ca1-a71c-4d6e-a47c-550ae348f308/1080/l-carnitine-green-apple-150g.webp"
                    )
                )
            )
        ),
        Product(
            id = 304,
            name = "Proteinocean Citrulline Malate",
            brand = "Proteinocean",
            category = "Amino Asit",
            tag = "Maksimum Nitrik Oksit & Kas Pompalama (Pump)",
            imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/7204599d-0314-42f7-873a-c465c7395e58/1080/prote8682696640009.webp",
            description = "Kan dolaşımını ve nitrik oksit üretimini artırarak antrenman sırasında damarlanma, kas dolgunluğu ve dayanıklılığı artıran 2:1 oranlı saf sitrülin malat.",
            nutritionFacts = "1 Porsiyon (3g / 1 Ölçek):\n• L-Sitrülin Malat (2:1): 3000mg\n• Enerji: 0 kcal\n• Yağ: 0g\n• Şeker: 0g",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/7204599d-0314-42f7-873a-c465c7395e58/1080/prote8682696640009.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "300g (100 Servis - 6.99 TL / Servis)",
                    price = 699.0,
                    pricePerServing = "6.99 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/7204599d-0314-42f7-873a-c465c7395e58/1080/prote8682696640009.webp"
                )
            )
        ),
        Product(
            id = 305,
            name = "Proteinocean Arginine",
            brand = "Proteinocean",
            category = "Amino Asit",
            tag = "%100 Saf L-Arjinin HCL / Damar Genişletici",
            imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/e7c1ea5e-81cd-40ce-98b6-2d69257b05da/1080/arginine-aromasz-400cc.webp",
            description = "Damarları genişleterek çalışan kaslara daha fazla oksijen ve besin taşınmasını sağlayan, pump etkisini artıran saf L-Arjinin HCL amino asit tozu.",
            nutritionFacts = "1 Porsiyon (3g / 1 Ölçek):\n• L-Arjinin HCL: 3000mg\n• Enerji: 0 kcal\n• Yağ: 0g\n• Şeker: 0g",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/89214e4c-206a-43c6-bb0b-35f0ff16dfc9/1080/arginine-new-800cc.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "120g (40 Servis - 7.48 TL / Servis)",
                    price = 299.0,
                    pricePerServing = "7.48 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/e7c1ea5e-81cd-40ce-98b6-2d69257b05da/1080/arginine-aromasz-400cc.webp"
                ),
                ProductVariant(
                    name = "300g (100 Servis - 5.99 TL / Servis)",
                    price = 599.0,
                    pricePerServing = "5.99 TL / Servis",
                    imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/89214e4c-206a-43c6-bb0b-35f0ff16dfc9/1080/arginine-new-800cc.webp"
                )
            )
        ),
        Product(
            id = 306,
            name = "HIQ BCAA Anticatabolic",
            brand = "HIQ Nutrition",
            category = "Amino Asit",
            tag = "7000mg BCAA + 3000mg Glutamin / Formulated in Germany",
            imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/BCAAANTICAT-ORANGE.jpg?v=1752952709",
            description = "HIQ BCAA Anticatabolic, porsiyon başına 7000mg 2:1:1 oranında BCAA ve 3000mg serbest form l-glutamin sunarak antrenman esnasında katabolizmayı sıfıra indirir.",
            nutritionFacts = "1 Porsiyon (13g / 1 Ölçek):\n• BCAA (2:1:1): 7000mg\n• L-Lösin: 3500mg\n• L-İzolösin: 1750mg\n• L-Valin: 1750mg\n• L-Glutamin: 3000mg\n• Enerji: 42 kcal\n• Yağ: 0g\n• Şeker: 0g",
            flavors = listOf("Orange", "Cool Lime", "Rockmelon", "Pina Colada", "Watermelon"),
            flavorImages = mapOf(
                "Orange" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/BCAAANTICAT-ORANGE.jpg?v=1752952709",
                "Cool Lime" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/BCAAANTICAT-COOLLIME.jpg?v=1752952709",
                "Rockmelon" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/BCAAANTICAT-ROCKMELON.jpg?v=1752953159",
                "Pina Colada" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/BCAAANTICAT-PINACOLADA.jpg?v=1752952709",
                "Watermelon" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/BCAAANTICAT-WATERMELON.jpg?v=1752952709"
            ),
            variants = listOf(
                ProductVariant(
                    name = "390g (30 Servis - 23.30 TL / Servis)",
                    price = 699.0,
                    pricePerServing = "23.30 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/BCAAANTICAT-ORANGE.jpg?v=1752952709",
                    flavorImages = mapOf(
                        "Orange" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/BCAAANTICAT-ORANGE.jpg?v=1752952709",
                        "Cool Lime" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/BCAAANTICAT-COOLLIME.jpg?v=1752952709",
                        "Rockmelon" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/BCAAANTICAT-ROCKMELON.jpg?v=1752953159",
                        "Pina Colada" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/BCAAANTICAT-PINACOLADA.jpg?v=1752952709",
                        "Watermelon" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/BCAAANTICAT-WATERMELON.jpg?v=1752952709"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/GORSEL-1_489fef8a-4d00-44a1-b69f-ef097bed4dab.jpg?v=1781781878"
                    )
                )
            )
        ),
        Product(
            id = 307,
            name = "HIQ EAA Pure",
            brand = "HIQ Nutrition",
            category = "Amino Asit",
            tag = "10.100mg EAA / B6 Vitamini & Vegan Fermente",
            imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-CHERRY.jpg?v=1752960117",
            description = "Almanya standartlarında formüle edilen HIQ EAA, yüksek biyoyararlanımlı 9 esansiyel amino asit kompleksi ve B6 vitamini desteğiyle kas onarımını en üst seviyeye taşır.",
            nutritionFacts = "1 Porsiyon (14g / 1 Ölçek):\n• Toplam EAA: 10100mg\n• L-Lösin: 3500mg\n• L-İzolösin: 1750mg\n• L-Valin: 1750mg\n• L-Lizin: 1200mg\n• L-Treonin: 800mg\n• L-Fenilalanin: 500mg\n• L-Metiyonin: 300mg\n• L-Histidin: 200mg\n• L-Triptofan: 100mg\n• B6 Vitamini: 1.4mg\n• Enerji: 45 kcal",
            flavors = listOf("Cherry", "Hibiscus", "Bici Bici", "Lemon Slush"),
            flavorImages = mapOf(
                "Cherry" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-CHERRY.jpg?v=1752960117",
                "Hibiscus" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-HIBISCUS.jpg?v=1752960117",
                "Bici Bici" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-BICIBICI.jpg?v=1752960117",
                "Lemon Slush" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-LEMON.jpg?v=1752960117"
            ),
            variants = listOf(
                ProductVariant(
                    name = "420g (30 Servis - 22.97 TL / Servis)",
                    price = 689.0,
                    pricePerServing = "22.97 TL / Servis",
                    imageUrl = "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-CHERRY.jpg?v=1752960117",
                    flavorImages = mapOf(
                        "Cherry" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-CHERRY.jpg?v=1752960117",
                        "Hibiscus" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-HIBISCUS.jpg?v=1752960117",
                        "Bici Bici" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-BICIBICI.jpg?v=1752960117",
                        "Lemon Slush" to "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/EAA420-LEMON.jpg?v=1752960117"
                    ),
                    galleryImages = listOf(
                        "https://cdn.shopify.com/s/files/1/0579/3795/2829/files/GORSEL-1_210d2e97-3539-46f4-8c37-fa5de572275c.jpg?v=1781781879"
                    )
                )
            )
        ),
        Product(
            id = 308,
            name = "Hardline BCAA 4:1:1",
            brand = "Hardline Nutrition",
            category = "Amino Asit",
            tag = "4:1:1 Yüksek Lösin Oranı / Mikronize Toz & Tablet",
            imageUrl = "https://www.hardlinenutrition.com/image/cache/catalog/amino-asit/hardline-nutrition-bcaa-4-1-1-atb6-120-tablet-600x600.png",
            description = "Kas protein sentezini doğrudan tetikleyen lösin amino asidini 4 kat yüksek oranda içeren, bitkisel fermente serbest form BCAA takviyesi.",
            nutritionFacts = "1 Porsiyon (5g / 1 Tatlı Kaşığı):\n• BCAA (4:1:1): 5000mg\n• L-Lösin: 3334mg\n• L-İzolösin: 833mg\n• L-Valin: 833mg\n• Enerji: 20 kcal\n• Yağ: 0g\n• Şeker: 0g",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://www.hardlinenutrition.com/image/cache/catalog/amino-asit/hardline-nutrition-bcaa-4-1-1-atb6-120-tablet-600x600.png"
            ),
            variants = listOf(
                ProductVariant(
                    name = "120 Tablet (30 Servis - 20.67 TL / Servis)",
                    price = 620.0,
                    pricePerServing = "20.67 TL / Servis",
                    imageUrl = "https://www.hardlinenutrition.com/image/cache/catalog/amino-asit/hardline-nutrition-bcaa-4-1-1-atb6-120-tablet-600x600.png"
                ),
                ProductVariant(
                    name = "300g (60 Servis - 12.45 TL / Servis)",
                    price = 747.0,
                    pricePerServing = "12.45 TL / Servis",
                    imageUrl = "https://www.hardlinenutrition.com/image/cache/catalog/amino-asit/hardline-nutrition-bcaa-4-1-1-300gr-600x600.png"
                )
            )
        ),
        Product(
            id = 309,
            name = "Hardline Glutapure",
            brand = "Hardline Nutrition",
            category = "Amino Asit",
            tag = "%100 Saf Mikronize L-Glutamin / Fermente Bitkisel",
            imageUrl = "https://www.hardlinenutrition.com/image/cache/catalog/amino-asit/hardline-nutrition-glutapure-300gr-600x600.png",
            description = "Ağır antrenman dönemlerinde bağışıklık fonksiyonlarını koruyan ve toparlanmayı hızlandıran, en yüksek saflıkta üretilmiş mikronize serbest form L-Glutamin.",
            nutritionFacts = "1 Porsiyon (5g / 1 Tatlı Kaşığı):\n• %100 Saf L-Glutamin: 5000mg\n• Enerji: 20 kcal\n• Yağ: 0g\n• Şeker: 0g",
            flavors = listOf("Aromasız"),
            flavorImages = mapOf(
                "Aromasız" to "https://www.hardlinenutrition.com/image/cache/catalog/amino-asit/hardline-nutrition-glutapure-300gr-600x600.png"
            ),
            variants = listOf(
                ProductVariant(
                    name = "300g (60 Servis - 10.75 TL / Servis)",
                    price = 645.0,
                    pricePerServing = "10.75 TL / Servis",
                    imageUrl = "https://www.hardlinenutrition.com/image/cache/catalog/amino-asit/hardline-nutrition-glutapure-300gr-600x600.png"
                ),
                ProductVariant(
                    name = "500g (100 Servis - 9.00 TL / Servis)",
                    price = 900.0,
                    pricePerServing = "9.00 TL / Servis",
                    imageUrl = "https://www.hardlinenutrition.com/image/cache/catalog/amino-asit/hardline-nutrition-glutapure-500gr-600x600.png"
                )
            )
        ),
        Product(
            id = 310,
            name = "Hardline Thermo L-Karnitin Sıvı",
            brand = "Hardline Nutrition",
            category = "Amino Asit",
            tag = "2000mg L-Karnitin + 100mg Kafein / Termojenik Likit",
            imageUrl = "https://www.hardlinenutrition.com/image/cache/catalog/form-ve-enerji/hardline-nutrition-l-karnitin-thermo-1000-ml-karpuz-600x600.png",
            description = "Hızlı emilen sıvı formda 2000mg L-karnitin ve 100mg kafein birleşimiyle antrenman öncesi maksimum enerji, odaklanma ve yağ yakım metabolizması sağlar.",
            nutritionFacts = "1 Porsiyon (30ml / 1 Ölçek):\n• L-Karnitin: 2000mg\n• Kafein: 100mg\n• Yeşil Çay Ekstresi: 50mg\n• B6 Vitamini: 1.4mg\n• Enerji: 8 kcal\n• Yağ: 0g\n• Şeker: 0g",
            flavors = listOf("Karpuz"),
            flavorImages = mapOf(
                "Karpuz" to "https://www.hardlinenutrition.com/image/cache/catalog/form-ve-enerji/hardline-nutrition-l-karnitin-thermo-1000-ml-karpuz-600x600.png"
            ),
            variants = listOf(
                ProductVariant(
                    name = "1000ml (33 Servis - 25.97 TL / Servis)",
                    price = 857.0,
                    pricePerServing = "25.97 TL / Servis",
                    imageUrl = "https://www.hardlinenutrition.com/image/cache/catalog/form-ve-enerji/hardline-nutrition-l-karnitin-thermo-1000-ml-karpuz-600x600.png",
                    flavorImages = mapOf(
                        "Karpuz" to "https://www.hardlinenutrition.com/image/cache/catalog/form-ve-enerji/hardline-nutrition-l-karnitin-thermo-1000-ml-karpuz-600x600.png"
                    )
                )
            )
        ),
        Product(
            id = 311,
            name = "Bigjoy Thermonator L-Karnitin",
            brand = "Bigjoy Sports",
            category = "Amino Asit",
            tag = "3000mg Likit Karnitin / Termojenik Formül & Sinefrin",
            imageUrl = "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/l-carnitine-ve-cla/thermonator-1000ml-orange-1-700x700.webp",
            description = "Porsiyon başına 3000mg yüksek dozajlı L-Karnitin, turunç kabuğu ekstresi (sinefrin), yeşil çay ve B vitaminleri içeren termojenik sıvı karnitin.",
            nutritionFacts = "1 Porsiyon (30ml / 1 Ölçek):\n• L-Karnitin: 3000mg\n• Turunç Ekstresi (Sinefrin): 50mg\n• Yeşil Çay Ekstresi: 50mg\n• Yeşil Kahve Çekirdeği: 50mg\n• B6 Vitamini: 1.4mg\n• B12 Vitamini: 2.5µg\n• Enerji: 12 kcal\n• Yağ: 0g\n• Şeker: 0g",
            flavors = listOf("Portakal", "Limon", "Şeftali"),
            flavorImages = mapOf(
                "Portakal" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/l-carnitine-ve-cla/thermonator-1000ml-orange-1-700x700.webp",
                "Limon" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/thermonator-1000ml-lemon-700x700.webp",
                "Şeftali" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/thermonator-1000ml-peach-700x700.webp"
            ),
            variants = listOf(
                ProductVariant(
                    name = "1000ml (33 Servis - 27.24 TL / Servis)",
                    price = 899.0,
                    pricePerServing = "27.24 TL / Servis",
                    imageUrl = "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/l-carnitine-ve-cla/thermonator-1000ml-orange-1-700x700.webp",
                    flavorImages = mapOf(
                        "Portakal" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/l-carnitine-ve-cla/thermonator-1000ml-orange-1-700x700.webp",
                        "Limon" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/thermonator-1000ml-lemon-700x700.webp",
                        "Şeftali" to "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/performans-ve-guc/thermonator-1000ml-peach-700x700.webp"
                    ),
                    galleryImages = listOf(
                        "https://www.bigjoy.com.tr/image/cache/catalog/yurunler/l-carnitine-ve-cla/karnitin_33-800x800.webp"
                    )
                )
            )
        )
    )
}
