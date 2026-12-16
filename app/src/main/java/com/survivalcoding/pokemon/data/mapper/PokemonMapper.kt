package com.survivalcoding.pokemon.data.mapper

import com.survivalcoding.pokemon.data.dto.PokemonDto
import com.survivalcoding.pokemon.data.dto.PokemonResultDto
import com.survivalcoding.pokemon.domain.model.Pokemon

fun PokemonDto.toModel(): Pokemon {
    return Pokemon(
        name = name ?: "Unknown",
        imageUrl = sprites?.other
            ?.officialArtwork
            ?.frontDefault
            ?: "Unknown",
    )
}

fun PokemonResultDto.toModel(): Pokemon {
    // 목록 API 의 url 은 이미지가 아닌 상세 API 주소이므로 ID 만 추출한다
    // "https://pokeapi.co/api/v2/pokemon/1/" -> "1"
    val id = url?.trimEnd('/')?.substringAfterLast('/')
    return Pokemon(
        name = name ?: "Unknown",
        imageUrl = id?.let { "$OFFICIAL_ARTWORK_BASE_URL/$it.png" } ?: "",
    )
}

private const val OFFICIAL_ARTWORK_BASE_URL =
    "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/other/official-artwork"