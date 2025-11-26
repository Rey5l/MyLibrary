package com.reysl.mylibrary.data.local

import androidx.room.*
import com.reysl.mylibrary.data.model.QuoteEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface QuoteDao {
    @Query("SELECT * FROM quotes WHERE bookId = :bookId ORDER BY createdAt DESC")
    fun getQuotesByBookId(bookId: Long): Flow<List<QuoteEntity>>
    
    @Query("SELECT * FROM quotes WHERE id = :id")
    suspend fun getQuoteById(id: Long): QuoteEntity?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuote(quote: QuoteEntity): Long
    
    @Update
    suspend fun updateQuote(quote: QuoteEntity)
    
    @Delete
    suspend fun deleteQuote(quote: QuoteEntity)
}

