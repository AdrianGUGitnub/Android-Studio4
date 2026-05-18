package com.example.rickymorty.model

enum class CharacterStatus(val apiValue: String) {
    Alive("alive"),
    Dead("dead"),
    Unknown("unknown");

    companion object {
        fun fromString(value: String): CharacterStatus {
            return entries.find { it.apiValue == value.lowercase() } ?: Unknown
        }
    }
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