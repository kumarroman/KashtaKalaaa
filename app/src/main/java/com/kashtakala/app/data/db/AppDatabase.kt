package com.kashtakala.app.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.kashtakala.app.data.db.dao.FavouriteDao
import com.kashtakala.app.data.db.dao.PortfolioDao
import com.kashtakala.app.data.db.dao.QuoteDao
import com.kashtakala.app.data.db.entities.FavouriteEntity
import com.kashtakala.app.data.db.entities.PortfolioEntity
import com.kashtakala.app.data.db.entities.QuoteEntity

@Database(
    entities = [FavouriteEntity::class, QuoteEntity::class, PortfolioEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favouriteDao(): FavouriteDao
    abstract fun quoteDao(): QuoteDao
    abstract fun portfolioDao(): PortfolioDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "kashta_kala_database"
                ).build().also { INSTANCE = it }
            }
        }
    }
}
