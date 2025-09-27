package com.example.testpockemonapp.paging

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.testpockemonapp.data.api.PokemonApiService
import com.example.testpockemonapp.data.model.PokemonBasic
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PokemonRepository @Inject constructor(
    private val apiService: PokemonApiService
) {

    // there is no query option in my api, but kept for the sake of example: https://developer.android.com/codelabs/android-paging#4
    fun getSearchResultStream(query: String): Flow<PagingData<PokemonBasic>> {
        return Pager(
            config = PagingConfig(
                maxSize = 5,
                enablePlaceholders = false,
                pageSize = 20
            ),
            pagingSourceFactory = { MyPagingSource(apiService) }
        ).flow

    }
}