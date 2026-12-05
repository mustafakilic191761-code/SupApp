package com.example.suppapp.data.api

import com.google.gson.annotations.SerializedName

/**
 * Frankfurter REST Döviz Kuru API yanıt modeli.
 *
 * Örnek JSON yanıtı:
 * {
 *   "amount": 1.0,
 *   "base": "USD",
 *   "date": "2026-11-18",
 *   "rates": {
 *     "TRY": 50.438
 *   }
 * }
 */
data class CurrencyResponse(
    @SerializedName("amount") val amount: Double = 1.0,
    @SerializedName("base") val base: String = "USD",
    @SerializedName("date") val date: String = "",
    @SerializedName("rates") val rates: Map<String, Double> = emptyMap()
) {
    /**
     * TRY kurunu döner; bulunamazsa 0.0 döner.
     */
    val tryRate: Double
        get() = rates["TRY"] ?: 0.0
}
