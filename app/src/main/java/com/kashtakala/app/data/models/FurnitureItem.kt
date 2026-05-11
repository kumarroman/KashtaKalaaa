package com.kashtakala.app.data.models

data class FurnitureItem(
    val id: Int,
    val name: String,
    val category: String,
    val imageResId: Int,
    val description: String,
    val estimatedDays: Int,
    val difficultyLevel: String
)
