package com.example.todoweathercompose.presentation.ui.notes

import com.example.todoweathercompose.domain.model.Note
import com.example.todoweathercompose.domain.util.NoteOrder
import com.example.todoweathercompose.domain.util.OrderType

data class NotesState(
    val notes: List<Note> = emptyList(),
    val noteOrder: NoteOrder = NoteOrder.Date(OrderType.Descending),
    val isOrderSectionVisible: Boolean = false
)