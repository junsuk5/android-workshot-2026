package com.survivalcoding.pokemon.presentation.pokemon

import com.survivalcoding.pokemon.domain.model.Pokemon

data class PokemonState(
    val pokemons: List<Pokemon> = emptyList(),
    val isLoading: Boolean = false,
    val query: String = "",
)
