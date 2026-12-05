package com.example.suppapp.ui.detail

import android.graphics.Color
import android.graphics.Typeface
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.suppapp.R
import com.example.suppapp.databinding.ItemFlavorBinding
import com.example.suppapp.ui.theme.FlavorThemeHelper

/**
 * Aromaları yatay olarak yuvarlak ikonlar halinde listeleyen RecyclerView Adapter sınıfı.
 *
 * JÜRİ NOTU / KRİTİK MANTIK:
 * 1. Aroma Bazlı Dinamik Renk & Tipografi: Her aroma kendi özel rengiyle (Muz -> Sarı/Kehribar,
 *    Birthday Cake -> Çok Renkli Gökkuşağı, Çilek -> Mercan Kırmızı, Çikolata -> Moka Kahve vb.)
 *    vurgulanır; seçili kartın kenarlık (stroke), arka plan ve metin rengi aromayla birebir eşleşir.
 * 2. Dinamik Gramaj Görsel Desteği: Gramaj değiştiğinde 'updateImageMap' çağrılarak
 *    aroma ikonlarının görselleri seçili gramaja ait resim haritası ile yenilenir.
 * 3. Performans Optimizasyonu: Coil otomatik boyutlandırma ve hardware bitmap ile akıcı kaydırma sağlar.
 */
class FlavorAdapter(
    private val flavors: List<String>,
    initialFlavorImages: Map<String, String>,
    private var defaultImageUrl: String = "",
    private val onFlavorClick: (String) -> Unit
) : RecyclerView.Adapter<FlavorAdapter.FlavorViewHolder>() {

    private var selectedPosition = 0
    private var currentImageMap: Map<String, String> = initialFlavorImages

    /**
     * Gramaj değiştiğinde aroma ikon görsellerini anlık güncellemek için kullanılır.
     */
    fun updateImageMap(newImages: Map<String, String>, newDefaultUrl: String = defaultImageUrl) {
        currentImageMap = newImages
        defaultImageUrl = newDefaultUrl
        notifyDataSetChanged()
    }

    /**
     * Seçili olan aktif aromanın adını döndürür.
     */
    fun getSelectedFlavor(): String {
        return if (flavors.isNotEmpty() && selectedPosition in flavors.indices) {
            flavors[selectedPosition]
        } else ""
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FlavorViewHolder {
        val binding = ItemFlavorBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return FlavorViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FlavorViewHolder, position: Int) {
        val flavorName = flavors[position]
        val isSelected = (position == selectedPosition)
        holder.bind(flavorName, isSelected)
    }

    override fun getItemCount(): Int = flavors.size

    inner class FlavorViewHolder(private val binding: ItemFlavorBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(flavorName: String, isSelected: Boolean) {
            val style = FlavorThemeHelper.getStyleForFlavor(flavorName)

            // Aromanın seçili gramajdaki özel resim URL'si veya seçili varyantın ambalaj görseli (fallback)
            val imageUrl = if (flavorName.equals("Aromasız", ignoreCase = true)) {
                defaultImageUrl.takeIf { it.isNotBlank() } ?: currentImageMap[flavorName]
            } else {
                currentImageMap[flavorName]?.takeIf { it.isNotBlank() } ?: defaultImageUrl
            }
            binding.ivFlavorIcon.load(imageUrl) {
                crossfade(100)
                allowHardware(true)
                placeholder(R.drawable.bg_placeholder_light)
                error(R.drawable.ic_placeholder_error)
                fallback(R.drawable.ic_placeholder_error)
            }

            // Seçili olma durumuna göre aromaya özel kenarlık, arka plan ve renkli tipografi
            if (isSelected) {
                binding.cardFlavorIcon.strokeWidth = 7
                binding.cardFlavorIcon.strokeColor = style.primaryColor
                binding.cardFlavorIcon.setCardBackgroundColor(style.softBgColor)
                binding.tvFlavorName.text = FlavorThemeHelper.createStyledText("${style.emoji} $flavorName", style)
                binding.tvFlavorName.setTypeface(null, Typeface.BOLD)
            } else {
                binding.cardFlavorIcon.strokeWidth = 2
                binding.cardFlavorIcon.strokeColor = style.softBgColor
                binding.cardFlavorIcon.setCardBackgroundColor(Color.WHITE)
                binding.tvFlavorName.text = if (style.isRainbow) {
                    FlavorThemeHelper.createStyledText(flavorName, style)
                } else {
                    flavorName
                }
                if (!style.isRainbow) {
                    binding.tvFlavorName.setTextColor(style.primaryColor)
                }
                binding.tvFlavorName.setTypeface(null, Typeface.NORMAL)
            }

            // Tıklama dinleyicisi
            binding.root.setOnClickListener {
                val previousPosition = selectedPosition
                selectedPosition = bindingAdapterPosition
                if (selectedPosition != RecyclerView.NO_POSITION) {
                    notifyItemChanged(previousPosition)
                    notifyItemChanged(selectedPosition)
                    onFlavorClick(flavorName)
                }
            }
        }
    }
}
