package com.example.suppapp.data.model

// Fiziksel mağaza şubesi ve konum/sıcaklık bilgileri
data class StoreLocation(
    val id: Int,
    val name: String,
    val city: String,
    val district: String,
    val address: String,
    val latitude: Double,
    val longitude: Double,
    val phone: String,
    val workingHours: String,
    val distanceKm: Double? = null,
    val liveTempCelsius: Double? = null,
    val weatherStatus: String = "Mağaza Açık"
)
