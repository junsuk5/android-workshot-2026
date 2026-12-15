package com.survivalcoding.pokemon.presentation.pokemon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.survivalcoding.pokemon.PokemonApp
import com.survivalcoding.pokemon.data.core.Result
import com.survivalcoding.pokemon.data.model.Pokemon
import com.survivalcoding.pokemon.data.repository.PokemonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class PokemonViewModel(
    private val pokemonRepository: PokemonRepository,
): ViewModel() {
    private val _state = MutableStateFlow<Pokemon?>(null)
    val state = _state.asStateFlow()

    fun onSearchPokemon(name: String) {
        viewModelScope.launch {
            val result = pokemonRepository.getPokemon(name)

            when(result) {
                is Result.Success -> {
                    val pokemon = result.data
                    _state.value = pokemon
                }
                is Result.Error -> {
                    // 에러 메시지
                }
            }
        }
    }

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