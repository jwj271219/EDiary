package com.example.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Update
import com.example.database.model.DiaryCardEntity
import kotlinx.coroutines.flow.Flow
import androidx.room.Query

@Dao
interface DiaryCardDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertDiaryCard(diaryCard: DiaryCardEntity)

    @Update
    suspend fun updateDiaryCard(diaryCard: DiaryCardEntity)

    @Delete
    suspend fun deleteDiaryCard(diaryCard: DiaryCardEntity)

    @Query("SELECT * FROM diary_card WHERE diary_card_id = :diaryCardId")
    fun getDiaryCard(diaryCardId: Int): Flow<DiaryCardEntity>

    @Query("SELECT * FROM diary_card ORDER BY created_time ASC")
    fun getAllDiaryCard(): Flow<List<DiaryCardEntity>>
}
