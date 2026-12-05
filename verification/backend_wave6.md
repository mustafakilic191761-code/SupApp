# SuppApp Backend Canlı Döviz Kuru (USD/TRY) REST Web API Doğrulama Raporu (Wave 6)

Bu rapor, SuppApp projesine eklenen anlık döviz kuru (USD/TRY) REST Web API servis ve veri yönetimi geliştirmesini belgeler.

---

## 1. Geliştirilen Dosyalar ve Mimarisi

### A. Veri Modeli (`app/src/main/java/com/example/suppapp/data/api/CurrencyResponse.kt`)
- Frankfurter REST API JSON şeması ile birebir uyumlu:
  - `amount`: Baz para birimi miktarı (`Double = 1.0`).
  - `base`: Baz para birimi (`"USD"`).
  - `date`: Kur tarihi (`String`).
  - `rates`: Döviz oranları haritası (`Map<String, Double>`).
  - `tryRate`: Doğrudan `rates["TRY"]` değerini döndüren yardımcı özellik.

### B. Retrofit Servis Arayüzü (`app/src/main/java/com/example/suppapp/data/api/CurrencyApiService.kt`)
- `@GET("latest")`: `latest?from=USD&to=TRY` sorgusu ile anlık USD bazlı Türk Lirası kurunu çeken Retrofit `Call<CurrencyResponse>` arayüzü.

### C. Kur Yöneticisi (`app/src/main/java/com/example/suppapp/data/api/CurrencyRepository.kt`)
- **Singleton Mimari**: Tek bir Retrofit istemcisi ve önbellek üzerinden çalışır.
- **`getUsdTryRate(callback)`**:
  - `https://api.frankfurter.app/` üzerinden asenkron kur çağrısı yapar.
  - Başarılı yanıtta gelen kuru hafızaya (`cachedRate`) kaydeder ve callback'e iletir.
  - **Hata Toleransı (Fallback)**: Ağ kesintisi veya API hatasında `DEFAULT_FALLBACK_RATE` (50.43) veya son önbelleklenen kuru döner; uygulama asla çökmez.
- **`convertTryToUsd(tryAmount, rate)`**: TL tutarını aktif USD/TRY kuruna bölerek Dolar cinsinden değerini hesaplar.
- **`formatUsdPrice(usdAmount)`**: Amerikan Doları formatında (`Locale.US`, `$XX.XX USD`) metin üretir.
- **`formatTryAsUsd(tryAmount, rate)`**: TL tutarını tek adımda Dolar formatına dönüştürür.

---

## 2. Test ve Derleme Doğrulaması

1. **Birim Testleri (`CurrencyUnitTest.kt`)**:
   - `currencyResponse_tryRate_parsedCorrectly`: JSON model ayrıştırma doğrulaması ✅
   - `currencyResponse_emptyRates_returnsZero`: Boş yanıt güvenliği doğrulaması ✅
   - `currencyRepository_convertTryToUsd_calculatedCorrectly`: Matematiksel kur dönüşüm doğrulaması ✅
   - `currencyRepository_formatUsdPrice_formattedProperly`: Dolar simgesi ve 2 basamak formatlama doğrulaması ✅
   - `currencyRepository_formatTryAsUsd_combinedCorrectly`: TL'den Dolar metnine birleşik dönüşüm doğrulaması ✅
2. **Gradle Derlemesi**:
   - `.\gradlew :app:compileDebugKotlin` -> BUILD SUCCESSFUL (0 hata)
   - `.\gradlew :app:testDebugUnitTest` -> BUILD SUCCESSFUL (tüm birim testler geçti)
   - `.\gradlew :app:assembleDebug` -> BUILD SUCCESSFUL (38 actionable tasks, Debug APK başarıyla üretildi)
