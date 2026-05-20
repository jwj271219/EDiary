package com.example.database.dao

import androidx.room.Dao
import androidx.room.Insert
import com.example.database.model.DiaryEntity
import androidx.room.OnConflictStrategy
import androidx.room.Update
import androidx.room.Delete
import androidx.room.Query
import kotlinx.coroutines.flow.Flow


@Dao
interface DiaryDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertDiary(diary: DiaryEntity)

    @Update
    suspend fun updateDiary(diary: DiaryEntity)

    @Delete
    suspend fun deleteDiary(diary: DiaryEntity)

    @Query("SELECT * FROM diary WHERE diary_id = :diaryId")
    fun getDiary(diaryId: Int): Flow<DiaryEntity>

    @Query("SELECT * FROM diary ORDER BY date DESC")
    fun getAllDiary(): Flow<List<DiaryEntity>>
}