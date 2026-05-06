package com.example.rickymorty.model

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import coil.ImageLoader
import coil.request.ImageRequest
import com.example.rickymorty.ui.CharactersState
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import com.example.rickymorty.data.dto.toBo
import com.example.rickymorty.data.network.RetrofitInstance

private const val DELAY = 1000L

class CharactersViewModel(
    application: Application
) : AndroidViewModel(application) {

    private val _uiState = MutableStateFlow<CharactersState>(CharactersState.Loading)
    val uiState: StateFlow<CharactersState> = _uiState.asStateFlow()

    private val imageLoader = ImageLoader(application)

    init {
        loadCharacters()
    }
    private fun loadCharacters() {
        viewModelScope.launch {
            _uiState.value = CharactersState.Loading
            delay(DELAY)
            try {
                val response = RetrofitInstance.api.getCharacters()
                val characters = response.results.map { it.toBo() }
                val imagesLoaded = validateImages(characters)
                if (characters.isNotEmpty() && imagesLoaded) {
                    _uiState.value = CharactersState.Success(characters)
                } else {
                    _uiState.value = CharactersState.Error("error_network_pull")
                }
            } catch (e: Exception) {
                _uiState.value = CharactersState.Error("error_network_pull")
            }
        }
    }
    private suspend fun validateImages(characterBOS: List<CharacterBO>): Boolean {
        return try {
            characterBOS.all { character ->
                val request = ImageRequest.Builder(getApplication())
                    .data(character.imageUrl)
                    .allowHardware(false)
                    .build()

                val result = imageLoader.execute(request)
                result.drawable != null
            }
        } catch (e: Exception) {
            false
        }
    }
    fun retryFetch() {
        loadCharacters()
    }
}