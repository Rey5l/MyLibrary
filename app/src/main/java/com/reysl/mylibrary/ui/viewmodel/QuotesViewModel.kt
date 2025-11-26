package com.reysl.mylibrary.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.reysl.mylibrary.data.model.QuoteEntity
import com.reysl.mylibrary.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class QuotesUiState(
    val quotes: List<QuoteEntity> = emptyList(),
    val isLoading: Boolean = false
)

@HiltViewModel
class QuotesViewModel @Inject constructor(
    private val getQuotesByBookIdUseCase: GetQuotesByBookIdUseCase,
    private val insertQuoteUseCase: InsertQuoteUseCase,
    private val updateQuoteUseCase: UpdateQuoteUseCase,
    private val deleteQuoteUseCase: DeleteQuoteUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(QuotesUiState())
    val uiState: StateFlow<QuotesUiState> = _uiState.asStateFlow()
    
    fun loadQuotes(bookId: Long) {
        viewModelScope.launch {
            getQuotesByBookIdUseCase(bookId).collect { quotes ->
                _uiState.update { it.copy(quotes = quotes) }
            }
        }
    }
    
    fun saveQuote(bookId: Long, content: String, quoteId: Long? = null) {
        viewModelScope.launch {
            if (quoteId != null) {
                val quote = QuoteEntity(id = quoteId, bookId = bookId, content = content)
                updateQuoteUseCase(quote)
            } else {
                val quote = QuoteEntity(bookId = bookId, content = content)
                insertQuoteUseCase(quote)
            }
        }
    }
    
    fun deleteQuote(quote: QuoteEntity) {
        viewModelScope.launch {
            deleteQuoteUseCase(quote)
        }
    }
}

