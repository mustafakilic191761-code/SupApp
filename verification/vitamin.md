# SuppApp Vitamin Katalog Doğrulama Logu (Wave 4)

- **Dosya:** `app/src/main/java/com/example/suppapp/data/catalog/VitaminCatalog.kt`
- **Kategori:** `"Vitamin"`
- **ID Aralığı:** 400 – 411 (Toplam 12 Ürün)
- **Doğrulama Aracı:** `scripts/verify_images.ps1 -File VitaminCatalog.kt`
- **Doğrulama Sonucu:** 0 Hata, 0 Uyarı (Tüm 28 URL HTTP 200, ≥ 600px, 0 Tekrar)
- **Derleme:** `.\gradlew.bat :app:compileDebugKotlin` -> BUILD SUCCESSFUL

---

## 1. Görsel ve Varyant Doğrulama Tablosu

| ID | Ürün Adı | Boyut / Varyant | Aroma | URL | HTTP | Boyut (Byte) | Çözünürlük | Görsel Kontrol & Ambalajda Okunan Bilgi |
|---|---|---|---|---|---|---|---|---|
| 400 | HIQ Multi-Vitamin Complex | 30 Kapsül (30 Servis - 11.97 TL / Servis) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN30.png?v=1772021846` | 200 | 499,776 | 2000x2000 | ✅ "HIQ MULTI-VITAMIN COMPLEX A, C, D, E, K + B COMPLEX 30 SERVINGS 30 CAPS" |
| 400 | HIQ Multi-Vitamin Complex | 30 Kapsül (Galeri) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN-30_jpg.jpg?v=1772021858` | 200 | 140,248 | 2000x2000 | ✅ 30 Kapsüllük ambalaj yanında dökülen sarı vitamin kapsülleri stüdyo çekimi |
| 400 | HIQ Multi-Vitamin Complex | 60 Kapsül (60 Servis - 10.98 TL / Servis) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN60-min.png?v=1753110406` | 200 | 472,293 | 2000x2000 | ✅ "HIQ MULTI-VITAMIN COMPLEX A, C, D, E, K + B COMPLEX 60 SERVINGS 60 CAPS" |
| 400 | HIQ Multi-Vitamin Complex | 60 Kapsül (Galeri) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MULTIVITAMIN-60.jpg?v=1753110391` | 200 | 131,986 | 2000x2000 | ✅ 60 Kapsüllük ambalaj yanında dökülen sarı vitamin kapsülleri stüdyo çekimi |
| 401 | Ocean Plus 1200 mg Saf Balık Yağı | 50 Softjel (50 Servis - 9.98 TL / Servis) | Aromasız | `https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/ocean_plus_omega_3_1200_mg_50_kapsl_117754.jpeg` | 200 | 194,990 | 800x800 | ✅ "ORZAX Ocean Plus 1200 mg Balık Yağı, 780 mg Toplam Omega 3, Trigliserid Form, 50 Softjel Kapsül" |
| 402 | Hardline ZMA | 180 Kapsül (60 Servis - 9.76 TL / Servis) | Aromasız | `https://www.hardlinenutrition.com/image/cache/catalog/saglikli-yasam/hardline-nutrition-zma-cinko-magnezyum-180-kapsul-600x600.png` | 200 | 188,154 | 600x600 | ✅ "HARDLINE NUTRITION ZMA ZINC, MAGNESIUM CAPSULE 60 SERVINGS 180 CAPSULES" |
| 403 | Bigjoy Magnesium Multiform | 60 Tablet (60 Servis - 7.05 TL / Servis) | Aromasız | `https://www.bigjoy.com.tr/image/cache/catalog/yurunler/vitamin/magnesium-multiform-700x700.webp` | 200 | 46,186 | 700x700 | ✅ "BIGJOY VITAMINS MAGNESIUM MULTIFORM 3 FARKLI FORMDA MAGNEZYUM 60 TABLETS" |
| 404 | HIQ Vitamin C 1000 mg | 30 Tablet (30 Servis - 10.30 TL / Servis) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/VITAMIN-C-30C-VITRIN.png?v=1775561489` | 200 | 459,096 | 2000x2000 | ✅ "HIQ VITAMIN C SUPPORT IMMUNE SYSTEM 30 SERVINGS 30 TABLETS" |
| 404 | HIQ Vitamin C 1000 mg | 30 Tablet (Galeri) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/VITAMINC-C-THUMBNAIL.jpg?v=1775561489` | 200 | 157,614 | 2000x2000 | ✅ 30 Tabletlik ambalaj etrafında dökülen beyaz C vitamini tabletleri stüdyo çekimi |
| 404 | HIQ Vitamin C 1000 mg | 60 Tablet (60 Servis - 7.98 TL / Servis) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/VITAMINC-min.png?v=1753110988` | 200 | 476,732 | 2000x2000 | ✅ "HIQ VITAMIN C SUPPORT IMMUNE SYSTEM 60 SERVINGS 60 TABLETS" |
| 404 | HIQ Vitamin C 1000 mg | 60 Tablet (Galeri) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/VITAMINC.jpg?v=1753110970` | 200 | 141,048 | 2000x2000 | ✅ 60 Tabletlik ambalaj etrafında dökülen beyaz C vitamini tabletleri stüdyo çekimi |
| 405 | HIQ Zinc Bisglycinate 15 mg | 60 Kapsül (60 Servis - 6.82 TL / Servis) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZINC60.png?v=1772022519` | 200 | 481,624 | 2000x2000 | ✅ "HIQ ZINC BISGLYCINATE IMMUNE SUPPORT 60 SERVINGS 60 CAPS" |
| 405 | HIQ Zinc Bisglycinate 15 mg | 60 Kapsül (Galeri) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZINC-60_jpg.jpg?v=1772022536` | 200 | 122,238 | 2000x2000 | ✅ 60 Kapsüllük ambalaj yanında dökülen beyaz çinko kapsülleri stüdyo çekimi |
| 405 | HIQ Zinc Bisglycinate 15 mg | 120 Kapsül (120 Servis - 5.08 TL / Servis) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZINC-min.png?v=1753111143` | 200 | 488,511 | 2000x2000 | ✅ "HIQ ZINC BISGLYCINATE IMMUNE SUPPORT 120 SERVINGS 120 VEGAN CAPS" |
| 405 | HIQ Zinc Bisglycinate 15 mg | 120 Kapsül (Galeri) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZINC.jpg?v=1753111127` | 200 | 113,115 | 2000x2000 | ✅ 120 Kapsüllük ambalaj yanında dökülen beyaz çinko kapsülleri stüdyo çekimi |
| 406 | HIQ Magnesium Bisglycinate 216 mg | 60 Kapsül (30 Servis - 14.63 TL / Servis) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MAGNESIUM60.png?v=1772022758` | 200 | 498,465 | 2000x2000 | ✅ "HIQ MAGNESIUM BISGLYCINATE BONE & MUSCLE HEALTH 30 SERVINGS 60 VEGAN CAPS" |
| 406 | HIQ Magnesium Bisglycinate 216 mg | 60 Kapsül (Galeri) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MAGNESIUM-60_jpg.jpg?v=1772022765` | 200 | 124,710 | 2000x2000 | ✅ 60 Kapsüllük ambalaj yanında dökülen beyaz magnezyum kapsülleri stüdyo çekimi |
| 406 | HIQ Magnesium Bisglycinate 216 mg | 120 Kapsül (60 Servis - 11.48 TL / Servis) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MAGNESIUM-min.png?v=1753106093` | 200 | 492,031 | 2000x2000 | ✅ "HIQ MAGNESIUM BISGLYCINATE BONE & MUSCLE HEALTH 60 SERVINGS 120 VEGAN CAPS" |
| 406 | HIQ Magnesium Bisglycinate 216 mg | 120 Kapsül (Galeri) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/MAGNESIUM.jpg?v=1753106077` | 200 | 119,742 | 2000x2000 | ✅ 120 Kapsüllük ambalaj yanında dökülen beyaz magnezyum kapsülleri stüdyo çekimi |
| 407 | Proteinocean Flava Vitamin D3 + K2 | 25 ml Sprey (166 Puf - 1.80 TL / Servis) | Aromasız | `https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/b793f75f-3360-4ed7-9d43-38cb0ece1a5a/1080/d3k2-1-1.webp` | 200 | 37,364 | 1080x1080 | ✅ "FLAVA PROTEINOCEAN.COM VITAMIN D3 K2 1000 IU Vitamin D3, 25 mcg Vitamin K2 166 Puff 25 ml Sprey" |
| 407 | Proteinocean Flava Vitamin D3 + K2 | 25 ml Sprey (Galeri) | Aromasız | `https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/f4804319-7fb4-4c13-825f-471560a70afa/1080/d3k2-2.webp` | 200 | 19,430 | 1080x1080 | ✅ 25 ml sprey şişesi tek başına ürün görseli |
| 408 | Proteinocean Vitamin B12 | 60 Kapsül (60 Servis - 4.98 TL / Servis) | Aromasız | `https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/65b9353a-98fe-44db-9ddb-fd242c114f89/1080/vitaminb12-new.webp` | 200 | 23,742 | 1080x1080 | ✅ "FLAVA VITAMIN B12 Methylcobalamin Active form of Vitamin B12 60 Kapsül / Capsules" |
| 409 | Hardline Vitamin Mineral | 120 Tablet (60 Servis - 9.48 TL / Servis) | Aromasız | `https://www.hardlinenutrition.com/image/cache/catalog/saglikli-yasam/hardline-nutrition-vitamin-mineral-120-tablet-600x600.png` | 200 | 193,682 | 600x600 | ✅ "HARDLINE NUTRITION VITAMIN MINERAL 12 ESSENTIAL VITAMINS, 9 KEY MINERALS 60 SERVINGS 120 TABLETS" |
| 410 | Bigjoy ZMA | 120 Kapsül (40 Servis - 9.75 TL / Servis) | Aromasız | `https://www.bigjoy.com.tr/image/cache/catalog/yurunler/vitamin/ZMA-800x800.webp` | 200 | 47,228 | 800x800 | ✅ "BIGJOY ZMA Capsules Zinc / Magnesium / Vitamin B6, 40 SERVINGS 120 KAPSÜL" |
| 411 | HIQ ZMA + | 30 Kapsül (30 Servis - 9.30 TL / Servis) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/zma-vitrin.png?v=1775481688` | 200 | 441,385 | 2000x2000 | ✅ "HIQ ZMA+ ZINC + MAGNESIUM COMPLEX RECOVERY + STRENGTH 30 SERVINGS 30 CAPS" |
| 411 | HIQ ZMA + | 30 Kapsül (Galeri) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZMA-THUMBNAIL.jpg?v=1775481688` | 200 | 151,048 | 2000x2000 | ✅ 30 Kapsüllük ambalaj yanında dökülen beyaz kapsüller stüdyo çekimi |
| 411 | HIQ ZMA + | 60 Kapsül (60 Servis - 7.65 TL / Servis) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZMA-min.png?v=1753183780` | 200 | 416,505 | 2000x2000 | ✅ "HIQ ZMA+ ZINC + MAGNESIUM COMPLEX RECOVERY + STRENGTH 60 SERVINGS 60 CAPS" |
| 411 | HIQ ZMA + | 60 Kapsül (Galeri) | Aromasız | `https://cdn.shopify.com/s/files/1/0579/3795/2829/files/ZMA.jpg?v=1753183780` | 200 | 127,882 | 2000x2000 | ✅ 60 Kapsüllük ambalaj yanında dökülen beyaz kapsüller stüdyo çekimi |

---

## 2. Kategori Çeşitliliği ve Marka Dağılımı

- **Multivitamin:** HIQ Multi-Vitamin Complex (30 & 60 Kapsül), Hardline Vitamin Mineral (120 Tablet)
- **Omega-3 Balık Yağı:** Ocean Plus 1200 mg Saf Balık Yağı (50 Softjel)
- **ZMA:** Hardline ZMA (180 Kapsül), Bigjoy ZMA (120 Kapsül), HIQ ZMA + (30 & 60 Kapsül)
- **Magnezyum:** Bigjoy Magnesium Multiform (60 Tablet), HIQ Magnesium Bisglycinate (60 & 120 Kapsül)
- **C Vitamini:** HIQ Vitamin C 1000 mg (30 & 60 Tablet)
- **Çinko:** HIQ Zinc Bisglycinate 15 mg (60 & 120 Kapsül)
- **D3 + K2:** Proteinocean Flava Vitamin D3 + K2 (25 ml Sprey / 166 Puf)
- **B12 Vitamini:** Proteinocean Vitamin B12 (60 Kapsül)

Markalar: **HIQ**, **Ocean (Orzax)**, **Hardline Nutrition**, **Bigjoy Nutrition**, **Proteinocean** (5 farklı saygın Türk / uluslararası marka).

---

## 3. Çıkarılan / Elenen Aromalar ve Nedenleri
- Kapsül ve tablet ürünler doğası gereği tatlandırılmamış ve yutulabilir formda olduğundan standarda uygun olarak `flavors = listOf("Aromasız")` olarak yapılandırıldı.
- E-ticaret sitelerindeki promosyon/kampanya banner'ları (`GORSEL-1`, `GORSEL-2` vb.) kural 37 gereğince galeriye eklenmedi; yalnızca ambalaj ve kapsül içeren gerçek stüdyo ürün fotoğrafları galeriye dahil edildi.
