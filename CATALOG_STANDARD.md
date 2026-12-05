# SuppApp Katalog Standardı (Wave 4) — TÜM EKİP İÇİN ZORUNLU

Bu dosya, katalog verisi ekleyen/düzelten her ajanın uyacağı tek standarttır. Yönetici `[done]` mesajlarını bu listeye göre denetler.

## 1. Dosya yapısı ve sahiplik (çakışma YASAK — sadece kendi dosyana yaz)

`app/src/main/java/com/example/suppapp/data/catalog/` altında:

| Dosya | Object adı | Kategori | ID aralığı | Sahibi |
|---|---|---|---|---|
| `WheyCatalogA.kt` | `WheyCatalogA` | `"Protein"` | 1–5 (mevcut) | `backend` |
| `WheyCatalogB.kt` | `WheyCatalogB` | `"Protein"` | 6–11 (mevcut) | `wheyb` |
| `CreatineCatalog.kt` | `CreatineCatalog` | `"Kreatin"` | 12–16 (mevcut) + 100–199 (yeni) | `creatine` |
| `PreWorkoutCatalog.kt` | `PreWorkoutCatalog` | `"Pre-Workout"` | 200–299 | `preworkout` |
| `AminoCatalog.kt` | `AminoCatalog` | `"Amino Asit"` | 300–399 | `amino` |
| `VitaminCatalog.kt` | `VitaminCatalog` | `"Vitamin"` | 400–499 | `vitamin` |

Her object: `object XCatalog { val items: List<Product> = listOf( ... ) }`
`MockData.products = WheyCatalogA.items + WheyCatalogB.items + CreatineCatalog.items + PreWorkoutCatalog.items + AminoCatalog.items + VitaminCatalog.items`
`Product.kt`, `MockData.kt` → yalnızca `backend`. UI/layout/adapter → yalnızca `frontend`. Gradle/scripts → yalnızca `technical`.

## 2. Ürün verisi kuralları

- Gerçek ürün, gerçek marka, Türkiye'de satılan güncel fiyat (kaynak: marka sitesi, supplementler.com, proteinocean.com, hardlinenutrition.com, bigjoy.com.tr, takehiq.com, trendyol, hepsiburada). Fiyat uydurma yok.
- Varyant adı formatı aynen: `"<boyut> (<N> Servis - <X.XX> TL / Servis)"` — ör. `"300g (60 Servis - 11.65 TL / Servis)"`, `"90 Tablet (90 Servis - 3.32 TL / Servis)"`. `pricePerServing = "<X.XX> TL / Servis"` ve `price / N` ile tutarlı olmalı (2 ondalık).
- Her ürün: `brand`, `tag`, `category`, `description` (Türkçe, 1–2 cümle), `nutritionFacts` (Whey'deki gibi madde işaretli `"1 Porsiyon (...):\n• ..."`), `flavors`, `variants`, ana `imageUrl`.
- Mümkünse ürün başına ≥2 boyut. Tek boyutu olan ürün kabul, ama kategori başına en az 5 farklı marka/ürün.
- Aroması olmayan ürünlerde (kapsül/tablet) `flavors = listOf("Aromasız")`.

## 3. GÖRSEL KURALLARI (en kritik kısım — kullanıcı şikâyeti buradan)

1. **Her boyut kendi fotoğrafı**: `variant.imageUrl` o boyutun gerçek ambalajı olmalı. İki farklı boyut aynı URL'yi kullanamaz.
2. **Her aroma kendi fotoğrafı (her boyut için)**: `variant.flavorImages[aroma]` = o boyut + o aromanın gerçek ambalajı. Aynı varyant içinde iki farklı aroma aynı URL'yi kullanamaz.
3. Bir aromanın bir boyutta gerçek fotoğrafı yoksa: o aromayı ürünün `flavors` listesinden ÇIKAR (aynı fotoyu kopyalamak YASAK). Çıkarılan aromayı doğrulama logunda belirt.
4. **URL uydurma / ID tahmini YASAK.** (Örn. supplementler `..._gr_119730.jpeg` gibi numarayı değiştirerek denemek yasak — bu yöntemle "Vanilla" diye konan görselin aslında **Banana Cream** olduğu yönetici tarafından tespit edildi.) URL sadece gerçek ürün sayfasının HTML'inden / JSON-LD'sinden / varyant verisinden alınır.
5. **GÖRSEL DOĞRULAMA ZORUNLU**: HTTP 200 yetmez. Her URL'yi `scratch` klasörüne indir ve `read_file` ile **gözünle aç**; ambalaj üzerindeki marka, ürün adı, **aroma yazısı** ve **gramaj** veriyle birebir eşleşmeli. Eşleşmiyorsa kullanma.
6. Netlik: mümkün olan en büyük sürüm (≥ 600px, tercihen ≥ 800px; supplementler'de `mnresize/900` yerine orijinal `Assets/.../Thumbs/...`). Beyaz/şeffaf zemin, kutu tam kadraj (kırpık, kolaj, kampanya banner'ı, insan fotoğrafı YOK).
7. `galleryImages` (opsiyonel, varyant başına 0–3): arka etiket / besin tablosu / farklı açı — aynı doğrulama kurallarıyla.

## 4. Doğrulama logu (her ajan kendi dosyası)

`verification/<ajan-adı>.md` — tablo: `id | ürün | boyut | aroma | URL | HTTP | byte | piksel | görsel kontrol (✅ + ambalajda okunan aroma/gramaj)`.
Çıkarılan aromalar ve nedenleri ayrıca listelenir.

## 5. Bitiş kriteri (`@coordinator [done] ...`)

- Kendi dosyan derleniyor: `.\gradlew.bat :app:compileDebugKotlin` BUILD SUCCESSFUL.
- `scripts\verify_images.ps1` kendi URL'lerinde 0 hata, 0 "aynı varyantta tekrar eden URL".
- Doğrulama logu yazılmış; her satır görsel kontrol ✅.
- Mesajda: eklenen/düzeltilen ürün sayısı, varyant sayısı, aroma×boyut görsel sayısı, çıkarılan aromalar.
- Web sitesi CAPTCHA / bot kontrolü gösterirse ATLATMA; o kaynağı bırak, başka kaynağa geç, yöneticiye bildir.
