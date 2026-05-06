package com.example.rickymorty.model

enum class CharacterStatus {
    Alive, Dead, Unknown
}
data class CharacterBO(
    val id: Int,
    val name: String,
    val status: CharacterStatus,
    val species: String,
    val imageUrl: String,
    val lastKnownLocation: String,
    val firstSeenIn: String
)