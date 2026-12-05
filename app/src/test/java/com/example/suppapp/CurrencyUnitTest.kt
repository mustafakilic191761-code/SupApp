package com.example.suppapp

import com.example.suppapp.data.api.CurrencyRepository
import com.example.suppapp.data.api.CurrencyResponse
import org.junit.Assert.assertEquals
import org.junit.Test

/**
 * Wave 6 REST API ve Döviz Dönüşüm Mantığı Birim Testleri.
 */
class CurrencyUnitTest {

    @Test
    fun currencyResponse_tryRate_parsedCorrectly() {
        val response = CurrencyResponse(
            amount = 1.0,
            base = "USD",
            date = "2026-11-18",
            rates = mapOf("TRY" to 50.438, "EUR" to 0.95)
        )
        assertEquals(50.438, response.tryRate, 0.001)
    }

    @Test
    fun currencyResponse_emptyRates_returnsZero() {
        val response = CurrencyResponse()
        assertEquals(0.0, response.tryRate, 0.001)
    }

    @Test
    fun currencyRepository_convertTryToUsd_calculatedCorrectly() {
        // 1000 TL, kur 50.0 -> 20.0 USD
        val usd = CurrencyRepository.convertTryToUsd(1000.0, 50.0)
        assertEquals(20.0, usd, 0.001)
    }

    @Test
    fun currencyRepository_formatUsdPrice_formattedProperly() {
        val formatted = CurrencyRepository.formatUsdPrice(36.205)
        assertEquals("$36.21 USD", formatted)
    }

    @Test
    fun currencyRepository_formatTryAsUsd_combinedCorrectly() {
        // 1899 TL, kur 50.0 -> 37.98 USD -> "$37.98 USD"
        val formatted = CurrencyRepository.formatTryAsUsd(1899.0, 50.0)
        assertEquals("$37.98 USD", formatted)
    }
}
