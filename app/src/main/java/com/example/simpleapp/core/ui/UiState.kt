package com.example.simpleapp.core.ui

sealed interface UiState<out T> {
    data class Success<T>(val data: T) : UiState<T>
    data object Loading : UiState<Nothing>
    data class Error(val message: String) : UiState<Nothing>
}
