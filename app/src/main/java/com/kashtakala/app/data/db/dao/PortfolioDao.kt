package com.kashtakala.app.data.db.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.kashtakala.app.data.db.entities.PortfolioEntity

@Dao
interface PortfolioDao {
    @Query("SELECT * FROM portfolio ORDER BY addedAt DESC")
    fun getAllPhotos(): LiveData<List<PortfolioEntity>>

    @Insert
    suspend fun addPhoto(photo: PortfolioEntity): Long

    @Delete
    suspend fun deletePhoto(photo: PortfolioEntity)
}
