package com.example.suppapp

import com.example.suppapp.data.MockData
import com.example.suppapp.data.Product
import com.example.suppapp.data.api.CurrentWeather
import com.example.suppapp.data.api.StoreRepository
import com.example.suppapp.data.api.WeatherResponse
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Wave 8 Mağaza Şubeleri, GPS Haversine Mesafe Hesaplama, Open-Meteo Hava Durumu
 * ve Dinamik Ürün Ekleme Birim Testleri.
 */
class StoreRepositoryTest {

    @Test
    fun getAllStores_returnsFiveBranches() {
        val stores = StoreRepository.getAllStores()
        assertEquals(5, stores.size)
        assertEquals("SuppApp Sultanbeyli Şubesi", stores[0].name)
        assertEquals("SuppApp İzmit Şubesi", stores[1].name)
        assertEquals("SuppApp Kadıköy Şubesi", stores[2].name)
        assertEquals("SuppApp Trabzon Şubesi", stores[3].name)
        assertEquals("SuppApp Ankara Çankaya Şubesi", stores[4].name)
    }

    @Test
    fun calculateHaversineDistanceKm_samePoint_returnsZero() {
        val dist = StoreRepository.calculateHaversineDistanceKm(40.9607, 29.2671, 40.9607, 29.2671)
        assertEquals(0.0, dist, 0.01)
    }

    @Test
    fun getStoresWithDistance_fromSultanbeyli_sortsNearestToFarthest() {
        // Kullanıcı Sultanbeyli yakınında (40.9607, 29.2671)
        val sortedStores = StoreRepository.getStoresWithDistance(40.9607, 29.2671)
        assertEquals(5, sortedStores.size)

        // En yakın şube Sultanbeyli (0.0 km), ikinci Kadıköy (~20.3 km), en uzak Trabzon (~881 km) olmalı
        assertEquals("SuppApp Sultanbeyli Şubesi", sortedStores[0].name)
        assertEquals(0.0, sortedStores[0].distanceKm ?: -1.0, 0.1)

        assertEquals("SuppApp Kadıköy Şubesi", sortedStores[1].name)
        assertEquals("SuppApp İzmit Şubesi", sortedStores[2].name)
        assertEquals("SuppApp Ankara Çankaya Şubesi", sortedStores[3].name)
        assertEquals("SuppApp Trabzon Şubesi", sortedStores[4].name)

        // Sıralamanın artan mesafe (küçükten büyüğe) olduğunu doğrula
        for (i in 0 until sortedStores.size - 1) {
            val d1 = sortedStores[i].distanceKm ?: 0.0
            val d2 = sortedStores[i + 1].distanceKm ?: 0.0
            assertTrue("Mesafe sıralaması hatalı: $d1 > $d2", d1 <= d2)
        }
    }

    @Test
    fun weatherResponse_parsesCurrentTemperature() {
        val weather = WeatherResponse(
            latitude = 40.9607,
            longitude = 29.2671,
            currentWeather = CurrentWeather(temperature = 21.4, windspeed = 11.2, weathercode = 1)
        )
        assertEquals(21.4, weather.temperatureCelsius, 0.01)
    }

    @Test
    fun mockData_addCustomProduct_addsToProductsList() {
        val initialCount = MockData.products.size
        val customProduct = Product(
            id = "test_custom_999",
            name = "Test Özel Whey",
            brand = "SuppApp Nutrition",
            category = "Protein",
            totalPrice = 1999.0,
            imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/0edba9fb-0f94-428b-afa3-91114b6e0853/900/whey-protein-chocolate-5600-01.webp",
            description = "Test açıklaması"
        )
        MockData.addCustomProduct(customProduct)
        assertEquals(initialCount + 1, MockData.products.size)
        assertNotNull(MockData.products.find { it.id == "test_custom_999" })

        // Ürün güncelleme testi (Fotoğraf, fiyat, stok ve satış durumu)
        MockData.updateProduct(
            productId = "test_custom_999",
            newName = "Güncellenmiş Özel Whey",
            newPrice = 2499.0,
            newStock = 0,
            newImageUrl = "",
            isOnSale = false
        )
        val updated = MockData.products.find { it.id == "test_custom_999" }
        assertNotNull(updated)
        assertEquals("Güncellenmiş Özel Whey", updated?.name)
        assertEquals(2499.0, updated?.totalPrice ?: 0.0, 0.01)
        assertEquals("", updated?.imageUrl)

        // Ürün silme testi
        MockData.removeProduct("test_custom_999")
        assertEquals(initialCount, MockData.products.size)
        MockData.customProducts.clear()
    }
}
