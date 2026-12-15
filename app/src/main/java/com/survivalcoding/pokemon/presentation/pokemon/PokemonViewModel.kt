package com.survivalcoding.pokemon.presentation.pokemon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.survivalcoding.pokemon.PokemonApp
import com.survivalcoding.pokemon.data.repository.PokemonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PokemonViewModel(
    private val pokemonRepository: PokemonRepository,
) : ViewModel() {
    private val _state = MutableStateFlow(PokemonState())
    val state = _state.asStateFlow()

    // 초기화 후 실행
    init {
        fetchPokemons()
    }

    fun fetchPokemons() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                )
            }

            val pokemons = pokemonRepository.getPokemons()
            _state.update {
                it.copy(
                    pokemons = pokemons,
                    isLoading = false,
                )
            }
        }
    }

    fun onSearchPokemon(name: String) {
//        viewModelScope.launch {
//            val result = pokemonRepository.getPokemon(name)
//
//            when(result) {
//                is Result.Success -> {
//                    val pokemon = result.data
//                    _state.value = pokemon
//                }
//                is Result.Error -> {
//                    // 에러 메시지
//                }
//            }
//        }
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