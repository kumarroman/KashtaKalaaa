package com.kashtakala.app.data.db.dao

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import com.kashtakala.app.data.db.entities.QuoteEntity

@Dao
interface QuoteDao {
    @Query("SELECT * FROM quotes ORDER BY createdAt DESC")
    fun getAllQuotes(): LiveData<List<QuoteEntity>>

    @Insert
    suspend fun saveQuote(quote: QuoteEntity): Long

    @Delete
    suspend fun deleteQuote(quote: QuoteEntity)
}
