package com.reysl.mylibrary.data.repository

import com.reysl.mylibrary.data.local.BookDao
import com.reysl.mylibrary.data.local.BookDao.GenreCount
import com.reysl.mylibrary.data.model.BookEntity
import kotlinx.coroutines.flow.Flow

class BookRepository(private val bookDao: BookDao) {
    fun getAllBooks(): Flow<List<BookEntity>> = bookDao.getAllBooks()
    
    fun getBooksByStatus(status: String): Flow<List<BookEntity>> = bookDao.getBooksByStatus(status)
    
    fun searchBooks(query: String): Flow<List<BookEntity>> = bookDao.searchBooks(query)
    
    suspend fun getBookById(id: Long): BookEntity? = bookDao.getBookById(id)
    
    suspend fun insertBook(book: BookEntity): Long = bookDao.insertBook(book)
    
    suspend fun updateBook(book: BookEntity) = bookDao.updateBook(book)
    
    suspend fun deleteBook(book: BookEntity) = bookDao.deleteBook(book)
    
    fun getFinishedBooksCount(): Flow<Int> = bookDao.getFinishedBooksCount()
    
    fun getTotalPagesRead(): Flow<Int?> = bookDao.getTotalPagesRead()
    
    fun getGenreDistribution(): Flow<List<GenreCount>> = bookDao.getGenreDistribution()
}

