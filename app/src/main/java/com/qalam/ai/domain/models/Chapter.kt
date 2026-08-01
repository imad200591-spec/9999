package com.qalam.ai.domain.models

data class Chapter(
    val id: String,
    val title: String,
    val content: String,
    val position: Int = 0
)
