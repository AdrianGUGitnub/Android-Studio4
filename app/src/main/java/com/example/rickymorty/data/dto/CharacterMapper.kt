package com.example.rickymorty.data.dto

import com.example.rickymorty.model.CharacterBO
import com.example.rickymorty.model.CharacterStatus

fun CharacterDto.toBo(): CharacterBO {
    val statusEnum = CharacterStatus.fromString(this.status)
    return CharacterBO(
        id = this.id,
        name = this.name,
        status = statusEnum,
        species = this.species,
        imageUrl = this.image,
        lastKnownLocation = this.location.name,
        firstSeenIn = "Episode ${this.episode.firstOrNull()?.split("/")?.lastOrNull() ?: "Unknown"}"
    )
}