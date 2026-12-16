package com.survivalcoding.pokemon.data.data_source

import com.survivalcoding.pokemon.data.dto.PokemonDto
import com.survivalcoding.pokemon.data.dto.PokemonListResponse
import com.survivalcoding.pokemon.data.network.HttpClientFactory
import io.ktor.client.HttpClient
import io.ktor.client.request.get
import io.ktor.client.statement.bodyAsText
import io.ktor.http.isSuccess
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.json.Json
import java.net.SocketException
import java.nio.channels.UnresolvedAddressException

/**
 * PokeAPI 에서 실제로 데이터를 가져오는 DataSource.
 *
 * HttpClient 를 생성자로 받기 때문에 테스트에서는 MockEngine 을 넣을 수 있다.
 */
class RemotePokemonDataSource(
    private val client: HttpClient = HttpClientFactory.create(),
) : PokemonDataSource {

    override suspend fun getPokemon(name: String): Response<PokemonDto> {
        try {
            // 네트워크 작업은 IO 디스패처에서 수행
            return withContext(Dispatchers.IO) {
                val response = client.get("$BASE_URL/pokemon/$name")

                // 404 등 실패 응답의 본문은 JSON 이 아니므로(예: "Not Found") 파싱하지 않는다
                val body = if (response.status.isSuccess()) {
                    json.decodeFromString<PokemonDto>(response.bodyAsText())
                } else {
                    PokemonDto()
                }

                Response(
                    statusCode = response.status.value,
                    headers = response.headers.entries()
                        .associate { (key, values) -> key to values.joinToString(",") },
                    body = body,
                )
            }
        } catch (e: UnresolvedAddressException) {
            // 인터넷이 끊기면 DNS 조회부터 실패한다 -> Repository 에서 NO_INTERNET 처리
            throw SocketException("호스트를 찾을 수 없습니다: ${e.message}")
        }
    }

    override suspend fun getPokemons(): Response<PokemonListResponse> {
        val response = client.get("$BASE_URL/pokemon?limit=20")

        val body = if (response.status.isSuccess()) {
            json.decodeFromString<PokemonListResponse>(response.bodyAsText())
        } else {
            PokemonListResponse()
        }

        return Response(
            statusCode = response.status.value,
            headers = response.headers.entries()
                .associate { (key, values) -> key to values.joinToString(",") },
            body = body,
        )
    }

    companion object {
        private const val BASE_URL = "https://pokeapi.co/api/v2"

        // PokeAPI 에 필드가 추가돼도 파싱이 깨지지 않도록 모르는 키는 무시
        private val json = Json { ignoreUnknownKeys = true }
    }
}
