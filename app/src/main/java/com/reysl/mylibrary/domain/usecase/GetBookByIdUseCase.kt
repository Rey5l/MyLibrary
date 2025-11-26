package com.reysl.mylibrary.domain.usecase

import com.reysl.mylibrary.data.repository.BookRepository
import com.reysl.mylibrary.data.model.BookEntity

class GetBookByIdUseCase(private val repository: BookRepository) {
    suspend operator fun invoke(id: Long): BookEntity? = repository.getBookById(id)
}

