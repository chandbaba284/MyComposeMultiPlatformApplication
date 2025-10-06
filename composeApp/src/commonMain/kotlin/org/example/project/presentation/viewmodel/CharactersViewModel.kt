package org.example.project.presentation.viewmodel

import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.SupervisorJob
import org.example.project.data.Characters
import org.example.project.data.Results
import org.example.project.domain.CharactersRepository

class CharactersViewModel(private val charactersRepository: CharactersRepository) {
    private val _characters = MutableStateFlow<List<org.example.project.Characters>>(emptyList())
    val characters: StateFlow<List<org.example.project.Characters>> = _characters.asStateFlow()
    private val viewModelScope = CoroutineScope(Dispatchers.Default + SupervisorJob())

     fun getPosts() {
        viewModelScope.launch {
            try {
                val result = charactersRepository.getAllCharacters()
                _characters.value = result
            } catch (e: Exception) {
                e.printStackTrace()
                _characters.value = emptyList()
            }

        }
    }
}