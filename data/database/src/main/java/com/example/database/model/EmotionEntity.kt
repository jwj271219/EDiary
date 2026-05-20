package com.example.database.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo
import com.example.model.Emotion
import com.example.model.EmotionCategory

@Entity(
    tableName = "emotion"
)
data class EmotionEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "emotion_id")
    val emotionId: Int = 0,
    @ColumnInfo(name = "is_active")
    val isActive: Boolean,
    val name: String,
    val category: String,
    val image: Int,
    val synced: Boolean,
)

fun EmotionEntity.asExternalModel() = Emotion(
    emotionId = emotionId,
    isActive = isActive,
    name = name,
    category = EmotionCategory.valueOf(category),
    image = image,
    synced = synced,
)

