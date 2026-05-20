package com.example.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo
import androidx.room.ForeignKey
import com.example.model.DiaryCard

@Entity(
    tableName = "diary_card",
    foreignKeys = [
        ForeignKey(
            entity = DiaryEntity::class,
            parentColumns = ["diary_id"],
            childColumns = ["diary_id"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)

data class DiaryCardEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "diary_card_id")
    val diaryCardId: Int = 0,
    @ColumnInfo(name = "diary_id")
    val diaryId: Int,
    @ColumnInfo(name = "created_time")
    val createdTime: String,
    @ColumnInfo(name = "updated_time")
    val updatedTime: String,
    @ColumnInfo(name = "emotion_name")
    val emotionName: String,
    val synced: Boolean,
    val content: String?,
)

fun DiaryCardEntity.asExternalModel() = DiaryCard(
    diaryCardId = diaryCardId,
    createdTime = createdTime,
    updatedTime = updatedTime,
    emotionName = emotionName,
    synced = synced,
    content = content,
)