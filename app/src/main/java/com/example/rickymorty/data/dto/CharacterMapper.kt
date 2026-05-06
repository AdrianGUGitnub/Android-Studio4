package com.example.rickymorty.data.dto

import com.example.rickymorty.model.CharacterBO
import com.example.rickymorty.model.CharacterStatus

fun CharacterDto.toBo(): CharacterBO {
    return CharacterBO(
        id = this.id,
        name = this.name,
        status = when (this.status.lowercase()) {
            "alive" -> CharacterStatus.Alive
            "dead" -> CharacterStatus.Dead
            else -> CharacterStatus.Unknown
        },
        species = this.species,
        imageUrl = this.image,
        lastKnownLocation = this.location.name,
        firstSeenIn = "Episode ${this.episode.firstOrNull()?.split("/")?.last() ?: "Unknown"}"
    )
}