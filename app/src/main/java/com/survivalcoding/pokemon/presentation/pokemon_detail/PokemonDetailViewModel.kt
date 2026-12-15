package com.survivalcoding.pokemon.presentation.pokemon_detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.survivalcoding.pokemon.PokemonApp
import com.survivalcoding.pokemon.data.core.NetworkError
import com.survivalcoding.pokemon.data.core.Result
import com.survivalcoding.pokemon.data.repository.PokemonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class PokemonDetailViewModel(
    private val name: String,
    private val pokemonRepository: PokemonRepository,
) : ViewModel() {
    private val _state = MutableStateFlow(PokemonDetailState())
    val state = _state.asStateFlow()

    // 초기화 후 실행
    init {
        fetchPokemon()
    }

    fun fetchPokemon() {
        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true,
                    errorMessage = null,
                )
            }

            when (val result = pokemonRepository.getPokemon(name)) {
                is Result.Success -> {
                    _state.update {
                        it.copy(
                            pokemon = result.data,
                            isLoading = false,
                        )
                    }
                }

                is Result.Error -> {
                    _state.update {
                        it.copy(
                            errorMessage = result.error.toMessage(),
                            isLoading = false,
                        )
                    }
                }
            }
        }
    }

    private fun NetworkError.toMessage(): String = when (this) {
        NetworkError.NO_INTERNET -> "인터넷 연결을 확인해 주세요"
        NetworkError.SERVER_ERROR -> "서버 오류가 발생했습니다"
        NetworkError.CLIENT_ERROR -> "포켓몬을 찾을 수 없습니다"
        NetworkError.TIMEOUT -> "요청 시간이 초과되었습니다"
        NetworkError.UNKNOWN -> "알 수 없는 오류가 발생했습니다"
    }

}
