package com.qalam.ai.data.local

import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import androidx.room.Room
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking

@RunWith(AndroidJUnit4::class)
class ChapterDaoInstrumentedTest {
    private lateinit var db: AppDatabase

    @Before
    fun createDb() {
        val ctx = ApplicationProvider.getApplicationContext<android.content.Context>()
        db = Room.inMemoryDatabaseBuilder(ctx, AppDatabase::class.java).build()
    }

    @After
    fun closeDb() {
        db.close()
    }

    @Test
    fun insertAndReadChapter() = runBlocking {
        val chapter = com.qalam.ai.data.local.entities.ChapterEntity(
            id = "c1",
            novelId = "n1",
            title = "Title",
            content = "Content",
            position = 1,
            createdAt = System.currentTimeMillis()
        )
        db.chapterDao().insert(chapter)
        val list = db.chapterDao().getByNovel("n1").first()
        assertEquals(1, list.size)
        assertEquals("Title", list[0].title)
    }
}
