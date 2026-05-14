package com.example.interviewapplication.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.interviewapplication.data.model.Episodes
import com.example.interviewapplication.repos.RickRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class EpisodeViewModel : ViewModel() {
    private val repository = RickRepository()

    private val _episodes= MutableStateFlow<List<Episodes>>(emptyList())
    val episodes: StateFlow<List<Episodes>> = _episodes

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    fun loadEpisodes(urls: List<String>?){
        if (urls.isNullOrEmpty()) return
        viewModelScope.launch {
            _loading.value = true
            try {
                _episodes.value = repository.getEpisodes(urls)
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _loading.value= false
            }
        }
    }

}