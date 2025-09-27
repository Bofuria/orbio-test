package com.example.testpockemonapp.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.example.testpockemonapp.data.model.PokemonBasic
import com.example.testpockemonapp.data.model.PokemonImage
import com.example.testpockemonapp.data.model.PokemonUI
import com.example.testpockemonapp.paging.PokemonRepository
import com.example.testpockemonapp.ui.screens.MainUIAction
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.filterIsInstance
import kotlinx.coroutines.flow.flatMapMerge
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.launch
import javax.inject.Inject

private const val LIMIT = 10
// id is in getPokemonDetails
private const val IMAGE_URL = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/"

@OptIn(ExperimentalCoroutinesApi::class)
@HiltViewModel
class MainViewModel @Inject constructor(
    private val repo: PokemonRepository,
    private val handle: SavedStateHandle
): ViewModel() {

    private val _state = MutableStateFlow<MainScreenState>()
    val state = _state.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()

    private val pagingDataFlow: Flow<PagingData<PokemonBasic>>
//    private val actionState: MutableSharedFlow<MainUIAction>


    init {
        val actionStateFlow = MutableSharedFlow<MainUIAction>()
        val scroll = actionStateFlow
            .filterIsInstance<MainUIAction.Scroll>()
            .onStart { emit(MainUIAction.Scroll()) }

        pagingDataFlow = scroll
            .flatMapMerge { searchRepo(it.currentQuery) }
            .cachedIn(viewModelScope)

        _state.value = scroll.map {
            MainScreenState(
                list =
            )
        }


    }

    private fun searchRepo(currentQuery: String): Flow<PagingData<PokemonBasic>> {
        repo.getSearchResultStream(currentQuery)
    }

//    suspend fun loadPokemons(offset: Int): List<PokemonUI> {
//        try {
//            val pokemons = apiService.getPokemonList(offset, LIMIT)
//            if(pokemons.isSuccessful) {
//                val response = pokemons.body()
//                if(response != null) {
////                    Log.d("Logs", "Response successful: ${response.results}")
//                    return response!!.results.map { it.toUI() }
//                } else {
//                    Log.d("Logs", "Response is null")
//
//                    // remote db is empty, toast
//                }
//            } else {
//                Log.d("Logs", "Error retrieving")
//                // failed request, error toast
//            }
//        } catch (e: Exception) {
//            Log.d("Logs", "Error retrieving: $e")
//        }
//        return emptyList()
//    }

//    suspend fun getPokemonDetails(name: String): PokemonUI {
//        val details = apiService.getPokemonDetails(name)
//        if(details.isSuccessful) {
//            if(details.body() != null) {
//
//            } else {
//
//            }
//        } else {
//
//        }
//    }

    fun accept(action: MainUIAction) {
        viewModelScope.launch {
            actionState.emit(action)
        }
    }


    fun showDetails(clickedName: String) {
        viewModelScope.launch(Dispatchers.IO) {
//            val details = getPokemonDetails(clickedName)

        }
    }

    fun PokemonBasic.toUI(): PokemonUI {
        return PokemonUI(
            id = this.getId(),
            name = this.name,
            pokemonImage = PokemonImage(
                imgUrl = IMAGE_URL + this.getId() + ".png",
                isLoaded = false
            )
        )
    }
}