package com.example.todoweathercompose.presentation.ui.notes

import com.example.todoweathercompose.domain.model.Note
import com.example.todoweathercompose.domain.usecase.DeleteNoteUseCase
import com.example.todoweathercompose.domain.usecase.GetNotesUseCase
import com.example.todoweathercompose.domain.usecase.InsertNoteUseCase
import com.example.todoweathercompose.domain.util.NoteOrder
import com.example.todoweathercompose.domain.util.OrderType
import org.mockito.kotlin.any
import org.mockito.kotlin.doReturn
import org.mockito.kotlin.mock
import org.mockito.kotlin.verify
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class NotesViewModelTest {

    private lateinit var getNotesUseCase: GetNotesUseCase
    private lateinit var deleteNoteUseCase: DeleteNoteUseCase
    private lateinit var insertNoteUseCase: InsertNoteUseCase
    private lateinit var viewModel: NotesViewModel

    @Before
    fun setUp() {
        getNotesUseCase = mock {
            on { invoke(any()) } doReturn flowOf(emptyList())
        }
        deleteNoteUseCase = mock {
            onBlocking { invoke(any()) } doReturn Unit
        }
        insertNoteUseCase = mock {
            onBlocking { invoke(any()) } doReturn Unit
        }
        viewModel = NotesViewModel(getNotesUseCase, deleteNoteUseCase, insertNoteUseCase)
    }

    @Test
    fun `initial state loads notes`() = runTest {
        val notes = listOf(Note(id = 1, title = "Test", content = "", timestamp = 0, color = 0))
        getNotesUseCase = mock {
            on { invoke(NoteOrder.Date(OrderType.Descending)) } doReturn flowOf(notes)
        }
        viewModel = NotesViewModel(getNotesUseCase, deleteNoteUseCase, insertNoteUseCase)
        viewModel.getNotes(NoteOrder.Date(OrderType.Descending))

        assertEquals(notes, viewModel.state.value.notes)
    }

    @Test
    fun `delete note updates state`() = runTest {
        val note = Note(id = 1, title = "Test", content = "", timestamp = 0, color = 0)
        getNotesUseCase = mock {
            on { invoke(any()) } doReturn flowOf(emptyList())
        }
        viewModel = NotesViewModel(getNotesUseCase, deleteNoteUseCase, insertNoteUseCase)
        viewModel.onEvent(NotesEvent.DeleteNote(note))

        assertEquals(emptyList<Note>(), viewModel.state.value.notes)
        verify(deleteNoteUseCase).invoke(note)
    }
}