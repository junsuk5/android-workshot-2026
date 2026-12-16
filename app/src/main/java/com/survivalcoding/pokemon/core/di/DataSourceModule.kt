package com.survivalcoding.pokemon.core.di

import com.survivalcoding.pokemon.data.data_source.FakePokemonDataSource
import com.survivalcoding.pokemon.data.data_source.PokemonDataSource
import com.survivalcoding.pokemon.data.data_source.RemotePokemonDataSource
import org.koin.dsl.module

val dataSourceModule = module {
    single<PokemonDataSource> { FakePokemonDataSource() }
//    single<PokemonDataSource> { RemotePokemonDataSource() }
}