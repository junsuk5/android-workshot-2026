package com.survivalcoding.pokemon.domain.repository

import com.survivalcoding.pokemon.core.NetworkError
import com.survivalcoding.pokemon.core.Result
import com.survivalcoding.pokemon.domain.model.Pokemon

interface PokemonRepository {
    suspend fun getPokemons(): List<Pokemon>
    suspend fun getPokemon(name: String): Result<Pokemon, NetworkError>
}
