package com.example.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.database.model.DiaryCardEntity
import com.example.database.model.DiaryEntity
import com.example.database.model.EmotionEntity
import com.example.database.model.SummaryEntity
import com.example.database.dao.DiaryCardDao
import com.example.database.dao.DiaryDao
import com.example.database.dao.EmotionDao
import com.example.database.dao.SummaryDao
import android.content.Context
import androidx.room.Room



@Database(
    entities = [
        DiaryEntity::class,
        EmotionEntity::class,
        DiaryCardEntity::class,
        SummaryEntity::class,
    ],
    version = 1,
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun diaryDao(): DiaryDao
    abstract fun emotionDao(): EmotionDao
    abstract fun diaryCardDao(): DiaryCardDao
    abstract fun summaryDao(): SummaryDao
    companion object{
        @Volatile
        private var instance: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return instance ?: synchronized(this) {
                Room.databaseBuilder(context, AppDatabase::class.java, "app_database")
                    .build()
                    .also { instance = it }
            }
        }
    }
}