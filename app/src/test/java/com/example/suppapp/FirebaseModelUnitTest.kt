package com.example.suppapp

import com.example.suppapp.data.model.Order
import com.example.suppapp.data.model.OrderItem
import com.example.suppapp.data.model.User
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

/**
 * Wave 5 Firebase Veri Modelleri ve Rol Tabanlı Mantık Birim Testleri.
 */
class FirebaseModelUnitTest {

    @Test
    fun userModel_adminRole_isAdminReturnsTrue() {
        val adminUser = User(
            uid = "admin123",
            name = "Yönetici",
            email = "admin@suppapp.com",
            role = "admin",
            isActive = true
        )
        assertTrue(adminUser.isAdmin())
        assertTrue(adminUser.isActive)
        assertEquals("admin@suppapp.com", adminUser.email)
    }

    @Test
    fun userModel_normalUser_isAdminReturnsFalse() {
        val normalUser = User(
            uid = "user456",
            name = "Ahmet Yılmaz",
            email = "ahmet@gmail.com",
            role = "user",
            isActive = true
        )
        assertFalse(normalUser.isAdmin())
        assertTrue(normalUser.isActive)
    }

    @Test
    fun userModel_frozenAccount_isActiveIsFalse() {
        val frozenUser = User(
            uid = "user789",
            name = "Dondurulmuş Hesap",
            email = "frozen@gmail.com",
            role = "user",
            isActive = false
        )
        assertFalse(frozenUser.isActive)
    }

    @Test
    fun orderModel_defaultStatus_isBekliyor() {
        val item = OrderItem(
            productId = "1",
            productName = "Proteinocean Whey",
            brand = "Proteinocean",
            flavor = "Çikolata",
            variant = "400g",
            price = 1299.0,
            quantity = 2
        )
        val order = Order(
            id = "order_001",
            userId = "user456",
            userName = "Ahmet Yılmaz",
            items = listOf(item),
            totalPrice = 2598.0
        )

        assertEquals("Bekliyor", order.status)
        assertEquals(1, order.items.size)
        assertEquals(2598.0, order.totalPrice, 0.01)
        assertEquals("Çikolata", order.items[0].flavor)
    }
}
