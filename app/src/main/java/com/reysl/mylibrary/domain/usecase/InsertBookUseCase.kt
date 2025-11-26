package com.reysl.mylibrary.domain.usecase

import com.reysl.mylibrary.data.repository.BookRepository
import com.reysl.mylibrary.data.model.BookEntity

class InsertBookUseCase(private val repository: BookRepository) {
    suspend operator fun invoke(book: BookEntity): Long = repository.insertBook(book)
}

