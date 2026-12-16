package com.survivalcoding.pokemon

import android.app.Application
import com.survivalcoding.pokemon.core.di.dataSourceModule
import com.survivalcoding.pokemon.core.di.repositoryModule
import com.survivalcoding.pokemon.core.di.useCaseModule
import com.survivalcoding.pokemon.core.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class PokemonApp : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidLogger()
            androidContext(this@PokemonApp)

            modules(
                dataSourceModule,
                repositoryModule,
                viewModelModule,
                useCaseModule,
            )
        }
    }
}