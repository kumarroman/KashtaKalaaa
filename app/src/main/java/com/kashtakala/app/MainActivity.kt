package com.kashtakala.app

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.kashtakala.app.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    var pendingFurnitureType: String? = null
        private set
    var pendingMaterialQuantity: Double? = null
        private set
    var pendingWoodType: String? = null
        private set
    var pendingQuoteFurnitureType: String? = null
        private set

    private val navController by lazy {
        val host = supportFragmentManager.findFragmentById(R.id.navHostFragment) as NavHostFragment
        host.navController
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        binding.bottomNavigation.setupWithNavController(navController)
        handleIntent(intent)
    }

    override fun onNewIntent(intent: Intent) {
        super.onNewIntent(intent)
        setIntent(intent)
        handleIntent(intent)
    }

    fun openEstimator(furnitureType: String) {
        pendingFurnitureType = furnitureType
        navController.navigate(R.id.nav_estimator)
    }

    fun openQuote(totalMaterial: Double, woodType: String, furnitureType: String) {
        pendingMaterialQuantity = totalMaterial
        pendingWoodType = woodType
        pendingQuoteFurnitureType = furnitureType
        navController.navigate(R.id.nav_quote)
    }

    fun consumePendingFurnitureType(): String? = pendingFurnitureType.also { pendingFurnitureType = null }

    fun consumePendingQuoteValues(): Triple<Double?, String?, String?> {
        val values = Triple(pendingMaterialQuantity, pendingWoodType, pendingQuoteFurnitureType)
        pendingMaterialQuantity = null
        pendingWoodType = null
        pendingQuoteFurnitureType = null
        return values
    }

    private fun handleIntent(intent: Intent?) {
        val targetTab = intent?.getStringExtra(EXTRA_TARGET_TAB) ?: return
        pendingFurnitureType = intent.getStringExtra(EXTRA_FURNITURE_TYPE)
        pendingQuoteFurnitureType = pendingFurnitureType
        pendingMaterialQuantity = intent.getDoubleExtra(EXTRA_MATERIAL_QTY, Double.NaN).takeUnless { it.isNaN() }
        pendingWoodType = intent.getStringExtra(EXTRA_WOOD_TYPE)
        when (targetTab) {
            TAB_ESTIMATOR -> navController.navigate(R.id.nav_estimator)
            TAB_QUOTE -> navController.navigate(R.id.nav_quote)
        }
    }

    companion object {
        const val EXTRA_TARGET_TAB = "target_tab"
        const val EXTRA_FURNITURE_TYPE = "furniture_type"
        const val EXTRA_MATERIAL_QTY = "material_qty"
        const val EXTRA_WOOD_TYPE = "wood_type"
        const val TAB_ESTIMATOR = "estimator"
        const val TAB_QUOTE = "quote"
    }
}
