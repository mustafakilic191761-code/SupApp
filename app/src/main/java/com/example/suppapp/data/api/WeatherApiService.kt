package com.example.suppapp.data.api

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

// Open-Meteo hava durumu API servisi
interface WeatherApiService {

    @GET("v1/forecast")
    fun getCurrentWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current_weather") currentWeather: Boolean = true
    ): Call<WeatherResponse>
}
