package com.reysl.mylibrary.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.reysl.mylibrary.data.model.NoteEntity
import com.reysl.mylibrary.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class NotesUiState(
    val notes: List<NoteEntity> = emptyList(),
    val isLoading: Boolean = false
)

@HiltViewModel
class NotesViewModel @Inject constructor(
    private val getNotesByBookIdUseCase: GetNotesByBookIdUseCase,
    private val insertNoteUseCase: InsertNoteUseCase,
    private val updateNoteUseCase: UpdateNoteUseCase,
    private val deleteNoteUseCase: DeleteNoteUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(NotesUiState())
    val uiState: StateFlow<NotesUiState> = _uiState.asStateFlow()
    
    fun loadNotes(bookId: Long) {
        viewModelScope.launch {
            getNotesByBookIdUseCase(bookId).collect { notes ->
                _uiState.update { it.copy(notes = notes) }
            }
        }
    }
    
    fun saveNote(bookId: Long, content: String, noteId: Long? = null) {
        viewModelScope.launch {
            if (noteId != null) {
                val note = NoteEntity(id = noteId, bookId = bookId, content = content)
                updateNoteUseCase(note)
            } else {
                val note = NoteEntity(bookId = bookId, content = content)
                insertNoteUseCase(note)
            }
        }
    }
    
    fun deleteNote(note: NoteEntity) {
        viewModelScope.launch {
            deleteNoteUseCase(note)
        }
    }
}

