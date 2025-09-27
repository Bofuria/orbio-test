package com.example.testpockemonapp.data.api

import com.example.testpockemonapp.data.model.Pokemon
import com.example.testpockemonapp.data.model.PokemonListResponse
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokemonApiService {

    @GET("v2/pokemon")
    suspend fun getPokemonList(
        @Query("offset") offset: Int,
        @Query("limit") limit: Int
    ): PokemonListResponse // Response<>?

    // contains details and 'id' field for image
    @GET("v2/pokemon/{name}")
    suspend fun getPokemonDetails(
        @Path("name") name: String
    ): Pokemon
}