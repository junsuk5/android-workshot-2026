package com.survivalcoding.pokemon.presentation.pokemon

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.survivalcoding.pokemon.domain.model.Pokemon
import org.koin.androidx.compose.koinViewModel

@Composable
fun PokemonRoot(
    modifier: Modifier = Modifier,
    onPokemonClick: (Pokemon) -> Unit = {},
    viewModel: PokemonViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    // 1. 스낵바 상태를 기억하는 객체 생성
    val snackbarHostState = remember { SnackbarHostState() }

    // 1번만 수행하겠다
    LaunchedEffect(viewModel.event) {
        viewModel.event.collect { event ->
            when (event) {
                is PokemonEvent.NavigateDetail -> onPokemonClick(event.pokemon)
                is PokemonEvent.ShowSnack -> {
                    snackbarHostState.showSnackbar(
                        message = event.message,
                        duration = SnackbarDuration.Short
                    )
                }
            }
        }
    }

    Scaffold(
        snackbarHost = {
            SnackbarHost(hostState = snackbarHostState)
        }
    ) {
        Box(
            modifier = modifier
                .fillMaxSize()
                .padding(it),
            contentAlignment = Alignment.Center
        ) {
            if (state.isLoading) {
                Text("로딩 중...")
            } else {
                PokemonScreen(
                    state = state,
                    onAction = { action ->
                        if (action is PokemonAction.OnPokemonClick) {
                            onPokemonClick(action.pokemon)
                        }

                        viewModel.onAction(action)
                    }
                )
            }
        }
    }
}