package com.reysl.mylibrary.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.reysl.mylibrary.data.local.BookDao.GenreCount
import com.reysl.mylibrary.domain.usecase.GetStatisticsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class StatisticsUiState(
    val finishedBooksCount: Int = 0,
    val totalPagesRead: Int = 0,
    val genreDistribution: List<GenreCount> = emptyList(),
    val isLoading: Boolean = false
)

@HiltViewModel
class StatisticsViewModel @Inject constructor(
    private val getStatisticsUseCase: GetStatisticsUseCase
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(StatisticsUiState())
    val uiState: StateFlow<StatisticsUiState> = _uiState.asStateFlow()
    
    init {
        loadStatistics()
    }
    
    private fun loadStatistics() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            
            combine(
                getStatisticsUseCase.getFinishedBooksCount(),
                getStatisticsUseCase.getTotalPagesRead(),
                getStatisticsUseCase.getGenreDistribution()
            ) { finishedCount, pagesRead, genres ->
                Triple(finishedCount, pagesRead ?: 0, genres)
            }.collect { (finishedCount, pagesRead, genres) ->
                _uiState.update {
                    it.copy(
                        finishedBooksCount = finishedCount,
                        totalPagesRead = pagesRead,
                        genreDistribution = genres,
                        isLoading = false
                    )
                }
            }
        }
    }
}

