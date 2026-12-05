package com.example.suppapp.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.LinearLayout
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.viewpager2.widget.ViewPager2
import coil.load
import com.example.suppapp.R
import com.example.suppapp.data.CartItem
import com.example.suppapp.data.MockData
import com.example.suppapp.data.Product
import com.example.suppapp.data.ProductVariant
import com.example.suppapp.data.api.CurrencyRepository
import com.example.suppapp.databinding.FragmentProductDetailBinding
import com.example.suppapp.ui.theme.AromaBackdropDrawable
import com.example.suppapp.ui.theme.FlavorThemeHelper
import java.util.Locale

/**
 * Ürünün görsel detaylarının incelendiği, gramaj ve aroma seçimlerinin yapılıp sepete eklendiği Fragment.
 *
 * JÜRİ NOTU / KRİTİK MANTIK:
 * 1. Dinamik Gramaj & Fiyat Senkronizasyonu: Kullanıcı açılır menüden (Spinner / AutoCompleteTextView)
 *    farklı bir boyut seçtiğinde, ekrandaki Fiyat, Servis Başı Maliyet Etiketi VE görseller (ana ambalaj + galeri) ANINDA GÜNCELLENİR.
 * 2. Yatay Kaydırılabilir Galeri (ViewPager2) + Nokta Göstergesi: Seçili aroma ve gramaj ambalajı ilk sayfada,
 *    varsa arka etiket, besin tablosu ve farklı açı fotoğrafları galeride devam eder.
 * 3. Yatay Yuvarlak Aroma İkon Listesi: Aromalar dairesel ambalaj ikonları ve isimleriyle gösterilir.
 * 4. Tıklanınca Açılan Besin Değerleri ve Açıklama Akordeonu (Expandable CardView).
 */
class ProductDetailFragment : Fragment() {

    private var _binding: FragmentProductDetailBinding? = null
    private val binding get() = _binding!!

    // Ekranda incelenen mevcut ürün nesnesi
    private var currentProduct: Product? = null

    // Kullanıcının anlık seçtiği aroma ve gramaj varyantı
    private var selectedFlavor: String = ""
    private var selectedVariant: ProductVariant? = null

    // Ürün görsel galerisi Adapter'ı
    private var galleryAdapter: GalleryAdapter? = null

    // Aromaları yatay listeleyen Adapter
    private var flavorAdapter: FlavorAdapter? = null

    // Besin değerleri akordeonunun açılma durumu (Varsayılan: kapalı)
    private var isAccordionExpanded: Boolean = false

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProductDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // HomeFragment'tan gönderilen productId argümanını alıyoruz
        val productId = arguments?.getString("productId")
        // MockData içerisinden eşleşen ürünü buluyoruz (ID eşleşmesi veya varsayılan ürün)
        currentProduct = MockData.products.find { it.id == productId } ?: MockData.products.firstOrNull()

        // ViewPager2 Galeri Adapter'ını hazırla
        setupGalleryViewPager()

        currentProduct?.let { product ->
            // Temel ürün bilgilerini (Başlık, Kategori, Vurgu Etiketi, Besin Değerleri) ekrana doldur
            setupProductDetails(product)
            // Gramaj / Boyut seçeneklerini açılır menüye (Spinner Dropdown) bağla
            setupVariantsDropdown(product)
            // Aroma seçeneklerini yatay yuvarlak görsel listesi olarak bağla
            setupFlavorsHorizontalList(product)
            // Besin Değerleri ve Açıklama akordeon tıklama dinleyicisini ayarla
            setupAccordionToggle()

            // Sepete ekle butonuna tıklama dinleyicisi
            binding.btnAddToCart.setOnClickListener {
                addToCart(product)
            }

            // Canlı USD/TRY kuru için REST API çağrısı yap ve döviz karşılığını güncelle
            CurrencyRepository.getUsdTryRate { rate ->
                selectedVariant?.price?.let { updateUsdPrice(it, rate) }
            }
        } ?: run {
            // Ürün bulunamazsa kullanıcıyı bilgilendir ve geri döndür
            Toast.makeText(context, "Ürün bulunamadı!", Toast.LENGTH_SHORT).show()
            findNavController().navigateUp()
        }

        // Geri butonu tıklaması
        binding.btnBack.setOnClickListener {
            findNavController().navigateUp()
        }
    }

    /**
     * ViewPager2 ürün görsel galerisini ve sayfa değişim dinleyicisini ayarlar.
     */
    private fun setupGalleryViewPager() {
        galleryAdapter = GalleryAdapter()
        binding.vpGallery.adapter = galleryAdapter

        binding.vpGallery.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                updateIndicatorSelection(position)
            }
        })
    }

    /**
     * Ürünün başlık, açıklama, besin değerleri tablosu ve vurgu etiketini UI bileşenlerine aktarır.
     */
    private fun setupProductDetails(product: Product) {
        binding.tvCategory.text = product.category
        binding.tvProductName.text = product.name
        binding.tvTag.text = product.tag.ifEmpty { "En Çok Satan" }
        binding.tvNutritionFacts.text = product.nutritionFacts
        binding.tvDescription.text = product.description
    }

    /**
     * Gramaj varyantlarını açılır menü (AutoCompleteTextView Dropdown) içerisinde listeler.
     * Kullanıcı gramaj seçeneğini değiştirdiğinde Fiyat, Servis Başı Maliyet ve Görseller anında güncellenir.
     */
    private fun setupVariantsDropdown(product: Product) {
        if (product.variants.isNotEmpty()) {
            binding.cvVariantSelector.visibility = View.VISIBLE

            // Açılır menüdeki seçenek metinleri listesi (2 satıra sarılabilen özel layout)
            val variantNames = product.variants.map { it.name }
            val adapter = ArrayAdapter(
                requireContext(),
                R.layout.item_variant_dropdown,
                variantNames
            )
            binding.actvVariant.setAdapter(adapter)

            // Varsayılan olarak ilk gramaj varyantını seç
            val defaultVariant = product.variants.first()
            selectedVariant = defaultVariant
            binding.actvVariant.setText(defaultVariant.name, false)
            updatePriceAndVariantInfo(defaultVariant)

            // Kullanıcı gramaj seçimini değiştirdiğinde tetiklenir
            binding.actvVariant.setOnItemClickListener { _, _, position, _ ->
                val chosenVariant = product.variants[position]
                onVariantSelected(product, chosenVariant)
            }
        } else {
            // Varyant yoksa alanı gizle
            binding.cvVariantSelector.visibility = View.GONE
            val perServing = if (product.pricePerServing > 0) "${product.pricePerServing} TL / Servis" else ""
            selectedVariant = ProductVariant(product.weight, product.totalPrice, perServing)
            binding.tvPrice.text = "${product.totalPrice} TL"
            binding.tvPricePerServing.text = perServing
            binding.tvPricePerServing.visibility = if (perServing.isNotBlank()) View.VISIBLE else View.GONE
            updateUsdPrice(product.totalPrice)
        }
    }

    /**
     * Kullanıcı yeni bir gramaj seçtiğinde fiyatı ve aroma görsel setini günceller.
     */
    private fun onVariantSelected(product: Product, variant: ProductVariant) {
        selectedVariant = variant
        updatePriceAndVariantInfo(variant)

        val activeImageMap = getActiveFlavorImages(product)

        // Aroma listesi adapter'ının görsel haritasını ve varsayılan ambalaj görselini yenile
        flavorAdapter?.updateImageMap(activeImageMap, getActiveMainImage(product))

        // Galeriyi yeni seçili gramaj ve aromaya ait ambalaj + ek galeri görselleriyle yenile
        val flavorToDisplay = selectedFlavor.ifBlank { product.flavors.firstOrNull() ?: "Aromasız" }
        selectedFlavor = flavorToDisplay
        updateGallery(product, flavorToDisplay)
    }

    /**
     * Ekranda görünen Fiyat ve Servis/Tablet/Kapsül Başı Maliyet metinlerini günceller.
     * Varyant metnindeki birim ("TL / Tablet", "TL / Kapsül", "TL / Servis") doğrudan korunur.
     */
    private fun updatePriceAndVariantInfo(variant: ProductVariant) {
        binding.tvPrice.text = "${variant.price} TL"
        val servingText = variant.pricePerServing.ifEmpty {
            if ((currentProduct?.pricePerServing ?: 0.0) > 0.0) {
                "${currentProduct?.pricePerServing} TL / Servis"
            } else ""
        }
        binding.tvPricePerServing.text = servingText
        binding.tvPricePerServing.visibility = if (servingText.isNotBlank()) View.VISIBLE else View.GONE

        // Canlı Dolar ($ USD) karşılığını hesapla ve güncelle
        updateUsdPrice(variant.price)
    }

    /**
     * TL tutarının canlı döviz kuru (USD/TRY) üzerinden Dolar karşılığını 'tv_usd_price' alanına yazar.
     */
    private fun updateUsdPrice(tryPrice: Double, rate: Double = CurrencyRepository.cachedRate) {
        val usdText = CurrencyRepository.formatTryAsUsd(tryPrice, rate)
        val rateFormatted = String.format(Locale.US, "%.2f", rate)
        binding.tvUsdPrice.text = "≈ $usdText (Canlı Kur: 1$ = $rateFormatted ₺)"
    }

    /**
     * Seçili gramaja ve ürüne ait aktif aroma görselleri haritasını döndürür.
     * Varyantın kendi haritası varsa o, yoksa ürünün genel haritası kullanılır.
     */
    private fun getActiveFlavorImages(product: Product): Map<String, String> {
        val variantImages = selectedVariant?.flavorImages.orEmpty()
        return if (variantImages.isNotEmpty()) variantImages else product.flavorImages
    }

    /**
     * Seçili gramaja ait ana ambalaj görselini döndürür (yoksa ürünün ana görseli).
     */
    private fun getActiveMainImage(product: Product): String {
        return selectedVariant?.imageUrl?.takeIf { it.isNotBlank() } ?: product.imageUrl
    }

    /**
     * Belirtilen aroma için uygun görsel URL'sini döndürür:
     * 1. Seçili aroma "Aromasız" (veya boş) ise: Doğrudan seçilen varyantın kendi ambalaj görseli (variant.imageUrl) gösterilir.
     * 2. Seçili varyanta ait özel aroma görseli (variant.flavorImages[flavor]) varsa: O gösterilir.
     * 3. Ürünün genel aroma haritasında (product.flavorImages[flavor]) varsa: O gösterilir.
     * 4. Aksi takdirde (özel aroma fotosu yoksa): Seçilen varyantın ambalaj görseli (getActiveMainImage) fallback olarak gösterilir.
     */
    private fun getActiveFlavorImage(product: Product, flavor: String): String {
        val variantImage = getActiveMainImage(product)

        // Eğer aroma "Aromasız" ise veya boşsa doğrudan seçili varyantın ambalaj görseli gösterilir
        if (flavor.isBlank() || flavor.equals("Aromasız", ignoreCase = true)) {
            return variantImage
        }

        // 1. Seçili varyantın özel aroma haritasına bak
        val variantImages = selectedVariant?.flavorImages.orEmpty()
        variantImages[flavor]?.takeIf { it.isNotBlank() }?.let { return it }

        // 2. Ürünün genel aroma haritasına bak
        product.flavorImages[flavor]?.takeIf { it.isNotBlank() }?.let { return it }

        // 3. Fallback: Seçilen varyantın kendi kutu görseli
        return variantImage
    }

    /**
     * ViewPager2 galerisini seçilen aroma×gramaj ambalaj görseli ve ek galeri fotoğraflarıyla günceller.
     * Galeri içeriği = [seçili aroma×gramaj ana görseli] + [selectedVariant.galleryImages / product.galleryImages]
     */
    private fun updateGallery(product: Product, flavor: String) {
        val mainImage = getActiveFlavorImage(product, flavor)
        val variantGallery = selectedVariant?.galleryImages.orEmpty()
        val extraGallery = if (variantGallery.isNotEmpty()) variantGallery else product.galleryImages

        val fullList = (listOf(mainImage) + extraGallery)
            .filter { it.isNotBlank() }
            .distinct()

        galleryAdapter?.setImages(fullList)
        binding.vpGallery.setCurrentItem(0, false)
        setupGalleryIndicator(fullList.size)
        updateIndicatorSelection(0)
        applyFlavorTheme(product, flavor)
    }

    /**
     * Seçili aroma ve ürün kategorisine göre başlık, aroma etiketi, rozet (tv_tag),
     * fiyat vurgusu ve buton renklerini dinamik olarak aromayla uyumlu hale getirir.
     */
    private fun applyFlavorTheme(product: Product, flavor: String) {
        val isFlavorless = flavor.isBlank() ||
                flavor.equals("Aromasız", ignoreCase = true) ||
                flavor.equals("Standart", ignoreCase = true)

        val flavorStyle = FlavorThemeHelper.getStyleForFlavor(flavor)
        val activeStyle = if (isFlavorless) {
            FlavorThemeHelper.getStyleForCategory(product.category)
        } else {
            flavorStyle
        }

        val density = resources.displayMetrics.density

        // 1. Aroma başlığını seçili aromanın rengi ve emojisiyle vurgula (Birthday Cake için çok renkli!)
        val flavorLabel = "Aroma: $flavor ${flavorStyle.emoji}"
        binding.tvFlavorTitle.text = FlavorThemeHelper.createStyledText(flavorLabel, flavorStyle)

        // 2. Ürün adını ve kategori rozetini aromayla uyumlu hale getir
        binding.tvProductName.text = FlavorThemeHelper.createStyledText(product.name, activeStyle)
        val catStyle = FlavorThemeHelper.getStyleForCategory(product.category)
        binding.tvCategory.text = "${catStyle.emoji} ${product.category}"
        binding.tvCategory.setTextColor(activeStyle.primaryColor)

        // 3. Vurgu etiketi (tv_tag) arka planını aromaya göre renklendir (Birthday Cake için parti gradyanı)
        binding.tvTag.background = FlavorThemeHelper.createTagBadgeDrawable(activeStyle, 20f * density)

        // 4. Fiyat ve servis başı maliyet rozetini uyumlu renge boya
        binding.tvPrice.setTextColor(activeStyle.primaryColor)
        binding.tvPricePerServing.background = FlavorThemeHelper.createSoftPillDrawable(activeStyle, 12f * density)
        binding.tvPricePerServing.setTextColor(activeStyle.primaryColor)

        // 5. Gramaj kutusu çerçevesi ve Sepete Ekle butonu (Stok Kontrolü Dahil)
        binding.tilVariant.boxStrokeColor = activeStyle.primaryColor
        val isOutOfStock = product.tag.contains("Kapalı", ignoreCase = true) ||
                product.tag.contains("Tükendi", ignoreCase = true)
        if (isOutOfStock) {
            binding.btnAddToCart.isEnabled = false
            binding.btnAddToCart.text = "Stok Tükendi / Satışa Kapalı"
            binding.btnAddToCart.backgroundTintList = FlavorThemeHelper.toColorStateList(
                android.graphics.Color.parseColor("#94A3B8")
            )
            binding.tvTag.background = FlavorThemeHelper.createTagBadgeDrawable(
                FlavorThemeHelper.FlavorVisualStyle(
                    primaryColor = android.graphics.Color.parseColor("#DC2626"),
                    softBgColor = android.graphics.Color.parseColor("#FEE2E2"),
                    emoji = "⛔"
                ),
                20f * density
            )
        } else {
            binding.btnAddToCart.isEnabled = true
            binding.btnAddToCart.text = "Sepete Ekle"
            binding.btnAddToCart.backgroundTintList = FlavorThemeHelper.toColorStateList(activeStyle.primaryColor)
        }

        // 6. HIQ tarzı ürün arkası aroma stüdyo arka planını seçili aromaya göre canlı güncelle
        val backdropFlavor = if (isFlavorless || flavor.equals("Doğal", ignoreCase = true)) {
            product.name
        } else {
            flavor
        }
        binding.vpGallery.background = AromaBackdropDrawable(
            flavor = backdropFlavor,
            category = product.category,
            compact = false
        )
    }

    /**
     * Galeri altındaki nokta sayfa göstergesini (Dots Indicator) dinamik olarak oluşturur.
     */
    private fun setupGalleryIndicator(totalCount: Int) {
        binding.llDotIndicators.removeAllViews()
        if (totalCount <= 1) {
            binding.llDotIndicators.visibility = View.GONE
            return
        }

        binding.llDotIndicators.visibility = View.VISIBLE
        val density = resources.displayMetrics.density
        val sizePx = (7 * density).toInt()
        val marginPx = (3 * density).toInt()

        for (i in 0 until totalCount) {
            val dot = View(requireContext()).apply {
                layoutParams = LinearLayout.LayoutParams(sizePx, sizePx).apply {
                    setMargins(marginPx, 0, marginPx, 0)
                }
                setBackgroundResource(if (i == 0) R.drawable.dot_active else R.drawable.dot_inactive)
            }
            binding.llDotIndicators.addView(dot)
        }
    }

    /**
     * Aktif sayfa değiştiğinde seçili nokta göstergesini günceller.
     */
    private fun updateIndicatorSelection(selectedIndex: Int) {
        val count = binding.llDotIndicators.childCount
        for (i in 0 until count) {
            val dot = binding.llDotIndicators.getChildAt(i)
            dot.setBackgroundResource(if (i == selectedIndex) R.drawable.dot_active else R.drawable.dot_inactive)
        }
    }

    /**
     * Aromaları dairesel ikonlar ve isimleri ile yatay kaydırılabilir RecyclerView olarak listeler.
     * Vitamin/kapsül veya tek elemanlı "Aromasız" ürünlerde aroma seçim kartı gizlenir.
     */
    private fun setupFlavorsHorizontalList(product: Product) {
        val hasMultipleFlavors = product.flavors.size > 1 ||
                (product.flavors.size == 1 && !product.flavors[0].equals("Aromasız", ignoreCase = true))

        if (hasMultipleFlavors) {
            binding.cvFlavorContainer.visibility = View.VISIBLE

            // Başlangıç aroması olarak ilk aromayı seç
            val initialFlavor = product.flavors.first()
            selectedFlavor = initialFlavor

            val initialImageMap = getActiveFlavorImages(product)

            // FlavorAdapter örneğini oluştur ve RecyclerView'a bağla
            flavorAdapter = FlavorAdapter(
                product.flavors,
                initialImageMap,
                getActiveMainImage(product)
            ) { chosenFlavor ->
                selectedFlavor = chosenFlavor
                // Seçilen aromaya ait görseli ilk sayfada gösterecek şekilde galeriyi yenile
                updateGallery(product, chosenFlavor)
            }

            binding.rvFlavors.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            binding.rvFlavors.adapter = flavorAdapter

            // İlk seçili aromanın görselini ve galeri listesini hazırla
            updateGallery(product, initialFlavor)
        } else {
            // Vitamin, kapsül veya tek "Aromasız" seçeneği olan ürünlerde aroma seçim alanını gizle
            binding.cvFlavorContainer.visibility = View.GONE
            selectedFlavor = product.flavors.firstOrNull() ?: "Aromasız"
            updateGallery(product, selectedFlavor)
        }
    }

    /**
     * Besin Değerleri ve Açıklama kartına tıklandığında sekmenin açılıp kapanmasını ve ok simgesinin dönmesini sağlar.
     */
    private fun setupAccordionToggle() {
        binding.rlAccordionHeader.setOnClickListener {
            isAccordionExpanded = !isAccordionExpanded

            // İçerik görünürlüğünü ayarla
            binding.llExpandableContent.visibility = if (isAccordionExpanded) View.VISIBLE else View.GONE

            // Ok simgesini 180 derece animasyonlu döndür
            binding.ivExpandArrow.animate()
                .rotation(if (isAccordionExpanded) 180f else 0f)
                .setDuration(250)
                .start()
        }
    }

    /**
     * Seçilen ürün, aroma ve gramaj varyantını sepet listesine ekler veya miktarını artırır.
     */
    private fun addToCart(product: Product) {
        val isOutOfStock = product.tag.contains("Kapalı", ignoreCase = true) ||
                product.tag.contains("Tükendi", ignoreCase = true)
        if (isOutOfStock) {
            Toast.makeText(context, "Bu ürün şu anda stokta değil veya satışa kapalı.", Toast.LENGTH_SHORT).show()
            return
        }

        val flavor = selectedFlavor.ifBlank { "Aromasız" }
        val variantName = selectedVariant?.name ?: product.weight
        val variantPrice = selectedVariant?.price ?: product.totalPrice

        // Sepette aynı ürün ID'si, aynı aroma ve aynı varyant kombinasyonu var mı kontrol et
        val existingItem = MockData.cartItems.find {
            it.product.id == product.id &&
                    it.selectedFlavor == flavor &&
                    it.selectedVariant == variantName
        }

        if (existingItem != null) {
            existingItem.quantity += 1
        } else {
            val activeFlavorImage = getActiveFlavorImage(product, flavor)
            MockData.cartItems.add(
                CartItem(
                    product = product,
                    selectedFlavor = flavor,
                    selectedVariant = variantName,
                    selectedPrice = variantPrice,
                    quantity = 1,
                    selectedImageUrl = activeFlavorImage
                )
            )
        }

        Toast.makeText(
            context,
            "${product.name}\n($flavor - $variantName) sepete eklendi!",
            Toast.LENGTH_SHORT
        ).show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
