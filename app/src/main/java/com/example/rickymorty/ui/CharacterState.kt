package com.example.rickymorty.ui

import com.example.rickymorty.model.CharacterBO

sealed interface CharactersState {
    object Loading : CharactersState
    data class Success(val characterBOS: List<CharacterBO>) : CharactersState
    data class Error(val message: String) : CharactersState
}