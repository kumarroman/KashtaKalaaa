package com.kashtakala.app.ui.catalog

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.kashtakala.app.MainActivity
import com.kashtakala.app.R
import com.kashtakala.app.databinding.ActivityFurnitureDetailBinding
import com.kashtakala.app.viewmodel.CatalogViewModel

class FurnitureDetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFurnitureDetailBinding
    private val viewModel: CatalogViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFurnitureDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        val itemId = intent.getIntExtra(EXTRA_ITEM_ID, -1)
        val item = viewModel.allFurnitureItems.firstOrNull { it.id == itemId }
        if (item == null) {
            finish()
            return
        }
        binding.toolbar.setNavigationOnClickListener { finish() }
        binding.toolbar.title = item.name
        binding.tvName.text = item.name
        binding.tvCategory.text = item.category
        binding.tvDescription.text = item.description
        binding.tvBuildTime.text = getString(R.string.detail_build_time, item.estimatedDays)
        binding.tvDifficulty.text = getString(R.string.detail_difficulty, item.difficultyLevel)
        Glide.with(this)
            .load(item.imageResId)
            .centerCrop()
            .placeholder(R.drawable.placeholder_furniture)
            .error(R.drawable.placeholder_furniture)
            .into(binding.imgFurniture)
        binding.btnEstimate.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                putExtra(MainActivity.EXTRA_TARGET_TAB, MainActivity.TAB_ESTIMATOR)
                putExtra(MainActivity.EXTRA_FURNITURE_TYPE, item.category)
            })
            finish()
        }
    }

    companion object {
        const val EXTRA_ITEM_ID = "item_id"
    }
}
