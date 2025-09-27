package com.example.testpockemonapp.data.model

import androidx.compose.runtime.Stable
import com.google.gson.annotations.SerializedName

data class PokemonListResponse(
    val count: Int,
    val next: String?,
    val previous: String?, // url with calculated offset and limit
    val results: List<PokemonBasic>
)

@Stable
data class PokemonBasic(  // load this first and then load additional info to ui
    val name: String,
    val url: String, // https://pokeapi.co/api/v2/pokemon/16/ <-- contains details
    val isDeleted: Boolean = false
) {
    fun getId(): Int {
        return url.split("/").dropLast(1).last().toInt()
    }
}

@Stable
data class Pokemon(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,
    val sprites: Sprites
)

@Stable
data class Sprites(
    @SerializedName("front_default")
    val frontDefault: String?
)