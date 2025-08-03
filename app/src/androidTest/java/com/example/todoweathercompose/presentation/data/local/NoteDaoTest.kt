package com.example.todoweathercompose.presentation.data.local

import androidx.room.Room
import androidx.test.core.app.ApplicationProvider
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.todoweathercompose.data.local.AppDatabase
import com.example.todoweathercompose.data.local.NoteDao
import com.example.todoweathercompose.domain.model.Note
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.runBlocking
import org.junit.After
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class NoteDaoTest {

    private lateinit var database: AppDatabase
    private lateinit var dao: NoteDao

    @Before
    fun setup() {
        database = Room.inMemoryDatabaseBuilder(
            ApplicationProvider.getApplicationContext(),
            AppDatabase::class.java
        ).build()
        dao = database.noteDao()
    }

    @After
    fun teardown() {
        database.close()
    }

    @Test
    fun insertAndGetNote() = runBlocking {
        val note = Note(title = "Test", content = "Content", timestamp = 0, color = 0)
        dao.insertNote(note)
        val loaded = dao.getNoteById(note.id!!)
        assertEquals(note.title, loaded?.title)
    }

    @Test
    fun getAllNotes() = runBlocking {
        val note1 = Note(title = "A", content = "", timestamp = 0, color = 0)
        val note2 = Note(title = "B", content = "", timestamp = 1, color = 0)
        dao.insertNote(note1)
        dao.insertNote(note2)
        val notes = dao.getNotes().first()
        assertEquals(2, notes.size)
    }
}