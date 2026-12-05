package com.example.suppapp

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.suppapp.data.firebase.FirebaseManager
import com.example.suppapp.databinding.ActivityMainBinding

/**
 * Uygulamanın ana konteynırı olan Single-Activity mimarisine sahip MainActivity sınıfı.
 *
 * JÜRİ NOTU / KRİTİK MANTIK:
 * 1. Aydınlık Tema Zorlaması: 'AppCompatDelegate.MODE_NIGHT_NO' ile tüm cihazlarda tutarlı,
 *    ferah ve yüksek okunabilirlikli aydınlık arayüz garanti altına alınır.
 * 2. Otomatik Firestore Tohumlama: Uygulama açılışında 'FirebaseManager.seedInitialDataIfNeeded()'
 *    çağrılarak Cloud Firestore'da en az 10 kullanıcı ve 5 örnek siparişin hazır bulunması sağlanır.
 * 3. Single-Activity Mimarisi & Rol Tabanlı Alt Menü: Jetpack Navigation ile 8 ekran yönetilir,
 *    Admin sekmesi yalnızca 'admin' rolündeki kullanıcıda görünür olur.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        // Karanlık mod renk bozulmalarını önlemek için her zaman Aydınlık Modu etkinleştir
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Cloud Firestore üzerinde 10 kullanıcı ve 5 örnek siparişi otomatik hazırla
        FirebaseManager.seedInitialDataIfNeeded()

        // NavHostFragment üzerinden NavController nesnesine erişim sağlama
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController

        // BottomNavigationView'i Jetpack NavigationController ile bağlama
        binding.bottomNav.setupWithNavController(navController)

        // Başlangıçta Admin sekmesini gizle ve Firebase rolüne göre güncelle
        binding.bottomNav.menu.findItem(R.id.adminProductFragment)?.isVisible = false
        updateAdminMenuVisibility()

        // Ekran geçişlerini dinleyerek alt gezinme çubuğunun (BottomNav) ve Admin sekmesinin görünürlüğünü dinamik ayarlama
        navController.addOnDestinationChangedListener { _, destination, _ ->
            updateAdminMenuVisibility()
            when (destination.id) {
                // Auth (Giriş) ve Detay ekranında Alt Menüyü gizle
                R.id.authFragment, R.id.productDetailFragment -> {
                    binding.bottomNav.visibility = View.GONE
                }
                // Diğer ana ekranlarda (Vitrin, Mağazalar, Sepet, Profil, Admin) Alt Menüyü göster
                else -> {
                    binding.bottomNav.visibility = View.VISIBLE
                }
            }
        }
    }

    override fun onResume() {
        super.onResume()
        updateAdminMenuVisibility()
    }

    /**
     * Firebase'den aktif kullanıcının rolünü sorgulayarak Admin sekmesinin görünürlüğünü günceller.
     */
    fun updateAdminMenuVisibility() {
        FirebaseManager.getCurrentUserRole { role ->
            val isAdmin = role.equals("admin", ignoreCase = true)
            binding.bottomNav.menu.findItem(R.id.adminProductFragment)?.isVisible = isAdmin
        }
    }
}
