package com.example.suppapp.data.api

import com.example.suppapp.data.model.StoreLocation
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.pow
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.sqrt

// Mağaza şubeleri, mesafe hesabı ve hava durumu servisi
object StoreRepository {

    private const val BASE_URL = "https://api.open-meteo.com/"

    private const val EARTH_RADIUS_KM = 6371.0

    const val DEFAULT_FALLBACK_TEMP = 19.5

    private val tempCache = mutableMapOf<Int, Double>()

    val stores: List<StoreLocation> = listOf(
        StoreLocation(
            id = 1,
            name = "SuppApp Sultanbeyli Şubesi",
            city = "İstanbul",
            district = "Sultanbeyli",
            address = "Abdurrahmangazi Mah. Fatih Bulvarı No: 84, Sultanbeyli / İstanbul",
            latitude = 40.9607,
            longitude = 29.2671,
            phone = "0216 496 34 34",
            workingHours = "09:30 - 22:00",
            weatherStatus = "Mağaza Açık"
        ),
        StoreLocation(
            id = 2,
            name = "SuppApp İzmit Şubesi",
            city = "Kocaeli",
            district = "İzmit",
            address = "Yahya Kaptan Mah. Symbol AVM Yanı No: 12, İzmit / Kocaeli",
            latitude = 40.7654,
            longitude = 29.9408,
            phone = "0262 311 41 41",
            workingHours = "09:00 - 22:00",
            weatherStatus = "Mağaza Açık"
        ),
        StoreLocation(
            id = 3,
            name = "SuppApp Kadıköy Şubesi",
            city = "İstanbul",
            district = "Kadıköy",
            address = "Caferağa Mah. Bahariye Cad. No: 48, Kadıköy / İstanbul",
            latitude = 40.9901,
            longitude = 29.0291,
            phone = "0216 336 19 07",
            workingHours = "09:00 - 23:00",
            weatherStatus = "Mağaza Açık"
        ),
        StoreLocation(
            id = 4,
            name = "SuppApp Trabzon Şubesi",
            city = "Trabzon",
            district = "Ortahisar",
            address = "Kalkınma Mah. Forum Trabzon Yanı No: 25, Ortahisar / Trabzon",
            latitude = 40.9958,
            longitude = 39.7697,
            phone = "0462 330 61 61",
            workingHours = "10:00 - 22:00",
            weatherStatus = "Mağaza Açık"
        ),
        StoreLocation(
            id = 5,
            name = "SuppApp Ankara Çankaya Şubesi",
            city = "Ankara",
            district = "Çankaya",
            address = "Kızılay Atatürk Bulvarı No: 112, Çankaya / Ankara",
            latitude = 39.9208,
            longitude = 32.8541,
            phone = "0312 418 06 06",
            workingHours = "09:00 - 22:00",
            weatherStatus = "Mağaza Açık"
        )
    )

    private val weatherApiService: WeatherApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(WeatherApiService::class.java)
    }

    fun getAllStores(): List<StoreLocation> = stores

    // Haversine formülü ile iki koordinat arası mesafe (km)
    fun calculateHaversineDistanceKm(
        lat1: Double,
        lon1: Double,
        lat2: Double,
        lon2: Double
    ): Double {
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)

        val a = sin(dLat / 2).pow(2.0) +
                cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) *
                sin(dLon / 2).pow(2.0)

        val c = 2 * atan2(sqrt(a), sqrt(1 - a))
        val rawDistance = EARTH_RADIUS_KM * c

        return (rawDistance * 10.0).roundToInt() / 10.0
    }

    // Şubeleri kullanıcı konumuna göre yakından uzağa sıralar
    fun getStoresWithDistance(userLat: Double, userLon: Double): List<StoreLocation> {
        return stores.map { store ->
            val distance = calculateHaversineDistanceKm(
                userLat,
                userLon,
                store.latitude,
                store.longitude
            )
            store.copy(
                distanceKm = distance,
                liveTempCelsius = tempCache[store.id] ?: store.liveTempCelsius
            )
        }.sortedBy { it.distanceKm ?: Double.MAX_VALUE }
    }

    // Şube koordinatı için anlık sıcaklığı Open-Meteo API'den çeker
    fun fetchStoreLiveWeather(store: StoreLocation, callback: (Double) -> Unit) {
        tempCache[store.id]?.let { cached ->
            callback(cached)
            return
        }

        weatherApiService.getCurrentWeather(store.latitude, store.longitude)
            .enqueue(object : Callback<WeatherResponse> {
                override fun onResponse(
                    call: Call<WeatherResponse>,
                    response: Response<WeatherResponse>
                ) {
                    val temp = response.body()?.currentWeather?.temperature
                    if (response.isSuccessful && temp != null) {
                        tempCache[store.id] = temp
                        callback(temp)
                    } else {
                        callback(DEFAULT_FALLBACK_TEMP)
                    }
                }

                override fun onFailure(call: Call<WeatherResponse>, t: Throwable) {
                    callback(DEFAULT_FALLBACK_TEMP)
                }
            })
    }
}
