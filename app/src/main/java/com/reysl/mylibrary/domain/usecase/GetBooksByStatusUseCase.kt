package com.reysl.mylibrary.domain.usecase

import com.reysl.mylibrary.data.repository.BookRepository
import com.reysl.mylibrary.data.model.BookEntity
import kotlinx.coroutines.flow.Flow

class GetBooksByStatusUseCase(private val repository: BookRepository) {
    operator fun invoke(status: String): Flow<List<BookEntity>> = repository.getBooksByStatus(status)
}

