package com.reysl.mylibrary.domain.usecase

import com.reysl.mylibrary.data.repository.NoteRepository
import com.reysl.mylibrary.data.model.NoteEntity

class InsertNoteUseCase(private val repository: NoteRepository) {
    suspend operator fun invoke(note: NoteEntity): Long = repository.insertNote(note)
}

