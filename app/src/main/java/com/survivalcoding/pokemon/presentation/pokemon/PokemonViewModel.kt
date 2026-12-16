package com.survivalcoding.pokemon.presentation.pokemon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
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

    fun onAction(action: PokemonAction) {
        when (action) {
            is PokemonAction.OnChangeQuery -> onChangeQuery(action.query)
            is PokemonAction.OnPokemonClick -> {}
            PokemonAction.OnSearchClick -> onSearchClick()
        }
    }

    private fun onSearchClick() {
        // 검색 기능
    }

    private fun onChangeQuery(query: String) {
        _state.update {
            it.copy(query = query)
        }
    }

    private fun fetchPokemons() {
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
}