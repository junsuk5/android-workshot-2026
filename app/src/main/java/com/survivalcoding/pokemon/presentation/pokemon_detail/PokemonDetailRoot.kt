package com.survivalcoding.pokemon.presentation.pokemon_detail

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import org.koin.androidx.compose.koinViewModel
import org.koin.core.parameter.parametersOf

@Composable
fun PokemonDetailRoot(
    name: String,
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit = {},
    viewModel: PokemonDetailViewModel = koinViewModel { parametersOf(name) },
) {
    val state by viewModel.state.collectAsStateWithLifecycle()

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        val pokemon = state.pokemon
        when {
            state.isLoading -> Text("로딩 중...")
            state.errorMessage != null -> Text(state.errorMessage!!)
            pokemon != null -> PokemonDetailScreen(
                name = pokemon.name,
                imageUrl = pokemon.imageUrl,
                onBackClick = onBackClick,
            )
        }
    }
}
