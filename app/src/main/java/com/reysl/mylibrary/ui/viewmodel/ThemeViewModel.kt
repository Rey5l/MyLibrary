package com.reysl.mylibrary.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.reysl.mylibrary.data.datastore.PreferencesManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import javax.inject.Inject

data class ThemeUiState(
    val isDarkTheme: Boolean = false,
    val dynamicColor: Boolean = true
)

@HiltViewModel
class ThemeViewModel @Inject constructor(
    private val preferencesManager: PreferencesManager
) : ViewModel() {
    
    val uiState: StateFlow<ThemeUiState> = combine(
        preferencesManager.darkTheme,
        preferencesManager.dynamicColor
    ) { darkTheme, dynamicColor ->
        ThemeUiState(
            isDarkTheme = darkTheme,
            dynamicColor = dynamicColor
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = ThemeUiState()
    )
}

