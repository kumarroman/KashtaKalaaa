package com.kashtakala.app.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import java.util.Locale

data class EstimationResult(
    val baseArea: Double,
    val volume: Double,
    val wastagePercent: Int,
    val wastageAmount: Double,
    val totalMaterial: Double,
    val woodType: String,
    val unit: String
)

class EstimatorViewModel : ViewModel() {
    private val wastageMap = mapOf(
        "Plywood" to 10,
        "MDF" to 12,
        "Solid Wood" to 15,
        "Teak" to 20
    )

    private val _result = MutableLiveData<EstimationResult?>()
    val result: LiveData<EstimationResult?> = _result

    fun validateInputs(length: String, width: String, height: String): String? {
        val parsedLength = length.toDoubleOrNull()
        val parsedWidth = width.toDoubleOrNull()
        val parsedHeight = height.toDoubleOrNull()
        if (length.isBlank() || width.isBlank() || height.isBlank()) return "Please fill all dimension fields"
        if (parsedLength == null || parsedLength <= 0) return "Length must be a positive number"
        if (parsedWidth == null || parsedWidth <= 0) return "Width must be a positive number"
        if (parsedHeight == null || parsedHeight <= 0) return "Height must be a positive number"
        if (parsedLength > 50 || parsedWidth > 50) return "Dimensions seem too large. Please check values."
        return null
    }

    fun calculate(lengthFt: Double, widthFt: Double, heightFt: Double, woodType: String): EstimationResult {
        val baseArea = lengthFt * widthFt
        val volume = lengthFt * widthFt * heightFt
        val wastagePercent = wastageMap[woodType] ?: 10
        val wastageAmount = baseArea * (wastagePercent / 100.0)
        val totalMaterial = baseArea + wastageAmount
        return EstimationResult(
            baseArea = baseArea.round2(),
            volume = volume.round2(),
            wastagePercent = wastagePercent,
            wastageAmount = wastageAmount.round2(),
            totalMaterial = totalMaterial.round2(),
            woodType = woodType,
            unit = "sq ft"
        ).also { _result.value = it }
    }

    fun wastageFor(woodType: String): Int = wastageMap[woodType] ?: 10

    private fun Double.round2(): Double = String.format(Locale.US, "%.2f", this).toDouble()
}
