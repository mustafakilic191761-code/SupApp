package com.example.suppapp.ui.stores

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.suppapp.data.api.StoreRepository
import com.example.suppapp.data.model.StoreLocation
import com.example.suppapp.databinding.ItemStoreBinding
import java.util.Locale

// Mağaza şubeleri listesi adaptörü
class StoreAdapter(
    private var stores: List<StoreLocation>,
    private val onDirectionsClick: (StoreLocation) -> Unit,
    private val onCallClick: (StoreLocation) -> Unit
) : RecyclerView.Adapter<StoreAdapter.StoreViewHolder>() {

    // ViewHolder, item_store.xml kartındaki tüm bileşenlere ViewBinding ile hızlı ve tip güvenli erişim sağlar.
    inner class StoreViewHolder(val binding: ItemStoreBinding) :
        RecyclerView.ViewHolder(binding.root)

    // RecyclerView ekranda görünecek kadar kart şablonu (item_store
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): StoreViewHolder {
        val binding = ItemStoreBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return StoreViewHolder(binding)
    }

    // Her mağaza kartına şube bilgilerini, Haversine km mesafesini ve Open-Meteo REST API canlı hava sıcaklığını bağlar.
    override fun onBindViewHolder(holder: StoreViewHolder, position: Int) {
        val store = stores[position]
        with(holder.binding) {
            // Liste Haversine mesafesine göre artan sıralandığı için 0
            tvNearestBadge.visibility = if (position == 0) View.VISIBLE else View.GONE

            tvStoreName.text = store.name
            val distText = store.distanceKm?.let {
                String.format(Locale.US, "📍 %.1f km", it)
            } ?: "📍 Mesafe Hesaplanıyor"
            tvStoreDistance.text = distText

            tvStoreAddress.text = store.address
            tvStoreHoursPhone.text = "🕒 ${store.workingHours}   •   📞 ${store.phone}"

            // API yanıtı gelene kadar ekranda boşluk kalmaması için varsayılan/önbellekteki sıcaklık gösterilir.
            val initialTemp = store.liveTempCelsius ?: StoreRepository.DEFAULT_FALLBACK_TEMP
            tvStoreWeather.text = String.format(
                Locale.US,
                "🌤️ %.1f°C • %s (Canlı Hava API)",
                initialTemp,
                store.weatherStatus
            )

            // 2. Dış REST Web API (Open-Meteo) asenkron çağrısı
            StoreRepository.fetchStoreLiveWeather(store) { liveTemp ->
                if (holder.bindingAdapterPosition == position) {
                    tvStoreWeather.text = String.format(
                        Locale.US,
                        "🌤️ %.1f°C • %s (Canlı Hava API)",
                        liveTemp,
                        store.weatherStatus
                    )
                }
            }

            // Yol tarifi (Google Maps Intent) ve arama (Dialer Intent) tıklamaları üst Fragment'a lambda ile aktarılır.
            btnStoreDirections.setOnClickListener { onDirectionsClick(store) }
            btnStoreCall.setOnClickListener { onCallClick(store) }
        }
    }

    override fun getItemCount(): Int = stores.size

    // GPS konumu değiştiğinde yeni mesafe sıralamasına göre 5 şubelik listeyi yeniler.
    fun updateStores(newStores: List<StoreLocation>) {
        stores = newStores
        notifyDataSetChanged()
    }
}
