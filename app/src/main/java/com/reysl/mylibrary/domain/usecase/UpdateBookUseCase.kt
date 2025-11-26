package com.reysl.mylibrary.domain.usecase

import com.reysl.mylibrary.data.repository.BookRepository
import com.reysl.mylibrary.data.model.BookEntity

class UpdateBookUseCase(private val repository: BookRepository) {
    suspend operator fun invoke(book: BookEntity) = repository.updateBook(book)
}

