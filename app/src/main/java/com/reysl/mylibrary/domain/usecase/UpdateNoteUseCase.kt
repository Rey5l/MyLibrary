package com.reysl.mylibrary.domain.usecase

import com.reysl.mylibrary.data.repository.NoteRepository
import com.reysl.mylibrary.data.model.NoteEntity

class UpdateNoteUseCase(private val repository: NoteRepository) {
    suspend operator fun invoke(note: NoteEntity) = repository.updateNote(note)
}

