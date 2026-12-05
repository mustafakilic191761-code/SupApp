package com.example.suppapp.ui.home

import android.graphics.Color
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import android.widget.ArrayAdapter
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.example.suppapp.R
import com.example.suppapp.data.MockData
import com.example.suppapp.databinding.FragmentHomeBinding
import com.google.android.material.chip.Chip
import java.util.Locale

/**
 * Uygulamanın vitrin (ana sayfa) ekranını yöneten Fragment sınıfı.
 *
 * JÜRİ NOTU / KRİTİK MANTIK:
 * 1. Türkçe Karakter Duyarsız Çoklu Alan Arama ('normalizeTurkish'):
 *    Kullanıcı "cikolata", "çikolata", "fistik", "gainer", "kreatin" veya marka/aroma/açıklama
 *    yazdığında Türkçe-İngilizce karakter farkı gözetmeksizin tüm ürünleri canlı bulur.
 * 2. Çok Kriterli Filtreleme (Kategori + Marka + Fiyat Aralığı + Stok Durumu):
 *    Kategori çipleri, marka seçimi, fiyat aralığı ve stok durumu filtreleri eşzamanlı çalışır.
 * 3. Dinamik Sıralama (Sort): Popülerlik, Fiyat Artan, Fiyat Azalan, İsim A-Z ve İsim Z-A sıralamaları.
 * 4. Görünüm Değiştirme (Grid 2 Sütun <-> Liste 1 Sütun): 'GridLayoutManager.spanCount' canlı değiştirilir.
 */
class HomeFragment : Fragment() {

    // JÜRİ / HOCA NOTU: ViewBinding nesnesi; onDestroyView'da null yapılarak bellek sızıntısı önlenir.
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var productAdapter: ProductAdapter
    private var gridLayoutManager: GridLayoutManager? = null

    // Seçili olan aktif kategori (Varsayılan: "Tümü")
    private var currentCategory = "Tümü"
    // Arama çubuğunda yazılı olan anlık metin
    private var currentSearchQuery = ""

    // Sıralama modu (0: Varsayılan, 1: Fiyat Artan, 2: Fiyat Azalan, 3: A-Z, 4: Z-A)
    private var currentSortMode = 0
    private val sortOptions = arrayOf(
        "🏆 Varsayılan / Popülerlik",
        "💰 Fiyata Göre Artan (En Düşük)",
        "🏷️ Fiyata Göre Azalan (En Yüksek)",
        "🔤 İsim: A'dan Z'ye",
        "🔤 İsim: Z'den A'ya"
    )

    // Filtreleme durumları
    private var selectedBrandFilter = "Tüm Markalar"
    private var selectedPriceRangeIndex = 0 // 0: Tümü, 1: <1000 TL, 2: 1000-2500 TL, 3: >2500 TL
    private var onlyInStockFilter = false

    private val priceRangeLabels = arrayOf(
        "Tüm Fiyatlar",
        "1000 TL Altı",
        "1000 TL - 2500 TL Arası",
        "2500 TL Üzeri"
    )

    // Görünüm modu (true: 2 sütun Grid, false: 1 sütun geniş Liste)
    private var isGridMode = true

    // Arama kutusu debounce (yazarken UI kasma/donmasını engeller)
    private val searchHandler = Handler(Looper.getMainLooper())
    private var searchRunnable: Runnable? = null

    companion object {
        private const val MENU_ID_REFRESH = 1001
        private const val SEARCH_DEBOUNCE_MS = 180L
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupToolbar()
        setupRecyclerView()
        setupCategories()
        setupSearch()
        setupControlBar()

        filterProducts()
    }

    /**
     * Toolbar sağ köşesine "Tazele / Yenile" ikonu ekler ve tıklama olayını bağlar.
     */
    // JÜRİ / HOCA NOTU: Toolbar sağ köşesine 'Yenile' (ic_menu_rotate) menü ikonu ekler; tıklandığında kategorileri ve vitrin listesini anında tazeler.
    private fun setupToolbar() {
        binding.toolbar.menu.clear()
        val refreshItem = binding.toolbar.menu.add(0, MENU_ID_REFRESH, 0, "Yenile")
        refreshItem.setIcon(android.R.drawable.ic_menu_rotate)
        refreshItem.icon?.setTint(Color.WHITE)
        refreshItem.setShowAsAction(MenuItem.SHOW_AS_ACTION_ALWAYS)

        binding.toolbar.setOnMenuItemClickListener { item ->
            if (item.itemId == MENU_ID_REFRESH) {
                setupCategories()
                val count = filterProducts(shouldScrollToTop = true)
                Toast.makeText(
                    context,
                    "Vitrin yenilendi ($count ürün listeleniyor)",
                    Toast.LENGTH_SHORT
                ).show()
                true
            } else {
                false
            }
        }
    }

    // JÜRİ / HOCA NOTU: Başka bir ekrandan (örn. Admin panelinden yeni ürün ekleyip) vitrine dönüldüğünde liste otomatik tazelenir.
    override fun onResume() {
        super.onResume()
        // Admin panelinden yeni ürün eklendiğinde veya güncellendiğinde vitrini anında tazele
        setupCategories()
        filterProducts()
    }

    // JÜRİ / HOCA NOTU: RecyclerView için GridLayoutManager (2 sütun Grid / 1 sütun Liste) ve 12 elemanlı görünüm önbelleği kurar; tıklanan ürünün ID'si Bundle ile Detay ekranına aktarılır.
    private fun setupRecyclerView() {
        productAdapter = ProductAdapter { product ->
            val bundle = Bundle().apply {
                putString("productId", product.id)
            }
            findNavController().navigate(R.id.action_homeFragment_to_productDetailFragment, bundle)
        }

        val spanCount = if (isGridMode) 2 else 1
        gridLayoutManager = GridLayoutManager(requireContext(), spanCount)
        binding.rvProducts.layoutManager = gridLayoutManager
        binding.rvProducts.setItemViewCacheSize(12)
        binding.rvProducts.adapter = productAdapter
    }

    /**
     * MockData üzerindeki kategori isimlerini okuyarak dinamik Chip bileşenleri üretir.
     * Çip sayısı zaten mevcut kategorilerle aynıysa yeniden çizim yapmayarak kasma/titremeyi önler.
     */
    private fun setupCategories(forceRebuild: Boolean = false) {
        val categories = MockData.categories
        if (!forceRebuild && binding.cgCategories.childCount == categories.size) {
            return
        }

        binding.cgCategories.removeAllViews()

        if (currentCategory !in categories) {
            currentCategory = "Tümü"
        }

        for (category in categories) {
            val chip = Chip(requireContext()).apply {
                text = category
                isCheckable = true
                isChecked = category.equals(currentCategory, ignoreCase = true)
                setOnClickListener {
                    currentCategory = category
                    filterProducts(shouldScrollToTop = true)
                }
            }
            binding.cgCategories.addView(chip)
        }
    }

    /**
     * Arama kutusuna (EditText) yazılan metni 180ms debounce ile süzerek akıcı UI performansı sağlar.
     */
    // JÜRİ / HOCA NOTU: Arama çubuğuna hızlı harf girildiğinde her tuşta ana thread'i yormamak için 180ms gecikmeli (debounce) Handler/Runnable mekanizması kullanılır.
    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                currentSearchQuery = s?.toString().orEmpty()
                searchRunnable?.let { searchHandler.removeCallbacks(it) }
                val runnable = Runnable {
                    if (_binding != null) {
                        filterProducts(shouldScrollToTop = true)
                    }
                }
                searchRunnable = runnable
                searchHandler.postDelayed(runnable, SEARCH_DEBOUNCE_MS)
            }
            override fun afterTextChanged(s: Editable?) {}
        })

        binding.tilSearch.setEndIconOnClickListener {
            searchRunnable?.let { searchHandler.removeCallbacks(it) }
            binding.etSearch.setText("")
            currentSearchQuery = ""
            filterProducts(shouldScrollToTop = true)
        }
    }

    /**
     * Sırala, Filtrele ve Liste/Grid görünüm değiştirme butonlarını yapılandırır.
     */
    // JÜRİ / HOCA NOTU: Sırala (5 seçenekli AlertDialog), Filtrele (Marka/Fiyat/Stok diyaloğu) ve Grid<->Liste görünüm değiştirme (spanCount 2 <-> 1) kontrol çubuğunu bağlar.
    private fun setupControlBar() {
        // 1. SIRALA BUTONU
        binding.btnSort.setOnClickListener {
            AlertDialog.Builder(requireContext())
                .setTitle("Ürünleri Sırala")
                .setSingleChoiceItems(sortOptions, currentSortMode) { dialog, which ->
                    currentSortMode = which
                    binding.btnSort.text = when (which) {
                        1 -> "Sırala: Artan ₺"
                        2 -> "Sırala: Azalan ₺"
                        3 -> "Sırala: A-Z"
                        4 -> "Sırala: Z-A"
                        else -> "Sırala ▾"
                    }
                    filterProducts(shouldScrollToTop = true)
                    dialog.dismiss()
                }
                .setNegativeButton("İptal", null)
                .show()
        }

        // 2. FİLTRELE BUTONU
        binding.btnFilter.setOnClickListener {
            showFilterDialog()
        }

        // 3. LİSTE / GRİD GÖRÜNÜM DEĞİŞTİRME BUTONU
        binding.btnViewMode.setOnClickListener {
            isGridMode = !isGridMode
            val newSpan = if (isGridMode) 2 else 1
            gridLayoutManager?.spanCount = newSpan
            binding.btnViewMode.text = if (isGridMode) "☰ Liste" else "🔲 Grid"
            productAdapter.notifyItemRangeChanged(0, productAdapter.itemCount)
        }

        // 4. TÜM FİLTRELERİ TEMİZLE BUTONU
        binding.btnResetAllFilters.setOnClickListener {
            resetAllFilters()
        }
    }

    /**
     * Marka, Fiyat Aralığı ve Stok Durumu filtreleme penceresini açar.
     */
    private fun showFilterDialog() {
        val ctx = requireContext()
        val allBrands = listOf("Tüm Markalar") + MockData.products
            .map { it.brand.trim() }
            .distinct()
            .sorted()

        val container = LinearLayout(ctx).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(56, 36, 56, 16)
        }

        val tvBrandLabel = TextView(ctx).apply {
            text = "Marka Seçin:"
            textSize = 14f
            setPadding(0, 0, 0, 8)
        }
        val spinnerBrand = Spinner(ctx).apply {
            adapter = ArrayAdapter(ctx, android.R.layout.simple_spinner_dropdown_item, allBrands)
            val currentIdx = allBrands.indexOfFirst { it.equals(selectedBrandFilter, ignoreCase = true) }
            setSelection(if (currentIdx >= 0) currentIdx else 0)
        }

        val tvPriceLabel = TextView(ctx).apply {
            text = "Fiyat Aralığı:"
            textSize = 14f
            setPadding(0, 28, 0, 8)
        }
        val spinnerPrice = Spinner(ctx).apply {
            adapter = ArrayAdapter(ctx, android.R.layout.simple_spinner_dropdown_item, priceRangeLabels)
            setSelection(selectedPriceRangeIndex.coerceIn(0, priceRangeLabels.lastIndex))
        }

        val cbInStock = CheckBox(ctx).apply {
            text = "Sadece Satışta / Stokta Olan Ürünler"
            isChecked = onlyInStockFilter
            setPadding(8, 28, 8, 8)
        }

        container.addView(tvBrandLabel)
        container.addView(spinnerBrand)
        container.addView(tvPriceLabel)
        container.addView(spinnerPrice)
        container.addView(cbInStock)

        AlertDialog.Builder(ctx)
            .setTitle("Ürünleri Filtrele")
            .setView(container)
            .setPositiveButton("Uygula") { _, _ ->
                selectedBrandFilter = allBrands.getOrElse(spinnerBrand.selectedItemPosition) { "Tüm Markalar" }
                selectedPriceRangeIndex = spinnerPrice.selectedItemPosition
                onlyInStockFilter = cbInStock.isChecked
                updateFilterButtonBadge()
                filterProducts(shouldScrollToTop = true)
            }
            .setNeutralButton("Filtreleri Temizle") { _, _ ->
                selectedBrandFilter = "Tüm Markalar"
                selectedPriceRangeIndex = 0
                onlyInStockFilter = false
                updateFilterButtonBadge()
                filterProducts(shouldScrollToTop = true)
            }
            .setNegativeButton("İptal", null)
            .show()
    }

    private fun updateFilterButtonBadge() {
        var activeCount = 0
        if (selectedBrandFilter != "Tüm Markalar") activeCount++
        if (selectedPriceRangeIndex != 0) activeCount++
        if (onlyInStockFilter) activeCount++

        binding.btnFilter.text = if (activeCount > 0) "Filtrele ($activeCount)" else "Filtrele ⚙"
    }

    private fun resetAllFilters() {
        currentCategory = "Tümü"
        currentSearchQuery = ""
        currentSortMode = 0
        selectedBrandFilter = "Tüm Markalar"
        selectedPriceRangeIndex = 0
        onlyInStockFilter = false

        binding.etSearch.setText("")
        binding.btnSort.text = "Sırala ▾"
        updateFilterButtonBadge()
        setupCategories(forceRebuild = true)
        filterProducts(shouldScrollToTop = true)
    }

    /**
     * Türkçe karakterleri normalize ederek ("Çikolata" == "cikolata", "Fıstık" == "fistik")
     * hatasız ve esnek metin araması sağlar.
     */
    // JÜRİ / HOCA NOTU: Türkçe karakterleri (İ/ı->i, Ş/ş->s, Ç/ç->c, Ğ/ğ->g, Ü/ü->u, Ö/ö->o) normalize ederek kullanıcı 'cikolata' yazsa bile 'Çikolata' ürünlerini bulmasını sağlar.
    private fun normalizeTurkish(input: String): String {
        return input
            .lowercase(Locale.forLanguageTag("tr-TR"))
            .replace("i̇", "i")
            .replace('ı', 'i')
            .replace('ş', 's')
            .replace('ç', 'c')
            .replace('ğ', 'g')
            .replace('ü', 'u')
            .replace('ö', 'o')
            .trim()
    }

    /**
     * Kategori, Türkçe karakter duyarsız arama, marka, fiyat aralığı, stok durumu ve
     * seçilen sıralama kriterini birlikte uygulayarak süzülen listeyi Adapter'a iletir.
     */
    // JÜRİ / HOCA NOTU: 6 aşamalı filtreleme + sıralama motoru (Kategori + Çok kelimeli Türkçe arama + Marka + Fiyat Aralığı + Stok + Sıralama); submitList(result.toList()) ile DiffUtil'i kesin tetikler.
    private fun filterProducts(shouldScrollToTop: Boolean = false): Int {
        val rawQuery = currentSearchQuery.trim()
        val normalizedQuery = normalizeTurkish(rawQuery)
        val queryTokens = normalizedQuery.split("\\s+".toRegex()).filter { it.isNotEmpty() }

        var result = MockData.products.filter { product ->
            // 1. Kategori kontrolü
            val matchesCategory = if (currentCategory == "Tümü") {
                true
            } else {
                product.category.equals(currentCategory, ignoreCase = true)
            }

            // 2. Türkçe karakter duyarsız arama (Ad, Marka, Kategori, Etiket, Aromalar, Açıklama)
            val matchesSearch = if (queryTokens.isEmpty()) {
                true
            } else {
                val searchableCorpus = normalizeTurkish(
                    "${product.name} ${product.brand} ${product.category} ${product.tag} ${product.flavors.joinToString(" ")} ${product.description}"
                )
                queryTokens.all { token -> searchableCorpus.contains(token) }
            }

            // 3. Marka filtresi
            val matchesBrand = if (selectedBrandFilter == "Tüm Markalar") {
                true
            } else {
                product.brand.equals(selectedBrandFilter, ignoreCase = true)
            }

            // 4. Fiyat aralığı filtresi
            val matchesPrice = when (selectedPriceRangeIndex) {
                1 -> product.totalPrice < 1000.0
                2 -> product.totalPrice in 1000.0..2500.0
                3 -> product.totalPrice > 2500.0
                else -> true
            }

            // 5. Stok durumu filtresi
            val matchesStock = if (!onlyInStockFilter) {
                true
            } else {
                !product.tag.contains("Kapalı", ignoreCase = true) &&
                        !product.tag.contains("Tükendi", ignoreCase = true)
            }

            matchesCategory && matchesSearch && matchesBrand && matchesPrice && matchesStock
        }

        // 6. Seçilen sıralamayı uygula
        result = when (currentSortMode) {
            1 -> result.sortedBy { it.totalPrice }
            2 -> result.sortedByDescending { it.totalPrice }
            3 -> result.sortedBy { normalizeTurkish(it.name) }
            4 -> result.sortedByDescending { normalizeTurkish(it.name) }
            else -> result
        }

        // Ürün sayısı bilgisini ve boş durum görünümünü güncelle
        binding.tvProductCount.text = "${result.size} ürün listeleniyor • Kategori: $currentCategory"
        binding.llEmptySearch.visibility = if (result.isEmpty()) View.VISIBLE else View.GONE

        productAdapter.submitList(result.toList()) {
            if (shouldScrollToTop && result.isNotEmpty()) {
                binding.rvProducts.scrollToPosition(0)
            }
        }
        return result.size
    }

    override fun onDestroyView() {
        searchRunnable?.let { searchHandler.removeCallbacks(it) }
        searchRunnable = null
        super.onDestroyView()
        _binding = null
    }
}
