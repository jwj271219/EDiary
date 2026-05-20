package com.example.model

data class Summary(
    val summaryId: Int,
    val createdTime: String,
    val startDate: String,
    val endDate: String,
    val result: String,
    val synced: Boolean
)
