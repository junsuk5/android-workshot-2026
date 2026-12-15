package com.survivalcoding.pokemon.presentation.navigation

import androidx.navigation3.runtime.NavKey
import kotlinx.serialization.Serializable

sealed interface Route : NavKey {
    // 포켓몬 목록 화면
    @Serializable
    data object PokemonList : Route

    // 포켓몬 상세 화면 (이름, 이미지 주소를 전달 받음)
    @Serializable
    data class PokemonDetail(
        val name: String,
        val imageUrl: String,
    ) : Route
}
