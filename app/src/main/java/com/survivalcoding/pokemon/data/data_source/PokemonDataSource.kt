package com.survivalcoding.pokemon.data.data_source

import com.survivalcoding.pokemon.data.dto.PokemonDto

interface PokemonDataSource {
    suspend fun getPokemon(name: String): Response<PokemonDto>
}