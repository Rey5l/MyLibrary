package com.reysl.mylibrary.domain.usecase

import com.reysl.mylibrary.data.repository.QuoteRepository
import com.reysl.mylibrary.data.model.QuoteEntity
import kotlinx.coroutines.flow.Flow

class GetQuotesByBookIdUseCase(private val repository: QuoteRepository) {
    operator fun invoke(bookId: Long): Flow<List<QuoteEntity>> = repository.getQuotesByBookId(bookId)
}

