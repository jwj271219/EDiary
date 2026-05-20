package com.example.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo
import com.example.model.Diary

@Entity(
    tableName = "diary"
)

data class DiaryEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "diary_id")
    val diaryId: Int = 0,
    val date: String,
    val satisfaction: Int,
)

fun DiaryEntity.asExternalModel() = Diary(
    diaryId = diaryId,
    date = date,
    satisfaction = satisfaction,
)
