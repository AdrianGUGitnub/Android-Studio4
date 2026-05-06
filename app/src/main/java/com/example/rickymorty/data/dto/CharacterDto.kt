package com.example.rickymorty.data.dto

data class InfoDto(
    val count: Int,
    val pages: Int,
    val next: String?,
    val prev: String?
)
data class CharacterResponseDto(
    val info: InfoDto,
    val results: List<CharacterDto>
)
data class CharacterDto(
    val id: Int,
    val name: String,
    val status: String,
    val species: String,
    val image: String,
    val location: LocationDto,
    val episode: List<String>
)
data class LocationDto(
    val name: String,
    val url: String
)