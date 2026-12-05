package com.example.suppapp.data.model

/**
 * SuppApp Fiziksel Mağaza Şubesi ve Konum/Hava Durumu Veri Modeli.
 *
 * @property id Şube benzersiz numarası
 * @property name Şube adı (Örn: "SuppApp Sultanbeyli Şubesi")
 * @property city İl (Örn: "İstanbul")
 * @property district İlçe (Örn: "Sultanbeyli")
 * @property address Tam açık adres
 * @property latitude GPS Enlem koordinatı
 * @property longitude GPS Boylam koordinatı
 * @property phone Mağaza iletişim telefonu
 * @property workingHours Çalışma saatleri (Örn: "09:30 - 22:00")
 * @property distanceKm Kullanıcının GPS konumuna olan Haversine kuş uçuşu mesafesi (km)
 * @property liveTempCelsius Open-Meteo REST API üzerinden çekilen anlık mağaza bölgesi sıcaklığı (°C)
 * @property weatherStatus Mağaza durumu ve hava özeti
 */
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
