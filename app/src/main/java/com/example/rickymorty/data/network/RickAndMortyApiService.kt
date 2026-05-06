package com.example.rickymorty.data.network

import com.example.rickymorty.data.dto.CharacterResponseDto
import retrofit2.http.GET


interface RickAndMortyApiService {
    @GET("character")
    suspend fun getCharacters(): CharacterResponseDto
}