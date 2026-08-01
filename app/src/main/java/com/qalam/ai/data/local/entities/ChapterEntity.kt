package com.qalam.ai.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chapters")
data class ChapterEntity(
    @PrimaryKey val id: String,
    val novelId: String,
    val title: String?,
    val content: String?,
    val position: Int = 0,
    val createdAt: Long = System.currentTimeMillis()
)
