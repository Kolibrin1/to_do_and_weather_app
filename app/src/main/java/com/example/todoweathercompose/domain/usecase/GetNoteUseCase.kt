package com.example.todoweathercompose.domain.usecase

import com.example.todoweathercompose.domain.model.Note
import com.example.todoweathercompose.domain.repository.NoteRepository
import javax.inject.Inject

class GetNoteUseCase @Inject constructor(
    private val repository: NoteRepository
) {
    suspend operator fun invoke(id: Int): Note? {
        return repository.getNoteById(id)
    }
}