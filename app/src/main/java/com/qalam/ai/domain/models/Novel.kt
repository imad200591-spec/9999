package com.qalam.ai.domain.models

data class Novel(
    val id: String,
    val title: String,
    val description: String?,
    val chapterCount: Int = 0
)
