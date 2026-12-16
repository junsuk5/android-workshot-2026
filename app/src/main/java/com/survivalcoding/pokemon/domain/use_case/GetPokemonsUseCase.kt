package com.survivalcoding.pokemon.domain.use_case

import com.survivalcoding.pokemon.core.Result
import com.survivalcoding.pokemon.domain.model.Pokemon
import com.survivalcoding.pokemon.domain.repository.PokemonRepository

class GetPokemonsUseCase(
    private val pokemonRepository: PokemonRepository,
) {

    suspend fun execute(): Result<List<Pokemon>, String> {
        try {
            val pokemons = pokemonRepository.getPokemons()
            return Result.Success(pokemons)
        } catch (e: Exception) {
            return Result.Error(e.message ?: "알 수 없는 에러")
        }
    }
}