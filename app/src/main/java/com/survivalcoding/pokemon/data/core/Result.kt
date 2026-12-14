package com.survivalcoding.pokemon.data.core

/**
 * 성공(데이터) 또는 실패(에러) 중 하나를 담는 결과 타입.
 *
 * sealed interface 라서 서브타입이 Success / Error 로 봉인되고,
 * when 으로 분기하면 컴파일러가 모든 케이스 처리를 강제한다.
 */
sealed interface Result<out D, out E> {
    data class Success<out D>(val data: D) : Result<D, Nothing>
    data class Error<out E>(val error: E) : Result<Nothing, E>
}
