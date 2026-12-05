package com.example.suppapp.data.api

import com.google.gson.annotations.SerializedName

/**
 * Open-Meteo REST Web API Anlık Hava Durumu Veri Modeli.
 */
data class CurrentWeather(
    @SerializedName("temperature") val temperature: Double = 19.5,
    @SerializedName("windspeed") val windspeed: Double = 0.0,
    @SerializedName("weathercode") val weathercode: Int = 0,
    @SerializedName("is_day") val isDay: Int = 1,
    @SerializedName("time") val time: String = ""
)

/**
 * Open-Meteo REST Web API ('https://api.open-meteo.com/v1/forecast?current_weather=true') Yanıt Sınıfı.
 */
data class WeatherResponse(
    @SerializedName("latitude") val latitude: Double = 0.0,
    @SerializedName("longitude") val longitude: Double = 0.0,
    @SerializedName("current_weather") val currentWeather: CurrentWeather? = null
) {
    val temperatureCelsius: Double
        get() = currentWeather?.temperature ?: 19.5
}
