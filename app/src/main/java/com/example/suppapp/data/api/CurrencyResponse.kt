package com.example.suppapp.data.api

import com.google.gson.annotations.SerializedName

// Döviz kuru API yanıt modeli
data class CurrencyResponse(
    @SerializedName("amount") val amount: Double = 1.0,
    @SerializedName("base") val base: String = "USD",
    @SerializedName("date") val date: String = "",
    @SerializedName("rates") val rates: Map<String, Double> = emptyMap()
) {
    val tryRate: Double
        get() = rates["TRY"] ?: 0.0
}
