package com.example.model

data class Emotion(
    val emotionId: Int,
    val isActive: Boolean,
    val name: String,
    val category: EmotionCategory,
    val image: Int,
    val synced: Boolean,
)
