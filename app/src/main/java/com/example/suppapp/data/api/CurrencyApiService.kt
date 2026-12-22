package com.example.suppapp.data.api

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

// Döviz kuru API servisi (Frankfurter)
interface CurrencyApiService {

    @GET("latest")
    fun getUsdToTryRate(
        @Query("from") from: String = "USD",
        @Query("to") to: String = "TRY"
    ): Call<CurrencyResponse>
}
