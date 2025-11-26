package com.reysl.mylibrary.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.reysl.mylibrary.data.model.BookEntity
import com.reysl.mylibrary.data.model.NoteEntity
import com.reysl.mylibrary.data.model.QuoteEntity

@Database(
    entities = [BookEntity::class, NoteEntity::class, QuoteEntity::class],
    version = 1,
    exportSchema = true
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun bookDao(): BookDao
    abstract fun noteDao(): NoteDao
    abstract fun quoteDao(): QuoteDao
}

