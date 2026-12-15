package com.survivalcoding.pokemon.presentation.pokemon

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun PokemonScreen(
    modifier: Modifier = Modifier,
    viewModel: PokemonViewModel = viewModel(
        factory = PokemonViewModel.Factory,
    )
) {
    Text("Pokemon Screen")
}

@Preview(showBackground = true)
@Composable
private fun PokemonScreenPreview() {
    PokemonScreen()
}