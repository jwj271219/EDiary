package com.example.repository

import com.example.database.model.DiaryEntity
import kotlinx.coroutines.flow.Flow

interface DiaryRepository {
    suspend fun insertDiary(diary: DiaryEntity)

    suspend fun updateDiary(diary: DiaryEntity)

    suspend fun deleteDiary(diary: DiaryEntity)

    fun getDiary(diaryId: Int): Flow<DiaryEntity>

    fun getAllDiary(): Flow<List<DiaryEntity>>
}