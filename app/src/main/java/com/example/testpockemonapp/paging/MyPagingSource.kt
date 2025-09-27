package com.example.testpockemonapp.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.testpockemonapp.data.api.PokemonApiService
import com.example.testpockemonapp.data.model.PokemonBasic
import javax.inject.Inject

private const val STARTING_KEY = 0

class MyPagingSource(
    private val apiService: PokemonApiService
) : PagingSource<Int, PokemonBasic>() {

    // defines the key/offset for the next page to be loaded on refresh action (refresh())
    override fun getRefreshKey(state: PagingState<Int, PokemonBasic>): Int? {
        val anchor = state.anchorPosition ?: return null
        val closestPage = state.closestPageToPosition(anchor) ?: return null

        val pageSize = state.config.pageSize

        return when {
            // only one might be not null at a time, order defines the behavior.
            closestPage.prevKey != null -> maxOf(STARTING_KEY, closestPage.prevKey!! + pageSize)
            closestPage.nextKey != null -> maxOf(STARTING_KEY, closestPage.nextKey!! - pageSize)
            else -> null
        }
    }

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, PokemonBasic> {
        val position = params.key ?: STARTING_KEY

        return try {
            val pokemons = apiService.getPokemonList(position, params.loadSize)

            val nextKey = if(pokemons.results.isEmpty()) null else position + params.loadSize
            val prevKey = if(position == STARTING_KEY) null else maxOf(STARTING_KEY, position - params.loadSize)

            LoadResult.Page(
                data = pokemons.results.map { it ->
                        PokemonBasic(
                            name = it.name,
                            url = it.url,
                            isDeleted = it.isDeleted
                        )
                    },
                prevKey = prevKey,
                nextKey = nextKey
                )
        } catch (e: Exception) {
            return LoadResult.Error(e)
        }
    }
}