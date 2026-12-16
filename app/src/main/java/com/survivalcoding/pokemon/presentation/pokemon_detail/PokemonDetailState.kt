package com.survivalcoding.pokemon.presentation.pokemon_detail

import com.survivalcoding.pokemon.domain.model.Pokemon

data class PokemonDetailState(
    val pokemon: Pokemon? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null,
)
