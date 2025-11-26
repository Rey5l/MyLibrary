package com.reysl.mylibrary.di

import android.content.Context
import androidx.room.Room
import com.reysl.mylibrary.data.local.AppDatabase
import com.reysl.mylibrary.data.local.BookDao
import com.reysl.mylibrary.data.local.NoteDao
import com.reysl.mylibrary.data.local.QuoteDao
import com.reysl.mylibrary.data.datastore.PreferencesManager
import com.reysl.mylibrary.data.repository.BookRepository
import com.reysl.mylibrary.data.repository.NoteRepository
import com.reysl.mylibrary.data.repository.QuoteRepository
import com.reysl.mylibrary.domain.usecase.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "mylibrary_database"
        ).build()
    }
    
    @Provides
    fun provideBookDao(database: AppDatabase): BookDao = database.bookDao()
    
    @Provides
    fun provideNoteDao(database: AppDatabase): NoteDao = database.noteDao()
    
    @Provides
    fun provideQuoteDao(database: AppDatabase): QuoteDao = database.quoteDao()
    
    @Provides
    @Singleton
    fun provideBookRepository(bookDao: BookDao): BookRepository = BookRepository(bookDao)
    
    @Provides
    @Singleton
    fun provideNoteRepository(noteDao: NoteDao): NoteRepository = NoteRepository(noteDao)
    
    @Provides
    @Singleton
    fun provideQuoteRepository(quoteDao: QuoteDao): QuoteRepository = QuoteRepository(quoteDao)
    
    @Provides
    @Singleton
    fun providePreferencesManager(@ApplicationContext context: Context): PreferencesManager = 
        PreferencesManager(context)
}

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {
    
    @Provides
    fun provideGetAllBooksUseCase(repository: BookRepository): GetAllBooksUseCase =
        GetAllBooksUseCase(repository)
    
    @Provides
    fun provideGetBooksByStatusUseCase(repository: BookRepository): GetBooksByStatusUseCase =
        GetBooksByStatusUseCase(repository)
    
    @Provides
    fun provideSearchBooksUseCase(repository: BookRepository): SearchBooksUseCase =
        SearchBooksUseCase(repository)
    
    @Provides
    fun provideGetBookByIdUseCase(repository: BookRepository): GetBookByIdUseCase =
        GetBookByIdUseCase(repository)
    
    @Provides
    fun provideInsertBookUseCase(repository: BookRepository): InsertBookUseCase =
        InsertBookUseCase(repository)
    
    @Provides
    fun provideUpdateBookUseCase(repository: BookRepository): UpdateBookUseCase =
        UpdateBookUseCase(repository)
    
    @Provides
    fun provideDeleteBookUseCase(repository: BookRepository): DeleteBookUseCase =
        DeleteBookUseCase(repository)
    
    @Provides
    fun provideGetNotesByBookIdUseCase(repository: NoteRepository): GetNotesByBookIdUseCase =
        GetNotesByBookIdUseCase(repository)
    
    @Provides
    fun provideInsertNoteUseCase(repository: NoteRepository): InsertNoteUseCase =
        InsertNoteUseCase(repository)
    
    @Provides
    fun provideUpdateNoteUseCase(repository: NoteRepository): UpdateNoteUseCase =
        UpdateNoteUseCase(repository)
    
    @Provides
    fun provideDeleteNoteUseCase(repository: NoteRepository): DeleteNoteUseCase =
        DeleteNoteUseCase(repository)
    
    @Provides
    fun provideGetQuotesByBookIdUseCase(repository: QuoteRepository): GetQuotesByBookIdUseCase =
        GetQuotesByBookIdUseCase(repository)
    
    @Provides
    fun provideInsertQuoteUseCase(repository: QuoteRepository): InsertQuoteUseCase =
        InsertQuoteUseCase(repository)
    
    @Provides
    fun provideUpdateQuoteUseCase(repository: QuoteRepository): UpdateQuoteUseCase =
        UpdateQuoteUseCase(repository)
    
    @Provides
    fun provideDeleteQuoteUseCase(repository: QuoteRepository): DeleteQuoteUseCase =
        DeleteQuoteUseCase(repository)
    
    @Provides
    fun provideGetStatisticsUseCase(repository: BookRepository): GetStatisticsUseCase =
        GetStatisticsUseCase(repository)
}

