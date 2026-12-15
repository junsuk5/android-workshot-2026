package com.survivalcoding.pokemon.data.mapper

import com.survivalcoding.pokemon.data.dto.PokemonDto
import com.survivalcoding.pokemon.data.dto.PokemonResultDto
import com.survivalcoding.pokemon.data.model.Pokemon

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
    return Pokemon(
        name = name ?: "Unknown",
        imageUrl = url ?: "",
    )
}