package com.example.favoritecharacters.ui.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.favoritecharacters.data.remote.repositories.CharactersRepository
import com.example.favoritecharacters.model.Character
import com.example.favoritecharacters.ui.common.UiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class HomeViewModel(val charactersRepository: CharactersRepository) : ViewModel() {
    private val _homeUiState: MutableStateFlow<UiState<List<Character>>> =
        MutableStateFlow(
            UiState.Loading
        )
    val homeUiState = _homeUiState.asStateFlow()

    init {
        fetchCharacters()
    }

    fun fetchCharacters() {
        viewModelScope.launch {
            _homeUiState.value = UiState.Loading
            try {
                val characters = charactersRepository.fetchCharacters()
                _homeUiState.value = UiState.Success(characters)
            } catch (e: Exception) {
                _homeUiState.value = UiState.Error(e.message ?: "Unknown error")
            }
        }
    }

    fun favoriteChanged(character: Character, isChecked: Boolean) {
        if (isChecked) {
            addFavoriteCharacter(character)
        } else {
            removeFavoriteCharacter(character)
        }
        fetchCharacters()
    }

    fun addFavoriteCharacter(character: Character) {
        viewModelScope.launch {
            try {
                charactersRepository.setFavoriteCharacter(character)
            } catch (e: Exception) {
                Log.e("HomeViewModel", e.message ?: "Unknown error")
            }
        }
    }

    fun removeFavoriteCharacter(character: Character) {
        viewModelScope.launch {
            try {
                charactersRepository.removeFavoriteCharacter(character)
            } catch (e: Exception) {
                Log.e("HomeViewModel", e.message ?: "Unknown error")
            }
        }
    }
}