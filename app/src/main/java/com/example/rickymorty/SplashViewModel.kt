package com.example.rickymorty

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.launch

class SplashViewModel : ViewModel() {
    private val _navigateToCharacters = MutableSharedFlow<Unit>()
    val navigateToCharacters = _navigateToCharacters.asSharedFlow()
    init {
        startTimer()
    }
    private fun startTimer() {
        viewModelScope.launch {
            delay(2000)
            _navigateToCharacters.emit(Unit)
        }
    }
}