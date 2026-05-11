package com.kashtakala.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.kashtakala.app.data.db.AppDatabase
import com.kashtakala.app.data.db.entities.PortfolioEntity
import kotlinx.coroutines.launch

class PortfolioViewModel(application: Application) : AndroidViewModel(application) {
    private val portfolioDao = AppDatabase.getDatabase(application).portfolioDao()
    val allPhotos: LiveData<List<PortfolioEntity>> = portfolioDao.getAllPhotos()

    fun addPhoto(uriString: String) {
        if (uriString.isBlank()) return
        viewModelScope.launch {
            runCatching {
                portfolioDao.addPhoto(PortfolioEntity(photoUri = uriString))
            }
        }
    }

    fun deletePhoto(photo: PortfolioEntity) {
        viewModelScope.launch { runCatching { portfolioDao.deletePhoto(photo) } }
    }
}
