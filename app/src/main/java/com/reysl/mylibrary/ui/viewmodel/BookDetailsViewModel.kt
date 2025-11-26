package com.reysl.mylibrary.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.reysl.mylibrary.data.model.BookEntity
import com.reysl.mylibrary.data.model.NoteEntity
import com.reysl.mylibrary.data.model.QuoteEntity
import com.reysl.mylibrary.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class BookDetailsUiState(
    val book: BookEntity? = null,
    val notes: List<NoteEntity> = emptyList(),
    val quotes: List<QuoteEntity> = emptyList(),
    val isLoading: Boolean = false
)

@HiltViewModel
class BookDetailsViewModel @Inject constructor(
    private val getBookByIdUseCase: GetBookByIdUseCase,
    private val updateBookUseCase: UpdateBookUseCase,
    private val getNotesByBookIdUseCase: GetNotesByBookIdUseCase,
    private val getQuotesByBookIdUseCase: GetQuotesByBookIdUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(BookDetailsUiState())
    val uiState: StateFlow<BookDetailsUiState> = _uiState.asStateFlow()
    
    fun loadBook(bookId: Long) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            val book = getBookByIdUseCase(bookId)
            _uiState.update { it.copy(book = book, isLoading = false) }
            
            if (book != null) {
                getNotesByBookIdUseCase(bookId).collect { notes ->
                    _uiState.update { it.copy(notes = notes) }
                }
                
                getQuotesByBookIdUseCase(bookId).collect { quotes ->
                    _uiState.update { it.copy(quotes = quotes) }
                }
            }
        }
    }
    
    fun updateBookProgress(book: BookEntity, currentPage: Int) {
        viewModelScope.launch {
            val updatedBook = book.copy(
                currentPage = currentPage.coerceIn(0, book.totalPages),
                status = if (currentPage >= book.totalPages) "finished" else book.status
            )
            updateBookUseCase(updatedBook)
            // Обновляем локальное состояние сразу
            _uiState.update { it.copy(book = updatedBook) }
            // Перезагружаем из БД для синхронизации
            val reloadedBook = getBookByIdUseCase(book.id)
            if (reloadedBook != null) {
                _uiState.update { it.copy(book = reloadedBook) }
            }
        }
    }
    
    fun updateBookRating(book: BookEntity, rating: Int) {
        viewModelScope.launch {
            val updatedBook = book.copy(rating = rating)
            updateBookUseCase(updatedBook)
            // Обновляем локальное состояние сразу
            _uiState.update { it.copy(book = updatedBook) }
            // Перезагружаем из БД для синхронизации
            val reloadedBook = getBookByIdUseCase(book.id)
            if (reloadedBook != null) {
                _uiState.update { it.copy(book = reloadedBook) }
            }
        }
    }
}

