package com.reysl.mylibrary.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.reysl.mylibrary.data.model.BookEntity
import com.reysl.mylibrary.domain.usecase.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val books: List<BookEntity> = emptyList(),
    val searchQuery: String = "",
    val selectedFilter: BookFilter = BookFilter.ALL,
    val isLoading: Boolean = false
)

enum class BookFilter(val status: String?) {
    ALL(null),
    PLANNED("planned"),
    READING("reading"),
    FINISHED("finished")
}

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getAllBooksUseCase: GetAllBooksUseCase,
    private val getBooksByStatusUseCase: GetBooksByStatusUseCase,
    private val searchBooksUseCase: SearchBooksUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()
    
    init {
        loadBooks()
    }
    
    private fun loadBooks() {
        viewModelScope.launch {
            combine(
                _uiState.map { it.selectedFilter }.distinctUntilChanged(),
                _uiState.map { it.searchQuery }.distinctUntilChanged()
            ) { filter, query ->
                Pair(filter, query)
            }.flatMapLatest { (filter, query) ->
                _uiState.update { it.copy(isLoading = true) }
                
                when {
                    query.isNotBlank() -> searchBooksUseCase(query)
                    filter.status != null -> getBooksByStatusUseCase(filter.status)
                    else -> getAllBooksUseCase()
                }
            }.collect { books ->
                _uiState.update { 
                    it.copy(
                        books = books,
                        isLoading = false
                    )
                }
            }
        }
    }
    
    fun updateSearchQuery(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
    }
    
    fun updateFilter(filter: BookFilter) {
        _uiState.update { it.copy(selectedFilter = filter) }
    }
}

