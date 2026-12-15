package com.survivalcoding.pokemon.presentation.pokemon

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.survivalcoding.pokemon.data.model.Pokemon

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