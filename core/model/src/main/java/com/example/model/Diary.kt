package com.example.model

data class Diary(
    val diaryId: Int,
    val date: String,
    val satisfaction: Int,
    val diaryCard: List<DiaryCard> = emptyList(),
)
