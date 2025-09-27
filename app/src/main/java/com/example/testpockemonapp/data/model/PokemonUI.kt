package com.example.testpockemonapp.data.model

data class PokemonUI(
    val id: Int,
    val name: String,
    val height: Int? = null,
    val weight: Int? = null,
    val pokemonImage: PokemonImage,
    val isFavourite: Boolean = false
)

data class PokemonImage(
    val imgUrl: String? = null,
    val isLoaded: Boolean = false
)
