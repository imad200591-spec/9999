package com.qalam.ai.di

import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import com.qalam.ai.data.repository.NovelRepository
import com.qalam.ai.data.repository.NovelRepositoryImpl
import com.qalam.ai.data.repository.ChapterRepository
import com.qalam.ai.data.repository.ChapterRepositoryImpl

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds
    @Singleton
    abstract fun bindNovelRepository(impl: NovelRepositoryImpl): NovelRepository

    @Binds
    @Singleton
    abstract fun bindChapterRepository(impl: ChapterRepositoryImpl): ChapterRepository
}
