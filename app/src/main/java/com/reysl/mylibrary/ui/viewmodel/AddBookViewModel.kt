package com.reysl.mylibrary.ui.viewmodel

import android.content.Context
import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.reysl.mylibrary.data.model.BookEntity
import com.reysl.mylibrary.domain.usecase.InsertBookUseCase
import com.reysl.mylibrary.util.ImageUtils
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

data class AddBookUiState(
    val title: String = "",
    val author: String = "",
    val genre: String = "",
    val year: String = "",
    val totalPages: String = "",
    val currentPage: String = "0",
    val status: String = "planned",
    val coverUri: String? = null,
    val isLoading: Boolean = false,
    val isSuccess: Boolean = false
)

@HiltViewModel
class AddBookViewModel @Inject constructor(
    private val insertBookUseCase: InsertBookUseCase,
    @ApplicationContext private val context: Context
) : ViewModel() {
    
    private val _uiStateFlow = MutableStateFlow(AddBookUiState())
    val uiState: StateFlow<AddBookUiState> = _uiStateFlow.asStateFlow()
    
    fun updateTitle(title: String) {
        _uiStateFlow.value = _uiStateFlow.value.copy(title = title)
    }
    
    fun updateAuthor(author: String) {
        _uiStateFlow.value = _uiStateFlow.value.copy(author = author)
    }
    
    fun updateGenre(genre: String) {
        _uiStateFlow.value = _uiStateFlow.value.copy(genre = genre)
    }
    
    fun updateYear(year: String) {
        _uiStateFlow.value = _uiStateFlow.value.copy(year = year)
    }
    
    fun updateTotalPages(pages: String) {
        _uiStateFlow.value = _uiStateFlow.value.copy(totalPages = pages)
    }
    
    fun updateCurrentPage(page: String) {
        _uiStateFlow.value = _uiStateFlow.value.copy(currentPage = page)
    }
    
    fun updateStatus(status: String) {
        _uiStateFlow.value = _uiStateFlow.value.copy(status = status)
    }
    
    fun updateCoverUri(uri: Uri?) {
        _uiStateFlow.value = _uiStateFlow.value.copy(coverUri = uri?.toString())
    }
    
    fun saveBook(onSuccess: () -> Unit) {
        viewModelScope.launch {
            val state = _uiStateFlow.value
            
            if (state.title.isBlank() || state.author.isBlank() || state.totalPages.isBlank()) {
                return@launch
            }
            
            _uiStateFlow.value = state.copy(isLoading = true)
            
            // Копируем изображение в постоянное хранилище
            val savedImagePath = withContext(Dispatchers.IO) {
                if (state.coverUri != null) {
                    try {
                        val uri = Uri.parse(state.coverUri)
                        ImageUtils.copyImageToInternalStorage(context, uri)
                    } catch (e: Exception) {
                        e.printStackTrace()
                        null
                    }
                } else {
                    null
                }
            }
            
            val book = BookEntity(
                title = state.title,
                author = state.author,
                genre = state.genre.takeIf { it.isNotBlank() },
                year = state.year.toIntOrNull(),
                totalPages = state.totalPages.toIntOrNull() ?: 0,
                currentPage = state.currentPage.toIntOrNull() ?: 0,
                status = state.status,
                coverUri = savedImagePath // Сохраняем путь к файлу, а не URI
            )
            
            insertBookUseCase(book)
            _uiStateFlow.value = state.copy(isLoading = false, isSuccess = true)
            onSuccess()
        }
    }
}

