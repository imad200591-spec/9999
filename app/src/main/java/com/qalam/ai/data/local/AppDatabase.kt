package com.qalam.ai.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.qalam.ai.data.local.dao.NovelDao
import com.qalam.ai.data.local.dao.ChapterDao
import com.qalam.ai.data.local.entities.NovelEntity
import com.qalam.ai.data.local.entities.ChapterEntity

@Database(entities = [NovelEntity::class, ChapterEntity::class], version = 2)
abstract class AppDatabase : RoomDatabase() {
    abstract fun novelDao(): NovelDao
    abstract fun chapterDao(): ChapterDao
}
