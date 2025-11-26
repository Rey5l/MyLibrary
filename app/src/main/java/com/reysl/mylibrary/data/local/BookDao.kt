package com.reysl.mylibrary.data.local

import androidx.room.*
import com.reysl.mylibrary.data.model.BookEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookDao {
    @Query("SELECT * FROM books ORDER BY createdAt DESC")
    fun getAllBooks(): Flow<List<BookEntity>>
    
    @Query("SELECT * FROM books WHERE status = :status ORDER BY createdAt DESC")
    fun getBooksByStatus(status: String): Flow<List<BookEntity>>
    
    @Query("SELECT * FROM books WHERE title LIKE '%' || :query || '%' OR author LIKE '%' || :query || '%' ORDER BY createdAt DESC")
    fun searchBooks(query: String): Flow<List<BookEntity>>
    
    @Query("SELECT * FROM books WHERE id = :id")
    suspend fun getBookById(id: Long): BookEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBook(book: BookEntity): Long
    
    @Update
    suspend fun updateBook(book: BookEntity)
    
    @Delete
    suspend fun deleteBook(book: BookEntity)
    
    @Query("SELECT COUNT(*) FROM books WHERE status = 'finished'")
    fun getFinishedBooksCount(): Flow<Int>
    
    @Query("SELECT SUM(currentPage) FROM books WHERE status = 'reading' OR status = 'finished'")
    fun getTotalPagesRead(): Flow<Int?>
    
    @Query("SELECT genre, COUNT(*) as count FROM books WHERE genre IS NOT NULL GROUP BY genre")
    fun getGenreDistribution(): Flow<List<GenreCount>>
    
    data class GenreCount(val genre: String, val count: Int)
}

