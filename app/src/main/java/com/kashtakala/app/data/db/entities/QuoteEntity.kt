package com.kashtakala.app.data.db.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quotes")
data class QuoteEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val customerName: String,
    val materialCost: Double,
    val labourCost: Double,
    val totalCost: Double,
    val furnitureType: String,
    val woodType: String,
    val estimatedSqFt: Double,
    val createdAt: Long = System.currentTimeMillis(),
    val dateString: String
)
