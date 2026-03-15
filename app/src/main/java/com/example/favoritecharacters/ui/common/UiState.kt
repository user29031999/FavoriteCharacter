package com.example.favoritecharacters.ui.common

sealed interface UiState<out T> {
    object Loading : UiState<Nothing>
    data class Error<Nothing>(val message: String) : UiState<Nothing>
    data class Success<T>(val data: T) : UiState<T>
}