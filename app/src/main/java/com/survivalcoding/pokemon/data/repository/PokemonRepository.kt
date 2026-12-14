package com.survivalcoding.pokemon.data.repository

import com.survivalcoding.pokemon.data.core.NetworkError
import com.survivalcoding.pokemon.data.core.Result
import com.survivalcoding.pokemon.data.model.Pokemon

interface PokemonRepository {
    suspend fun getPokemons(): List<Pokemon>
    suspend fun getPokemon(name: String): Result<Pokemon, NetworkError>
}
