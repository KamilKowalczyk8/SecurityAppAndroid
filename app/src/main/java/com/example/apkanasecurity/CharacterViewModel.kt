package com.example.apkanasecurity

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CharacterViewModel : ViewModel() {
    private val apiService = ApiService.create()

    private val _characters = MutableStateFlow<List<Character>>(emptyList())
    val characters: StateFlow<List<Character>> = _characters.asStateFlow()

    private val _idCharactersList = MutableStateFlow<List<Character>>(emptyList())
    val idCharactersList: StateFlow<List<Character>> = _idCharactersList.asStateFlow()

    fun fetchAllCharacters() {
        viewModelScope.launch {
            try {
                val response = apiService.getAllCharacters()
                _characters.value = response.characters
                _idCharactersList.value = emptyList()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }

    fun fetchCharacterById(id: Int) {
        viewModelScope.launch {
            try {
                val character = apiService.getCharacterById(id)
                _idCharactersList.value = listOf(character)
                _characters.value = emptyList()
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}