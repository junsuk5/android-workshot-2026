package com.survivalcoding.pokemon.data.core

enum class NetworkError {
    NO_INTERNET,    // SocketException
    SERVER_ERROR,   // 5xx
    CLIENT_ERROR,   // 4xx
    TIMEOUT,        // 타임아웃
    UNKNOWN,        // 기타 예외
}
