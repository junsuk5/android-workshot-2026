package com.survivalcoding.pokemon.data.repository

import kotlinx.coroutines.test.runTest
import org.junit.Test
import com.survivalcoding.pokemon.data.core.NetworkError
import com.survivalcoding.pokemon.data.core.Result
import com.survivalcoding.pokemon.data.data_source.ErrorPokemonDataSource
import com.survivalcoding.pokemon.data.data_source.FakePokemonDataSource
import com.survivalcoding.pokemon.data.data_source.StatusCodePokemonDataSource
import com.survivalcoding.pokemon.data.data_source.TimeoutPokemonDataSource
import java.net.SocketException
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class PokemonRepositoryImplTest {
    @Test
    fun `포켓몬_검색_성공_시_Success와_데이터가_반환된다`() = runTest {
        // Given: 정상 데이터를 주는 가짜 DataSource
        val repository = PokemonRepositoryImpl(FakePokemonDataSource())

        // When: 포켓몬 검색 호출
        val result = repository.getPokemon("pikachu")

        // Then: Success 여부 및 데이터 값 검증
        assertTrue(result is Result.Success)
        assertEquals("pikachu", result.data.name)
    }

    @Test
    fun `존재하지_않는_포켓몬_검색_시_CLIENT_ERROR가_반환된다`() = runTest {
        // Given: 404를 반환하는 FakeDataSource 준비
        val repository = PokemonRepositoryImpl(FakePokemonDataSource())

        // When: 오타가 난 포켓몬 이름 검색
        val result = repository.getPokemon("dittooo")

        // Then: 실패 타입과 구체적인 에러 검증
        assertTrue(result is Result.Error)
        assertEquals(NetworkError.CLIENT_ERROR, result.error)
    }

    @Test
    fun `서버가_5xx를_반환하면_SERVER_ERROR가_반환된다`() = runTest {
        val repository = PokemonRepositoryImpl(StatusCodePokemonDataSource(500))

        val result = repository.getPokemon("pikachu")

        assertTrue(result is Result.Error)
        assertEquals(NetworkError.SERVER_ERROR, result.error)
    }

    @Test
    fun `네트워크_연결_실패_시_Error와_NO_INTERNET이_반환된다`() = runTest {
        // Given: SocketException을 발생시키는 가짜 DataSource 주입
        val repository = PokemonRepositoryImpl(ErrorPokemonDataSource(SocketException()))

        // When: 포켓몬 검색 호출
        val result = repository.getPokemon("pikachu")

        // Then: Error 여부 및 구체적인 에러 타입(NO_INTERNET) 검증!
        assertTrue(result is Result.Error)
        assertEquals(NetworkError.NO_INTERNET, result.error)
    }

    @Test
    fun `응답_시간이_초과되면_TIMEOUT이_반환된다`() = runTest {
        val repository = PokemonRepositoryImpl(TimeoutPokemonDataSource())

        val result = repository.getPokemon("pikachu")

        assertTrue(result is Result.Error)
        assertEquals(NetworkError.TIMEOUT, result.error)
    }

    @Test
    fun `알_수_없는_예외가_발생하면_UNKNOWN이_반환된다`() = runTest {
        val repository = PokemonRepositoryImpl(ErrorPokemonDataSource(IllegalStateException()))

        val result = repository.getPokemon("pikachu")

        assertTrue(result is Result.Error)
        assertEquals(NetworkError.UNKNOWN, result.error)
    }
}
