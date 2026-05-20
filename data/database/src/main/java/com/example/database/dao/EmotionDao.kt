package com.example.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.database.model.EmotionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface EmotionDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertEmotion(emotion: EmotionEntity)

    @Update
    suspend fun updateEmotion(emotion: EmotionEntity)

    @Delete
    suspend fun deleteEmotion(emotion: EmotionEntity)

    @Query("SELECT * FROM emotion WHERE emotion_id = :emotionId")
    fun getEmotion(emotionId: Int): Flow<EmotionEntity>

    @Query("SELECT * FROM emotion ORDER BY name ASC")
    fun getAllEmotion(): Flow<List<EmotionEntity>>
}