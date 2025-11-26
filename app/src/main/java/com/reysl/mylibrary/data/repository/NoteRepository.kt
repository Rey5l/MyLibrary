package com.reysl.mylibrary.data.repository

import com.reysl.mylibrary.data.local.NoteDao
import com.reysl.mylibrary.data.model.NoteEntity
import kotlinx.coroutines.flow.Flow

class NoteRepository(private val noteDao: NoteDao) {
    fun getNotesByBookId(bookId: Long): Flow<List<NoteEntity>> = noteDao.getNotesByBookId(bookId)
    
    suspend fun getNoteById(id: Long): NoteEntity? = noteDao.getNoteById(id)
    
    suspend fun insertNote(note: NoteEntity): Long = noteDao.insertNote(note)
    
    suspend fun updateNote(note: NoteEntity) = noteDao.updateNote(note)
    
    suspend fun deleteNote(note: NoteEntity) = noteDao.deleteNote(note)
}

