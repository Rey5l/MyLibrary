package com.reysl.mylibrary.data.repository

import com.reysl.mylibrary.data.local.QuoteDao
import com.reysl.mylibrary.data.model.QuoteEntity
import kotlinx.coroutines.flow.Flow

class QuoteRepository(private val quoteDao: QuoteDao) {
    fun getQuotesByBookId(bookId: Long): Flow<List<QuoteEntity>> = quoteDao.getQuotesByBookId(bookId)
    
    suspend fun getQuoteById(id: Long): QuoteEntity? = quoteDao.getQuoteById(id)
    
    suspend fun insertQuote(quote: QuoteEntity): Long = quoteDao.insertQuote(quote)
    
    suspend fun updateQuote(quote: QuoteEntity) = quoteDao.updateQuote(quote)
    
    suspend fun deleteQuote(quote: QuoteEntity) = quoteDao.deleteQuote(quote)
}

