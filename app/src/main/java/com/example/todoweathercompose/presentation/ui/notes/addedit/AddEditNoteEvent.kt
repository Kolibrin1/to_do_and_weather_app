package com.example.todoweathercompose.presentation.ui.notes.addedit

sealed class AddEditNoteEvent {
    data class EnteredTitle(val value: String): AddEditNoteEvent()
    data class EnteredContent(val value: String): AddEditNoteEvent()
    data class ChangeColor(val color: Long): AddEditNoteEvent()
    data object SaveNote: AddEditNoteEvent()
}