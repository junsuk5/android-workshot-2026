package com.survivalcoding.pokemon.presentation.pokemon

import com.survivalcoding.pokemon.data.data_source.FakePokemonDataSource
import com.survivalcoding.pokemon.data.repository.PokemonRepositoryImpl
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals

class PokemonViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun viewModelSuccessTest() = runTest {
        val fakeDataSource = FakePokemonDataSource()
        val repository = PokemonRepositoryImpl(fakeDataSource)
        val viewModel = PokemonViewModel(repository)

        viewModel.onSearchPokemon("eevee")

        advanceUntilIdle()

        assertEquals("eevee", viewModel.state.value?.name)
    }

    @Test
    fun viewModelFailureTest() = runTest {
        val fakeDataSource = FakePokemonDataSource()
        val repository = PokemonRepositoryImpl(fakeDataSource)
        val viewModel = PokemonViewModel(repository)

        viewModel.onSearchPokemon(FakePokemonDataSource.NOT_FOUND_NAME)

        advanceUntilIdle()

        assertEquals(null, viewModel.state.value?.name)
    }

}