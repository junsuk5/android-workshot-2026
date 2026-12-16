package com.survivalcoding.pokemon.presentation.pokemon

import com.survivalcoding.pokemon.domain.model.Pokemon

sealed interface PokemonEvent {
    data class NavigateDetail(val pokemon: Pokemon) : PokemonEvent
    data class ShowSnack(val message: String) : PokemonEvent
}