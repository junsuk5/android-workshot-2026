package com.survivalcoding.pokemon.data.data_source

import kotlinx.coroutines.delay
import kotlinx.coroutines.withTimeout
import com.survivalcoding.pokemon.data.dto.PokemonDto

/**
 * 정상 데이터를 주는 가짜 DataSource.
 * 존재하지 않는 이름("dittooo")은 PokeAPI 처럼 404 를 돌려준다.
 */
class FakePokemonDataSource : PokemonDataSource {
    override suspend fun getPokemon(name: String): Response<PokemonDto> {
        if (name == NOT_FOUND_NAME) {
            return Response(statusCode = 404, body = PokemonDto())
        }

        return Response(
            statusCode = 200,
            body = PokemonDto(name = name),
        )
    }

    companion object {
        const val NOT_FOUND_NAME = "dittooo"
    }
}

/** 지정한 HTTP 상태 코드를 그대로 돌려주는 가짜 DataSource (예: 500) */
class StatusCodePokemonDataSource(
    private val statusCode: Int,
) : PokemonDataSource {
    override suspend fun getPokemon(name: String): Response<PokemonDto> =
        Response(statusCode = statusCode, body = PokemonDto())
}

/** 지정한 예외를 던지는 가짜 DataSource (예: SocketException) */
class ErrorPokemonDataSource(
    private val exception: Exception,
) : PokemonDataSource {
    override suspend fun getPokemon(name: String): Response<PokemonDto> {
        throw exception
    }
}

/** 응답이 오지 않아 TimeoutCancellationException 이 발생하는 가짜 DataSource */
class TimeoutPokemonDataSource : PokemonDataSource {
    override suspend fun getPokemon(name: String): Response<PokemonDto> =
        withTimeout(1_000) {
            delay(5_000)
            Response(body = PokemonDto(name = name))
        }
}
