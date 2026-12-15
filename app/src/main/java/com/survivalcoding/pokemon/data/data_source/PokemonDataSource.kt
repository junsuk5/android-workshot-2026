package com.survivalcoding.pokemon.data.data_source

import com.survivalcoding.pokemon.data.dto.PokemonDto
import com.survivalcoding.pokemon.data.dto.PokemonListResponse

interface PokemonDataSource {
    suspend fun getPokemon(name: String): Response<PokemonDto>
    suspend fun getPokemons(): Response<PokemonListResponse>
}