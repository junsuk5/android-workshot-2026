package com.survivalcoding.pokemon.core.di

import com.survivalcoding.pokemon.data.repository.PokemonRepositoryImpl
import com.survivalcoding.pokemon.domain.repository.PokemonRepository
import com.survivalcoding.pokemon.domain.use_case.GetPokemonsUseCase
import org.koin.dsl.module

val useCaseModule = module {
    single { GetPokemonsUseCase(get()) }
}