package com.reysl.mylibrary.domain.usecase

import com.reysl.mylibrary.data.repository.BookRepository
import com.reysl.mylibrary.data.model.BookEntity
import kotlinx.coroutines.flow.Flow

class SearchBooksUseCase(private val repository: BookRepository) {
    operator fun invoke(query: String): Flow<List<BookEntity>> = repository.searchBooks(query)
}

