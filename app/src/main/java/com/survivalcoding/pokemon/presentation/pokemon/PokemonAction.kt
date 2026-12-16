package com.survivalcoding.pokemon.presentation.pokemon

import com.survivalcoding.pokemon.domain.model.Pokemon

sealed interface PokemonAction {
    data class OnPokemonClick(val pokemon: Pokemon) : PokemonAction
    data class OnChangeQuery(val query: String) : PokemonAction
    data object OnSearchClick : PokemonAction
}