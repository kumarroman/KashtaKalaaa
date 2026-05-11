package com.kashtakala.app.data.db.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.kashtakala.app.data.db.entities.FavouriteEntity

@Dao
interface FavouriteDao {
    @Query("SELECT * FROM favourites")
    fun getAllFavourites(): LiveData<List<FavouriteEntity>>

    @Query("SELECT furnitureId FROM favourites")
    suspend fun getAllFavouriteIds(): List<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavourite(favourite: FavouriteEntity)

    @Query("DELETE FROM favourites WHERE furnitureId = :id")
    suspend fun removeFavourite(id: Int)

    @Query("SELECT COUNT(*) FROM favourites WHERE furnitureId = :id")
    suspend fun isFavourite(id: Int): Int
}
