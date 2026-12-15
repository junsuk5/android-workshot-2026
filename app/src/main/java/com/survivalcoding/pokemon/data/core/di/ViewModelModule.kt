package com.survivalcoding.pokemon.data.core.di

import com.survivalcoding.pokemon.presentation.pokemon.PokemonViewModel
import com.survivalcoding.pokemon.presentation.pokemon_detail.PokemonDetailViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
//    viewModel { PokemonViewModel(get()) }

    viewModelOf(::PokemonViewModel)
    viewModelOf(::PokemonDetailViewModel)
}