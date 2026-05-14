package com.example.interviewapplication.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.interviewapplication.data.model.Character
import com.example.interviewapplication.repos.RickRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class  CharUIState(
    val isLoading : Boolean = false,
    val chars :List<Character> = emptyList(),
    val error : String? = null
)
class CharacterViewModel : ViewModel() {

    private val repo = RickRepository()
    private val _loading = MutableStateFlow(CharUIState())
    val uiState: StateFlow<CharUIState> = _loading

    init {
            loadChars()
    }

    private fun loadChars() {
        viewModelScope.launch {
            _loading.value = CharUIState(isLoading = true)

            try {
                val chars = repo.getCharacters()

                _loading.value = CharUIState(chars=chars)
            } catch (exception: Exception) {
                _loading.value = CharUIState(error = exception.message)
            }
        }
    }

}