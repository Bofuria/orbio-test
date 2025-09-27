package com.example.testpockemonapp.viewmodel

import com.example.testpockemonapp.data.model.Pokemon
import com.example.testpockemonapp.data.model.PokemonUI

data class MainScreenState(
    val list: List<PokemonUI> = emptyList<PokemonUI>(),
)
