package com.kashtakala.app.data.db.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "favourites")
data class FavouriteEntity(
    @PrimaryKey val furnitureId: Int,
    val addedAt: Long = System.currentTimeMillis()
)
