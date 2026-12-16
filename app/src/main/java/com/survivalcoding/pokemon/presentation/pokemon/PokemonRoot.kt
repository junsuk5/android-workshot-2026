package com.survivalcoding.pokemon.presentation.pokemon

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.survivalcoding.pokemon.data.model.Pokemon
import org.koin.androidx.compose.koinViewModel

@Composable
fun PokemonRoot(
    modifier: Modifier = Modifier,
    onPokemonClick: (Pokemon) -> Unit = {},
    viewModel: PokemonViewModel = koinViewModel(),
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Box(
        modifier = modifier.fillMaxSize(),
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