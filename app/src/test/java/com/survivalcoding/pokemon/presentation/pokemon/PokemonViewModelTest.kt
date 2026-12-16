package com.survivalcoding.pokemon.presentation.pokemon

import com.survivalcoding.pokemon.data.data_source.FakePokemonDataSource
import com.survivalcoding.pokemon.data.repository.PokemonRepositoryImpl
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runCurrent
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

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
    fun viewModelLoadingTest() = runTest {
        val fakeDataSource = FakePokemonDataSource()
        val repository = PokemonRepositoryImpl(fakeDataSource)
        val viewModel = PokemonViewModel(repository)

        // init 의 fetchPokemons() 가 시작만 되고, 데이터는 아직 도착하지 않은 시점
        runCurrent()

        assertTrue(viewModel.state.value.isLoading)
        assertTrue(viewModel.state.value.pokemons.isEmpty())
    }

    @Test
    fun viewModelSuccessTest() = runTest {
        val fakeDataSource = FakePokemonDataSource()
        val repository = PokemonRepositoryImpl(fakeDataSource)
        val viewModel = PokemonViewModel(repository)

        // FakePokemonDataSource 의 delay(2000) 까지 모두 끝날 때까지 진행
        advanceUntilIdle()

        val state = viewModel.state.value
        assertFalse(state.isLoading)
        assertEquals(20, state.pokemons.size)
        assertEquals("bulbasaur", state.pokemons.first().name)
    }

}
