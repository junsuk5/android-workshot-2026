package com.survivalcoding.pokemon.data.core.di

import com.survivalcoding.pokemon.data.repository.PokemonRepository
import com.survivalcoding.pokemon.data.repository.PokemonRepositoryImpl
import org.koin.dsl.module

val repositoryModule = module {
    single<PokemonRepository> { PokemonRepositoryImpl(get()) }
}