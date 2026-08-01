package com.qalam.ai.di

import android.content.Context
import androidx.room.Room
import com.qalam.ai.data.local.AppDatabase
import com.qalam.ai.data.local.dao.NovelDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import dagger.hilt.android.qualifiers.ApplicationContext

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext ctx: Context): AppDatabase {
        // For production: integrate SQLCipher here for DB encryption.
        return Room.databaseBuilder(ctx, AppDatabase::class.java, "qalam.db").build()
    }

    @Provides
    fun provideNovelDao(db: AppDatabase): NovelDao = db.novelDao()
}
