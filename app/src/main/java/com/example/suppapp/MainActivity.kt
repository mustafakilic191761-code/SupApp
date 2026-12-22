package com.example.suppapp

import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.suppapp.data.firebase.FirebaseManager
import com.example.suppapp.databinding.ActivityMainBinding

// Tek Activity mimarisi ve alt menü yönetimi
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

    // Admin sekmesinin görünürlüğünü kullanıcı rolüne göre günceller
    fun updateAdminMenuVisibility() {
        FirebaseManager.getCurrentUserRole { role ->
            val isAdmin = role.equals("admin", ignoreCase = true)
            binding.bottomNav.menu.findItem(R.id.adminProductFragment)?.isVisible = isAdmin
        }
    }
}
