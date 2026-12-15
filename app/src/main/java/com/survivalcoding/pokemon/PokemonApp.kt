package com.survivalcoding.pokemon

import android.app.Application
import com.survivalcoding.pokemon.data.data_source.FakePokemonDataSource
import com.survivalcoding.pokemon.data.data_source.PokemonDataSource
import com.survivalcoding.pokemon.data.repository.PokemonRepository
import com.survivalcoding.pokemon.data.repository.PokemonRepositoryImpl

class PokemonApp : Application() {
    val pokemonRepository: PokemonRepository by lazy {
        PokemonRepositoryImpl(dataSource)
    }

    private val dataSource: PokemonDataSource by lazy {
        FakePokemonDataSource()
    }
}