package com.survivalcoding.pokemon.presentation.pokemon

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.survivalcoding.pokemon.core.NetworkError
import com.survivalcoding.pokemon.core.Result
import com.survivalcoding.pokemon.domain.repository.PokemonRepository
import com.survivalcoding.pokemon.domain.use_case.GetPokemonsUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PokemonViewModel(
    private val pokemonRepository: PokemonRepository,
    private val getPokemonsUseCase: GetPokemonsUseCase,
) : ViewModel() {
    private val _state = MutableStateFlow(PokemonState())
    val state = _state.asStateFlow()

    private val _event = MutableSharedFlow<PokemonEvent>()
    val event = _event.asSharedFlow()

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
        viewModelScope.launch {
            val result = pokemonRepository.getPokemon(state.value.query)
            when (result) {
                is Result.Error -> {
                    val message = when (result.error) {
                        NetworkError.NO_INTERNET -> "인터넷 연결 확인"
                        NetworkError.SERVER_ERROR -> "서버 에러"
                        NetworkError.CLIENT_ERROR -> "클라이언트 에러"
                        NetworkError.TIMEOUT -> "타임아웃"
                        NetworkError.UNKNOWN -> "알 수 없는 에러"
                    }
                    _event.emit(PokemonEvent.ShowSnack(message))
                }

                is Result.Success -> {
                    _event.emit(PokemonEvent.NavigateDetail(result.data))
                }
            }
        }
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

            val result = getPokemonsUseCase.execute()
            when (result) {
                is Result.Error -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                        )
                    }
                    _event.emit(PokemonEvent.ShowSnack(result.error))
                }

                is Result.Success -> {
                    _state.update {
                        it.copy(
                            pokemons = result.data,
                            isLoading = false,
                        )
                    }
                }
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