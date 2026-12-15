package com.example.suppapp

import com.example.suppapp.data.CartItem
import com.example.suppapp.data.MockData
import com.example.suppapp.data.Product
import com.example.suppapp.data.firebase.FirebaseManager
import com.example.suppapp.data.model.User
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Wave 15 Admin/User Ayrı Giriş Rolleri ve Katalog Boyut-Fiyat-Görsel Senkronizasyon Birim Testleri.
 */
class AuthAndCatalogRoleTest {

    @Test
    fun adminLogin_returnsAdminRoleAndMustafaKilic() {
        var loggedInUser: User? = null
        FirebaseManager.demoLogin(isAdmin = true) { result ->
            assertTrue(result.isSuccess)
            loggedInUser = result.getOrNull()
        }

        assertNotNull(loggedInUser)
        assertEquals("admin@suppapp.com", loggedInUser?.email)
        assertEquals("Mustafa Kılıç", loggedInUser?.name)
        assertEquals("admin", loggedInUser?.role)
        assertTrue(loggedInUser?.isAdmin() == true)
        assertTrue(loggedInUser?.isActive == true)
    }

    @Test
    fun customerLogin_returnsUserRoleAndMustafaKilic() {
        var loggedInUser: User? = null
        FirebaseManager.demoLogin(isAdmin = false) { result ->
            assertTrue(result.isSuccess)
            loggedInUser = result.getOrNull()
        }

        assertNotNull(loggedInUser)
        assertEquals("mustafa@suppapp.com", loggedInUser?.email)
        assertEquals("Mustafa Kılıç", loggedInUser?.name)
        assertEquals("user", loggedInUser?.role)
        assertFalse(loggedInUser?.isAdmin() == true)
        assertTrue(loggedInUser?.isActive == true)
    }

    @Test
    fun allCatalogProducts_firstVariantPriceIsSmallestAndImageMatches() {
        val products = MockData.products
        assertTrue("Katalog boş olmamalı", products.isNotEmpty())

        for (product in products) {
            if (product.variants.isNotEmpty()) {
                val firstVariant = product.variants.first()
                val lastVariant = product.variants.last()

                assertTrue(
                    "Ürün #${product.id} (${product.name}) ilk varyant fiyatı (${firstVariant.price}) son varyant fiyatından (${lastVariant.price}) büyük!",
                    firstVariant.price <= lastVariant.price
                )

                if (firstVariant.imageUrl.isNotBlank()) {
                    assertEquals(
                        "Ürün #${product.id} (${product.name}) ana imageUrl başlangıç varyantı imageUrl ile eşleşmeli!",
                        firstVariant.imageUrl,
                        product.imageUrl
                    )
                }
            }
        }
    }

    @Test
    fun product506_zuberProteinBar_hasCacheBustedUrl() {
        val zuber = MockData.products.find { it.id == "506" }
        assertNotNull(zuber)
        assertEquals(
            "https://supplementler2.sm.mncdn.com/Assets/Supplementler/Thumbs/zber_glutensiz_protein_bar_35_gr_12_adet_20573.jpeg?v=2",
            zuber?.imageUrl
        )
    }

    @Test
    fun mockData_updateProduct_updatesDescriptionAndSaleStatus() {
        val testProduct = Product(
            id = "test_wave17_desc",
            name = "Test Wave 17 Ürünü",
            brand = "SuppApp",
            category = "Protein",
            totalPrice = 1500.0,
            imageUrl = "https://cdn.myikas.com/images/00b6c111-71dc-4400-932f-8db87e5da64c/0edba9fb-0f94-428b-afa3-91114b6e0853/900/whey-protein-chocolate-5600-01.webp",
            description = "İlk açıklama"
        )
        MockData.addCustomProduct(testProduct)

        val updated = MockData.updateProduct(
            productId = "test_wave17_desc",
            newName = "Güncellenmiş Wave 17 Ürünü",
            newPrice = 1750.0,
            newStock = 0,
            newImageUrl = testProduct.imageUrl,
            isOnSale = false,
            newDescription = "Admin tarafından güncellenmiş yeni açıklama metni."
        )

        assertNotNull(updated)
        assertEquals("Güncellenmiş Wave 17 Ürünü", updated?.name)
        assertEquals("Admin tarafından güncellenmiş yeni açıklama metni.", updated?.description)
        assertEquals(1750.0, updated?.totalPrice ?: 0.0, 0.01)
        assertTrue(updated?.tag?.contains("Kapalı", ignoreCase = true) == true)
        assertTrue(updated?.tag?.contains("Tükendi", ignoreCase = true) == true)

        MockData.removeProduct("test_wave17_desc")
    }

    @Test
    fun firebaseManager_inMemoryOrdersAndUserFreezeSync() {
        // Admin kullanıcısı giriş yapar
        FirebaseManager.demoLogin(isAdmin = false) { res ->
            assertTrue(res.isSuccess)
        }

        // Sipariş oluşturma -> yerel listeye anında düşer
        val sampleProduct = MockData.products.first()
        var createdOrderId = ""
        FirebaseManager.createOrder(
            items = listOf(CartItem(product = sampleProduct, selectedFlavor = "Çikolata", selectedVariant = "400g", selectedPrice = 1299.0, quantity = 1)),
            totalPrice = 1299.0
        ) { res ->
            assertTrue(res.isSuccess)
            createdOrderId = res.getOrNull()?.id ?: ""
        }
        assertTrue(createdOrderId.isNotBlank())

        // Siparişi onayla
        FirebaseManager.approveOrder(createdOrderId) { res ->
            assertTrue(res.isSuccess)
        }

        // Sipariş listesinde Onaylandı olarak göründüğünü doğrula
        FirebaseManager.getOrders { res ->
            assertTrue(res.isSuccess)
            val approved = res.getOrNull()?.find { it.id == createdOrderId }
            assertNotNull(approved)
            assertEquals("Onaylandı", approved?.status)
        }

        // Kullanıcıyı dondur -> demoLogin engellenmeli -> tekrar aktifleştir
        FirebaseManager.toggleUserStatusByAdmin("seed_user_mustafa", false) { res ->
            assertTrue(res.isSuccess)
        }
        FirebaseManager.demoLogin(isAdmin = false) { res ->
            assertTrue("Dondurulmuş kullanıcı giriş yapamamalı", res.isFailure)
        }
        FirebaseManager.toggleUserStatusByAdmin("seed_user_mustafa", true) { res ->
            assertTrue(res.isSuccess)
        }
    }

    @Test
    fun presentationAccounts_rolesNormalizationWrongPasswordAndFreezeCheck() {
        // Admin e-posta kontrolü
        assertTrue(FirebaseManager.isAdminEmail("admin@suppapp.com"))
        assertTrue(FirebaseManager.isAdminEmail("mustafakilic61@gmail.com"))
        assertTrue(FirebaseManager.isAdminEmail("MUSTAFAKILIC61"))
        assertFalse(FirebaseManager.isAdminEmail("emirsaglam59@gmail.com"))
        assertFalse(FirebaseManager.isAdminEmail("mustafa@suppapp.com"))

        // 1. Admin manuel giriş (tam e-posta ve eksik alan adı ile)
        var adminUser: User? = null
        FirebaseManager.login("mustafakilic61@gmail.com", "191761Ts") { res ->
            assertTrue("Admin girişi başarılı olmalı", res.isSuccess)
            adminUser = res.getOrNull()
        }
        assertNotNull(adminUser)
        assertEquals("Mustafa Kılıç", adminUser?.name)
        assertEquals("mustafakilic61@gmail.com", adminUser?.email)
        assertEquals("admin", adminUser?.role)
        assertTrue(adminUser?.isAdmin() == true)

        var shorthandAdmin: User? = null
        FirebaseManager.login("mustafakilic61", "191761Ts") { res ->
            assertTrue("Kısa yazılımlı admin girişi başarılı olmalı", res.isSuccess)
            shorthandAdmin = res.getOrNull()
        }
        assertEquals("mustafakilic61@gmail.com", shorthandAdmin?.email)
        assertTrue(shorthandAdmin?.isAdmin() == true)

        // 2. Müşteri manuel giriş (Emir Sağlam)
        var emirUser: User? = null
        FirebaseManager.login("emirsaglam59@gmail.com", "191761Ts") { res ->
            assertTrue("Emir Sağlam girişi başarılı olmalı", res.isSuccess)
            emirUser = res.getOrNull()
        }
        assertNotNull(emirUser)
        assertEquals("Emir Sağlam", emirUser?.name)
        assertEquals("emirsaglam59@gmail.com", emirUser?.email)
        assertEquals("user", emirUser?.role)
        assertFalse(emirUser?.isAdmin() == true)

        var shorthandEmir: User? = null
        FirebaseManager.login("emirsaglam59", "191761Ts") { res ->
            assertTrue("Kısa yazılımlı Emir girişi başarılı olmalı", res.isSuccess)
            shorthandEmir = res.getOrNull()
        }
        assertEquals("emirsaglam59@gmail.com", shorthandEmir?.email)
        assertEquals("user", shorthandEmir?.role)

        // 3. Yanlış şifre kesinlikle reddedilmeli
        FirebaseManager.login("mustafakilic61@gmail.com", "yanlis123") { res ->
            assertTrue("Yanlış şifre reddedilmeli", res.isFailure)
            assertEquals("E-posta veya şifre hatalı.", res.exceptionOrNull()?.message)
        }
        FirebaseManager.login("emirsaglam59@gmail.com", "yanlis123") { res ->
            assertTrue("Yanlış şifre reddedilmeli", res.isFailure)
            assertEquals("E-posta veya şifre hatalı.", res.exceptionOrNull()?.message)
        }

        // 4. Dondurulmuş hesap engeli
        FirebaseManager.toggleUserStatusByAdmin("seed_user_emir59", false) { res ->
            assertTrue(res.isSuccess)
        }
        FirebaseManager.login("emirsaglam59@gmail.com", "191761Ts") { res ->
            assertTrue("Dondurulmuş Emir hesabı giriş yapamamalı", res.isFailure)
            assertTrue(res.exceptionOrNull()?.message?.contains("dondurulmuştur") == true)
        }
        FirebaseManager.toggleUserStatusByAdmin("seed_user_emir59", true) { res ->
            assertTrue(res.isSuccess)
        }
    }
}
