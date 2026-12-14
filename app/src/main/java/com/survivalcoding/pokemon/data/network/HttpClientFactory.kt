package com.survivalcoding.pokemon.data.network

import io.ktor.client.HttpClient
import io.ktor.client.engine.cio.CIO

/**
 * HttpClient 생성을 한 곳에서 담당한다.
 * 엔진, 타임아웃, 로깅 등 공통 설정이 필요해지면 여기에 추가한다.
 */
object HttpClientFactory {
    fun create(): HttpClient {
        return HttpClient(CIO)
    }
}
