package com.qalam.ai.data.local.dao

import androidx.room.*
import kotlinx.coroutines.flow.Flow
import com.qalam.ai.data.local.entities.ChapterEntity

@Dao
interface ChapterDao {
    @Query("SELECT * FROM chapters WHERE novelId = :novelId ORDER BY position ASC")
    fun getByNovel(novelId: String): Flow<List<ChapterEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(chapter: ChapterEntity)

    @Update
    suspend fun update(chapter: ChapterEntity)

    @Delete
    suspend fun delete(chapter: ChapterEntity)
}
