package com.example.testpockemonapp.viewmodel

import com.example.testpockemonapp.data.model.PokemonUI
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update

fun MutableStateFlow<MainScreenState>.setList(newList: List<PokemonUI>) {
    this.update { it.copy(list = newList) }
}

