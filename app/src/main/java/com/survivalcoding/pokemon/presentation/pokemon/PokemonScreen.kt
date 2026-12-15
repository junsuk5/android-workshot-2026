package com.survivalcoding.pokemon.presentation.pokemon

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.survivalcoding.pokemon.data.model.Pokemon

@Composable
fun PokemonRoot(
    modifier: Modifier = Modifier,
    viewModel: PokemonViewModel = viewModel(
        factory = PokemonViewModel.Factory,
    ),
) {
    val pokemons by viewModel.state.collectAsStateWithLifecycle()

    PokemonScreen(
        pokemons = pokemons,
    )
}

@Composable
fun PokemonScreen(
    modifier: Modifier = Modifier,
    pokemons: List<Pokemon>,
) {
    Text("Pokemon Screen : ${pokemons.size}")
}

@Preview(showBackground = true)
@Composable
private fun PokemonScreenPreview() {
    PokemonScreen(
        pokemons = emptyList()
    )
}