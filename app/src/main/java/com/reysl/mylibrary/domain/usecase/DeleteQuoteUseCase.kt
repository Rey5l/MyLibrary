package com.reysl.mylibrary.domain.usecase

import com.reysl.mylibrary.data.repository.QuoteRepository
import com.reysl.mylibrary.data.model.QuoteEntity

class DeleteQuoteUseCase(private val repository: QuoteRepository) {
    suspend operator fun invoke(quote: QuoteEntity) = repository.deleteQuote(quote)
}

