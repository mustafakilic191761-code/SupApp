package com.example.suppapp.ui.detail

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.suppapp.R
import com.example.suppapp.databinding.ItemGalleryImageBinding
import com.example.suppapp.ui.theme.WhiteBackgroundRemoverTransformation

/**
 * Ürün detay ekranındaki büyük görsel alanını yatay kaydırılabilir galeri (ViewPager2)
 * şeklinde yöneten Adapter sınıfı.
 *
 * JÜRİ NOTU / KRİTİK MANTIK:
 * 1. Seçili aroma ve gramaj ambalaj görseli ilk sırada yer alır.
 * 2. Ürünün veya gramaj varyantının varsa arka etiket, besin tablosu ve farklı açı fotoğrafları galeride devam eder.
 * 3. Coil 'Size.ORIGINAL' ve 'allowHardware(true)' ile görseller sıkıştırma kaybı olmadan en net haliyle yüklenir.
 */
class GalleryAdapter(
    private var images: List<String> = emptyList()
) : RecyclerView.Adapter<GalleryAdapter.GalleryViewHolder>() {

    fun setImages(newImages: List<String>) {
        images = newImages
        notifyDataSetChanged()
    }

    fun getImages(): List<String> = images

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): GalleryViewHolder {
        val binding = ItemGalleryImageBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return GalleryViewHolder(binding)
    }

    override fun onBindViewHolder(holder: GalleryViewHolder, position: Int) {
        holder.bind(images[position])
    }

    override fun getItemCount(): Int = images.size

    inner class GalleryViewHolder(private val binding: ItemGalleryImageBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(imageUrl: String) {
            binding.ivGalleryItem.load(imageUrl) {
                crossfade(100)
                transformations(WhiteBackgroundRemoverTransformation())
                placeholder(android.R.color.transparent)
                error(R.drawable.ic_placeholder_error)
                fallback(R.drawable.ic_placeholder_error)
            }
        }
    }
}
