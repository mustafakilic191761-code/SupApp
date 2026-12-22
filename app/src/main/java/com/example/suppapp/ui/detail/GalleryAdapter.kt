package com.example.suppapp.ui.detail

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.suppapp.R
import com.example.suppapp.databinding.ItemGalleryImageBinding
import com.example.suppapp.ui.theme.WhiteBackgroundRemoverTransformation

// Ürün detay görsel galerisi adaptörü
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
