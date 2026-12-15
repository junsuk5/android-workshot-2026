package com.survivalcoding.pokemon.presentation.pokemon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.survivalcoding.pokemon.PokemonApp
import com.survivalcoding.pokemon.data.repository.PokemonRepository

class PokemonViewModel(
    private val pokemonRepository: PokemonRepository,
): ViewModel() {

    companion object {
        val Factory: ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val repository = (this[APPLICATION_KEY] as PokemonApp).pokemonRepository
                PokemonViewModel(
                    pokemonRepository = repository
                )
            }
        }
    }
}