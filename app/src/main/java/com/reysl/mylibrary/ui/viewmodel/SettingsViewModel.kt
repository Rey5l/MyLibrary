package com.reysl.mylibrary.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.reysl.mylibrary.data.datastore.PreferencesManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val isDarkTheme: Boolean = false,
    val dynamicColor: Boolean = true,
    val isLoading: Boolean = false
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val preferencesManager: PreferencesManager
) : ViewModel() {
    
    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState.asStateFlow()
    
    init {
        viewModelScope.launch {
            combine(
                preferencesManager.darkTheme,
                preferencesManager.dynamicColor
            ) { darkTheme, dynamicColor ->
                SettingsUiState(
                    isDarkTheme = darkTheme,
                    dynamicColor = dynamicColor,
                    isLoading = false
                )
            }.collect { state ->
                _uiState.value = state
            }
        }
    }
    
    fun toggleTheme() {
        viewModelScope.launch {
            val newValue = !_uiState.value.isDarkTheme
            _uiState.value = _uiState.value.copy(isDarkTheme = newValue)
            preferencesManager.setDarkTheme(newValue)
        }
    }
    
    fun toggleDynamicColor() {
        viewModelScope.launch {
            val newValue = !_uiState.value.dynamicColor
            _uiState.value = _uiState.value.copy(dynamicColor = newValue)
            preferencesManager.setDynamicColor(newValue)
        }
    }
}

