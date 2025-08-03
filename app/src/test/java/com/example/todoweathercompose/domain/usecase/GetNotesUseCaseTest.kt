package com.example.todoweathercompose.domain.usecase

import com.example.todoweathercompose.domain.model.Note
import com.example.todoweathercompose.domain.repository.NoteRepository
import com.example.todoweathercompose.domain.util.NoteOrder
import com.example.todoweathercompose.domain.util.OrderType
import io.mockk.every
import io.mockk.mockk
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

class GetNotesUseCaseTest {

    private lateinit var repository: NoteRepository
    private lateinit var useCase: GetNotesUseCase

    @Before
    fun setUp() {
        repository = mockk()
        useCase = GetNotesUseCase(repository)
    }

    @Test
    fun `get notes sorted by title ascending`() = runBlocking {
        val notes = listOf(
            Note(title = "B", content = "", timestamp = 0, color = 0),
            Note(title = "A", content = "", timestamp = 0, color = 0)
        )
        every { repository.getNotes() } returns flowOf(notes)

        val result = useCase(NoteOrder.Title(OrderType.Ascending))
        result.collect { sortedNotes ->
            assertEquals("A", sortedNotes[0].title)
            assertEquals("B", sortedNotes[1].title)
        }
    }

    @Test
    fun `get notes sorted by date descending`() = runBlocking {
        val notes = listOf(
            Note(title = "", content = "", timestamp = 100, color = 0),
            Note(title = "", content = "", timestamp = 200, color = 0)
        )
        every { repository.getNotes() } returns flowOf(notes)

        val result = useCase(NoteOrder.Date(OrderType.Descending))
        result.collect { sortedNotes ->
            assertEquals(200, sortedNotes[0].timestamp)
            assertEquals(100, sortedNotes[1].timestamp)
        }
    }
}