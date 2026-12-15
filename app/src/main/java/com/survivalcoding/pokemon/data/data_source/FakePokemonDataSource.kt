package com.survivalcoding.pokemon.data.data_source

import com.survivalcoding.pokemon.data.dto.PokemonDto
import com.survivalcoding.pokemon.data.dto.PokemonListResponse
import kotlinx.coroutines.delay
import kotlinx.coroutines.withTimeout
import kotlinx.serialization.json.Json
import kotlin.time.Duration.Companion.milliseconds

/**
 * 정상 데이터를 주는 가짜 DataSource.
 * 존재하지 않는 이름("dittooo")은 PokeAPI 처럼 404 를 돌려준다.
 */
class FakePokemonDataSource : PokemonDataSource {
    val pokemons = """{
  "count": 1351,
  "next": "https://pokeapi.co/api/v2/pokemon?offset=20&limit=20",
  "previous": null,
  "results": [
    {
      "name": "bulbasaur",
      "url": "https://pokeapi.co/api/v2/pokemon/1/"
    },
    {
      "name": "ivysaur",
      "url": "https://pokeapi.co/api/v2/pokemon/2/"
    },
    {
      "name": "venusaur",
      "url": "https://pokeapi.co/api/v2/pokemon/3/"
    },
    {
      "name": "charmander",
      "url": "https://pokeapi.co/api/v2/pokemon/4/"
    },
    {
      "name": "charmeleon",
      "url": "https://pokeapi.co/api/v2/pokemon/5/"
    },
    {
      "name": "charizard",
      "url": "https://pokeapi.co/api/v2/pokemon/6/"
    },
    {
      "name": "squirtle",
      "url": "https://pokeapi.co/api/v2/pokemon/7/"
    },
    {
      "name": "wartortle",
      "url": "https://pokeapi.co/api/v2/pokemon/8/"
    },
    {
      "name": "blastoise",
      "url": "https://pokeapi.co/api/v2/pokemon/9/"
    },
    {
      "name": "caterpie",
      "url": "https://pokeapi.co/api/v2/pokemon/10/"
    },
    {
      "name": "metapod",
      "url": "https://pokeapi.co/api/v2/pokemon/11/"
    },
    {
      "name": "butterfree",
      "url": "https://pokeapi.co/api/v2/pokemon/12/"
    },
    {
      "name": "weedle",
      "url": "https://pokeapi.co/api/v2/pokemon/13/"
    },
    {
      "name": "kakuna",
      "url": "https://pokeapi.co/api/v2/pokemon/14/"
    },
    {
      "name": "beedrill",
      "url": "https://pokeapi.co/api/v2/pokemon/15/"
    },
    {
      "name": "pidgey",
      "url": "https://pokeapi.co/api/v2/pokemon/16/"
    },
    {
      "name": "pidgeotto",
      "url": "https://pokeapi.co/api/v2/pokemon/17/"
    },
    {
      "name": "pidgeot",
      "url": "https://pokeapi.co/api/v2/pokemon/18/"
    },
    {
      "name": "rattata",
      "url": "https://pokeapi.co/api/v2/pokemon/19/"
    },
    {
      "name": "raticate",
      "url": "https://pokeapi.co/api/v2/pokemon/20/"
    }
  ]
}"""

    override suspend fun getPokemon(name: String): Response<PokemonDto> {
        if (name == NOT_FOUND_NAME) {
            return Response(statusCode = 404, body = PokemonDto())
        }

        return Response(
            statusCode = 200,
            body = PokemonDto(name = name),
        )
    }

    override suspend fun getPokemons(): Response<PokemonListResponse> {
        delay(2000.milliseconds)

        val pokemons = Json.decodeFromString<PokemonListResponse>(pokemons)

        return Response(
            body = pokemons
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

    override suspend fun getPokemons(): Response<PokemonListResponse> {
        TODO("Not yet implemented")
    }
}

/** 지정한 예외를 던지는 가짜 DataSource (예: SocketException) */
class ErrorPokemonDataSource(
    private val exception: Exception,
) : PokemonDataSource {
    override suspend fun getPokemon(name: String): Response<PokemonDto> {
        throw exception
    }

    override suspend fun getPokemons(): Response<PokemonListResponse> {
        TODO("Not yet implemented")
    }
}

/** 응답이 오지 않아 TimeoutCancellationException 이 발생하는 가짜 DataSource */
class TimeoutPokemonDataSource : PokemonDataSource {
    override suspend fun getPokemon(name: String): Response<PokemonDto> =
        withTimeout(1_000) {
            delay(5_000)
            Response(body = PokemonDto(name = name))
        }

    override suspend fun getPokemons(): Response<PokemonListResponse> {
        TODO("Not yet implemented")
    }
}
