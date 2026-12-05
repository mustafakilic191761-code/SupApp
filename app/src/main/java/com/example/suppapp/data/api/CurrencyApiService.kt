package com.example.suppapp.data.api

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Frankfurter REST Web API Retrofit Arayüzü.
 */
interface CurrencyApiService {

    /**
     * Anlık döviz kurlarını getirir.
     * Varsayılan olarak 1 USD bazında TRY kurunu çeker: 'latest?from=USD&to=TRY'
     */
    @GET("latest")
    fun getUsdToTryRate(
        @Query("from") from: String = "USD",
        @Query("to") to: String = "TRY"
    ): Call<CurrencyResponse>
}
