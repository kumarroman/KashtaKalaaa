package com.kashtakala.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.map
import androidx.lifecycle.viewModelScope
import com.kashtakala.app.R
import com.kashtakala.app.data.db.AppDatabase
import com.kashtakala.app.data.db.entities.FavouriteEntity
import com.kashtakala.app.data.models.FurnitureItem
import kotlinx.coroutines.launch

class CatalogViewModel(application: Application) : AndroidViewModel(application) {
    private val favouriteDao = AppDatabase.getDatabase(application).favouriteDao()

    val allFurnitureItems = listOf(
        FurnitureItem(1, "Modern L-Shape Sofa", "Sofa", R.drawable.catalog_modern_lshape_sofa, "Contemporary L-shaped sofa with cushioned armrests.", 7, "Intermediate"),
        FurnitureItem(2, "3-Seater Fabric Sofa", "Sofa", R.drawable.catalog_sofa_3seater, "Classic 3-seater with wooden legs.", 5, "Basic"),
        FurnitureItem(3, "King Size Platform Bed", "Bed", R.drawable.catalog_bed_platform, "Low-profile platform bed with a clean headboard.", 6, "Intermediate"),
        FurnitureItem(4, "Single Bed with Storage", "Bed", R.drawable.catalog_bed_storage, "Single bed with pull-out drawer storage.", 4, "Basic"),
        FurnitureItem(5, "Sliding Door Wardrobe", "Cabinet", R.drawable.catalog_wardrobe_sliding, "6-door sliding wardrobe with mirror panels.", 8, "Expert"),
        FurnitureItem(6, "TV Entertainment Unit", "Cabinet", R.drawable.catalog_tv_unit, "Wall-mounted TV unit with open shelves.", 4, "Basic"),
        FurnitureItem(7, "Study Desk with Bookshelf", "Desk", R.drawable.catalog_desk_study, "L-shaped study desk with built-in bookshelf.", 5, "Intermediate"),
        FurnitureItem(8, "Dining Table 6-Seater", "Table", R.drawable.catalog_dining_6seater, "Rectangular dining table with 6 chairs.", 6, "Intermediate"),
        FurnitureItem(9, "Shoe Rack Cabinet", "Cabinet", R.drawable.catalog_shoe_rack, "Tall shoe rack with 8 shelves.", 3, "Basic"),
        FurnitureItem(10, "Dressing Table with Mirror", "Table", R.drawable.catalog_dressing_table, "Vanity dressing table with large mirror.", 4, "Basic"),
        FurnitureItem(11, "Corner Bookshelf", "Cabinet", R.drawable.catalog_bookshelf_corner, "5-tier corner bookshelf for compact rooms.", 3, "Basic"),
        FurnitureItem(12, "Coffee Table Set", "Table", R.drawable.catalog_coffee_table, "Center table with 2 side tables.", 4, "Intermediate")
    )

    val favouriteIds: LiveData<Set<Int>> = favouriteDao.getAllFavourites()
        .map { list -> list.map { it.furnitureId }.toSet() }

    private val selectedCategory = MutableLiveData("All")

    val filteredItems: LiveData<List<FurnitureItem>> = selectedCategory.map { category ->
        if (category == "All") allFurnitureItems else allFurnitureItems.filter { it.category == category }
    }

    fun filterByCategory(category: String) {
        selectedCategory.value = category
    }

    fun toggleFavourite(item: FurnitureItem, addToFavourite: Boolean) {
        viewModelScope.launch {
            runCatching {
                if (addToFavourite) {
                    favouriteDao.addFavourite(FavouriteEntity(item.id))
                } else {
                    favouriteDao.removeFavourite(item.id)
                }
            }
        }
    }
}
