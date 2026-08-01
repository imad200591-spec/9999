package com.qalam.ai.data.repository

import com.qalam.ai.data.local.dao.NovelDao
import com.qalam.ai.data.local.entities.NovelEntity
import com.qalam.ai.domain.models.Novel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.*
import javax.inject.Inject
import javax.inject.Singleton

interface NovelRepository {
    fun getAll(): Flow<List<Novel>>
    suspend fun create(title: String)
}

@Singleton
class NovelRepositoryImpl @Inject constructor(
    private val dao: NovelDao
) : NovelRepository {
    override fun getAll(): Flow<List<Novel>> =
        dao.getAll().map { list ->
            list.map { Novel(it.id, it.title, it.description, 0) }
        }

    override suspend fun create(title: String) {
        val id = UUID.randomUUID().toString()
        dao.insert(NovelEntity(id, title, null))
    }
}
