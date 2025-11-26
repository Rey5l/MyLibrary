package com.reysl.mylibrary.domain.usecase

import com.reysl.mylibrary.data.repository.NoteRepository
import com.reysl.mylibrary.data.model.NoteEntity
import kotlinx.coroutines.flow.Flow

class GetNotesByBookIdUseCase(private val repository: NoteRepository) {
    operator fun invoke(bookId: Long): Flow<List<NoteEntity>> = repository.getNotesByBookId(bookId)
}

