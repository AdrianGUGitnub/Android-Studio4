package com.example.rickymorty

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

private const val DELAY = 2000L

class SplashViewModel : ViewModel() {
    private val _navigateToCharacters = MutableSharedFlow<Unit>()
    val navigateToCharacters = _navigateToCharacters.asSharedFlow()

    init {
        startTimer()
    }

    private fun startTimer() {
        viewModelScope.launch {
            delay(DELAY)
            _navigateToCharacters.emit(Unit)
        }
    }
}