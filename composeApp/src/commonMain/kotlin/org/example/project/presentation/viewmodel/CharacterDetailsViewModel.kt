package org.example.project.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import org.example.project.Characters
import org.example.project.domain.CharactersRepository

class CharacterDetailsViewModel(private val charactersRepository: CharactersRepository) {
    private val _characterDetails = MutableStateFlow<List<Characters>>(emptyList())
    val characterDetails: StateFlow<List<Characters>> = _characterDetails.asStateFlow()
    private val viewModelScope = CoroutineScope(Dispatchers.Default + SupervisorJob())

    fun getCharacterDetailsById(characterId: Long) {
        viewModelScope.launch {
            val response = charactersRepository.getCharactersById(characterId = characterId)
            _characterDetails.emit(response.take(1))
        }

    }
}