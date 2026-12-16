package com.survivalcoding.pokemon.data.repository

import com.survivalcoding.pokemon.core.NetworkError
import com.survivalcoding.pokemon.core.Result
import com.survivalcoding.pokemon.data.data_source.PokemonDataSource
import com.survivalcoding.pokemon.data.mapper.toModel
import com.survivalcoding.pokemon.domain.model.Pokemon
import com.survivalcoding.pokemon.domain.repository.PokemonRepository
import kotlinx.coroutines.TimeoutCancellationException
import java.net.SocketException

class PokemonRepositoryImpl(
    private val dataSource: PokemonDataSource,
) : PokemonRepository {

    override suspend fun getPokemons(): List<Pokemon> {
        val response = dataSource.getPokemons()

        if (!response.isSuccessful) {
            return emptyList()
        }

        return response.body.results
            ?.map { dto -> dto.toModel() } ?: emptyList()
    }

    override suspend fun getPokemon(name: String): Result<Pokemon, NetworkError> {
        return try {
            val response = dataSource.getPokemon(name)

            // HTTP 상태 코드 체크 (예: 404 Not Found)
            if (!response.isSuccessful) {
                return Result.Error(
                    if (response.statusCode in 500..599) NetworkError.SERVER_ERROR
                    else NetworkError.CLIENT_ERROR
                )
            }

            // DTO -> Model 변환 후 성공 리턴
            Result.Success(response.body.toModel())
        } catch (e: SocketException) {
            Result.Error(NetworkError.NO_INTERNET)
        } catch (e: TimeoutCancellationException) {
            Result.Error(NetworkError.TIMEOUT)
        } catch (e: Exception) {
            Result.Error(NetworkError.UNKNOWN)
        }
    }
}
