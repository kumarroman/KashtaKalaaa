package com.kashtakala.app.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.viewModelScope
import com.kashtakala.app.data.db.AppDatabase
import com.kashtakala.app.data.db.entities.QuoteEntity
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class QuoteCalculation(
    val materialTotal: Double,
    val labourTotal: Double,
    val grandTotal: Double
)

class QuoteViewModel(application: Application) : AndroidViewModel(application) {
    private val quoteDao = AppDatabase.getDatabase(application).quoteDao()
    val allQuotes: LiveData<List<QuoteEntity>> = quoteDao.getAllQuotes()

    private val _saveSuccess = MutableLiveData(false)
    val saveSuccess: LiveData<Boolean> = _saveSuccess

    private val _isSaving = MutableLiveData(false)
    val isSaving: LiveData<Boolean> = _isSaving

    fun calculateQuote(materialQty: Double, materialCostPerSqFt: Double, labourRatePerDay: Double, numberOfDays: Int): QuoteCalculation {
        val materialTotal = materialQty * materialCostPerSqFt
        val labourTotal = labourRatePerDay * numberOfDays
        return QuoteCalculation(materialTotal, labourTotal, materialTotal + labourTotal)
    }

    fun validateQuoteForm(customerName: String, materialQty: String, materialCost: String, labourRate: String, days: String): String? {
        val parsedMaterialQty = materialQty.toDoubleOrNull()
        val parsedMaterialCost = materialCost.toDoubleOrNull()
        val parsedLabourRate = labourRate.toDoubleOrNull()
        val parsedDays = days.toIntOrNull()
        if (customerName.isBlank()) return "Customer name is required"
        if (parsedMaterialQty == null || parsedMaterialQty <= 0.0) return "Enter valid material quantity"
        if (parsedMaterialCost == null || parsedMaterialCost <= 0.0) return "Enter valid material cost per sq ft"
        if (parsedLabourRate == null || parsedLabourRate <= 0.0) return "Enter valid labour rate"
        if (parsedDays == null || parsedDays < 1) return "Enter valid number of days"
        return null
    }

    fun saveQuote(customerName: String, furnitureType: String, woodType: String, estimatedSqFt: Double, materialCost: Double, labourCost: Double) {
        if (_isSaving.value == true) return
        _isSaving.value = true
        viewModelScope.launch {
            try {
                val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())
                quoteDao.saveQuote(
                    QuoteEntity(
                        customerName = customerName,
                        furnitureType = furnitureType.ifBlank { "Custom Furniture" },
                        woodType = woodType,
                        estimatedSqFt = estimatedSqFt,
                        materialCost = materialCost,
                        labourCost = labourCost,
                        totalCost = materialCost + labourCost,
                        dateString = dateFormat.format(Date())
                    )
                )
                _saveSuccess.postValue(true)
            } catch (_: Exception) {
            } finally {
                _isSaving.postValue(false)
            }
        }
    }

    fun deleteQuote(quote: QuoteEntity) {
        viewModelScope.launch { runCatching { quoteDao.deleteQuote(quote) } }
    }

    fun consumeSaveSuccess() {
        _saveSuccess.value = false
    }
}
