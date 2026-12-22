package com.example.suppapp.data.api

import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.Locale

// Frankfurter API üzerinden USD/TRY kurunu çeken repository
object CurrencyRepository {

    private const val BASE_URL = "https://api.frankfurter.app/"

    const val DEFAULT_FALLBACK_RATE = 50.43

    var cachedRate: Double = DEFAULT_FALLBACK_RATE
        private set

    private val apiService: CurrencyApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(CurrencyApiService::class.java)
    }

    // Güncel USD/TRY kurunu asenkron olarak getirir
    fun getUsdTryRate(callback: (Double) -> Unit) {
        apiService.getUsdToTryRate().enqueue(object : Callback<CurrencyResponse> {
            override fun onResponse(call: Call<CurrencyResponse>, response: Response<CurrencyResponse>) {
                val rate = response.body()?.tryRate
                if (response.isSuccessful && rate != null && rate > 0.0) {
                    cachedRate = rate
                    callback(rate)
                } else {
                    callback(cachedRate)
                }
            }

            override fun onFailure(call: Call<CurrencyResponse>, t: Throwable) {
                callback(cachedRate)
            }
        })
    }

    // TL tutarını USD'ye çevirir
    fun convertTryToUsd(tryAmount: Double, rate: Double = cachedRate): Double {
        val activeRate = if (rate > 0.0) rate else DEFAULT_FALLBACK_RATE
        return tryAmount / activeRate
    }

    // USD tutarını metin olarak biçimlendirir
    fun formatUsdPrice(usdAmount: Double): String {
        return String.format(Locale.US, "$%.2f USD", usdAmount)
    }

    // TL tutarını USD metnine çevirir
    fun formatTryAsUsd(tryAmount: Double, rate: Double = cachedRate): String {
        val usd = convertTryToUsd(tryAmount, rate)
        return formatUsdPrice(usd)
    }
}
