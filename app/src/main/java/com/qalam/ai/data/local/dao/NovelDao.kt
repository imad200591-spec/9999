package com.qalam.ai.data.local.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.qalam.ai.data.local.entities.NovelEntity

@Dao
interface NovelDao {
    @Query("SELECT * FROM novels")
    fun getAll(): Flow<List<NovelEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(novel: NovelEntity)

    @Delete
    suspend fun delete(novel: NovelEntity)
}
