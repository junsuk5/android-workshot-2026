package com.survivalcoding.pokemon.presentation.component

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.survivalcoding.pokemon.data.model.Pokemon

// comp
@Composable
fun Greeting(name: String) {
    Text("Hello $name")
}

@Composable
fun PokemonCard(pokemon: Pokemon) {
    Column {
        Text(pokemon.name)
        Text(pokemon.imageUrl)
    }
}

@Preview(showBackground = true)
@Composable
private fun PokemonCardPreview() {
    PokemonCard(
        pokemon = Pokemon(
            name = "eevee",
            imageUrl = "몰라"
        )
    )
}

// prev
@Preview(showBackground = true)
@Composable
private fun GreetingPreview() {
    Greeting("홍길동")
}


// prev
@Preview(showBackground = true)
@Composable
private fun GreetingPreview2() {
    Greeting("한석봉")
}