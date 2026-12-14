package com.survivalcoding.pokemon.data.data_source

import io.ktor.client.HttpClient
import io.ktor.client.engine.mock.MockEngine
import io.ktor.client.engine.mock.respond
import io.ktor.http.HttpHeaders
import io.ktor.http.HttpStatusCode
import io.ktor.http.headersOf
import kotlinx.coroutines.test.runTest
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull

class RemotePokemonDataSourceTest {
    private val eeveeJson = """
        {
          "id": 133,
          "name": "eevee",
          "sprites": {
            "other": {
              "official-artwork": {
                "front_default": "https://example.com/133.png"
              }
            }
          },
          "unknown_field": "무시되어야 함"
        }
    """.trimIndent()

    @Test
    fun `200 응답이면 JSON을 PokemonDto로 파싱한다`() = runTest {
        var requestedUrl = ""
        val client = HttpClient(MockEngine { request ->
            requestedUrl = request.url.toString()
            respond(
                content = eeveeJson,
                status = HttpStatusCode.OK,
                headers = headersOf(HttpHeaders.ContentType, "application/json"),
            )
        })
        val dataSource = RemotePokemonDataSource(client)

        val response = dataSource.getPokemon("eevee")

        assertEquals("https://pokeapi.co/api/v2/pokemon/eevee", requestedUrl)
        assertEquals(200, response.statusCode)
        assertEquals(133, response.body.id)
        assertEquals("eevee", response.body.name)
        assertEquals(
            "https://example.com/133.png",
            response.body.sprites?.other?.officialArtwork?.frontDefault,
        )
    }

    @Test
    fun `404 응답이면 상태 코드를 그대로 전달하고 본문은 파싱하지 않는다`() = runTest {
        val client = HttpClient(MockEngine {
            respond(content = "Not Found", status = HttpStatusCode.NotFound)
        })
        val dataSource = RemotePokemonDataSource(client)

        val response = dataSource.getPokemon("dittooo")

        assertEquals(404, response.statusCode)
        assertNull(response.body.name)
    }
}
