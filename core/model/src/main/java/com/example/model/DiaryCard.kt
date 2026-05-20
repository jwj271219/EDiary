package com.example.model

data class DiaryCard(
    val diaryCardId: Int,
    val createdTime: String,
    val updatedTime: String,
    val emotionName: String,
    val content: String?,
    val synced: Boolean,
)
