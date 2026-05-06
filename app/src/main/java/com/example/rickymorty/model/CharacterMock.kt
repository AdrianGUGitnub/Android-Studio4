package com.example.rickymorty.model

object CharacterMock {
    val characterBOLists = listOf(
        CharacterBO(
            id = 338,
            name = "Stair Goblin",
            status = CharacterStatus.Alive,
            species = "Fantasy creature",
            imageUrl = "https://rickandmortyapi.com/api/character/avatar/338.jpeg",
            lastKnownLocation = "Fantasy World",
            firstSeenIn = "M. Night Shaym-Aliens!"
        ),
        CharacterBO(
            id = 1,
            name = "Rick",
            status = CharacterStatus.Alive,
            species = "Human",
            imageUrl = "https://rickandmortyapi.com/api/character/avatar/1.jpeg",
            lastKnownLocation = "Citadel of Ricks",
            firstSeenIn = "Pilot"
        ),
        CharacterBO(
            id = 2,
            name = "Morty Smith",
            status = CharacterStatus.Dead,
            species = "Human",
            imageUrl = "https://rickandmortyapi.com/api/character/avatar/2.jpeg",
            lastKnownLocation = "Earth (C-137)",
            firstSeenIn = "Pilot"
        )
    )
}