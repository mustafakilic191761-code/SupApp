package com.example.suppapp.data.api

import retrofit2.Call
import retrofit2.http.GET
import retrofit2.http.Query

/**
 * Open-Meteo REST Web API Retrofit Arayüzü (2. Harici Web API Entegrasyonu).
 */
interface WeatherApiService {

    /**
     * Verilen GPS enlem (latitude) ve boylam (longitude) koordinatları için
     * anlık sıcaklık ve hava durumu verilerini getirir.
     * Endpoint: https://api.open-meteo.com/v1/forecast?latitude=...&longitude=...&current_weather=true
     */
    @GET("v1/forecast")
    fun getCurrentWeather(
        @Query("latitude") latitude: Double,
        @Query("longitude") longitude: Double,
        @Query("current_weather") currentWeather: Boolean = true
    ): Call<WeatherResponse>
}
