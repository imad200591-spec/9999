package com.qalam.ai.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.qalam.ai.data.local.dao.NovelDao
import com.qalam.ai.data.local.entities.NovelEntity

@Database(entities = [NovelEntity::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun novelDao(): NovelDao
}
