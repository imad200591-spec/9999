package com.qalam.ai.data.repository

import com.qalam.ai.data.local.dao.ChapterDao
import com.qalam.ai.data.local.entities.ChapterEntity
import com.qalam.ai.domain.models.Chapter
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

interface ChapterRepository {
    suspend fun saveChapter(novelId: String, title: String?, content: String?)
    fun getChaptersForNovel(novelId: String): Flow<List<Chapter>>
}

@Singleton
class ChapterRepositoryImpl @Inject constructor(
    private val dao: ChapterDao
) : ChapterRepository {
    override suspend fun saveChapter(novelId: String, title: String?, content: String?) {
        val id = UUID.randomUUID().toString()
        val entity = ChapterEntity(id = id, novelId = novelId, title = title, content = content, position = 0)
        dao.insert(entity)
    }

    override fun getChaptersForNovel(novelId: String): Flow<List<Chapter>> =
        dao.getByNovel(novelId).map { list -> list.map { Chapter(it.id, it.title ?: "", it.content ?: "", it.position) } }
}
