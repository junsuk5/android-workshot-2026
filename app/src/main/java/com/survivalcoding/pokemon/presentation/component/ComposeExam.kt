package com.survivalcoding.pokemon.presentation.component

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.survivalcoding.pokemon.data.model.Pokemon


@Composable
fun Counter(
    count: Int,
    onClick: () -> Unit,
) {

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Count: $count",
            style = MaterialTheme.typography.bodyLarge,
        )

        Button(
            onClick = {
                onClick()
            }
        ) {
            Text("Increment")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun CounterPreview() {
    var counter by rememberSaveable { mutableStateOf(0) }

    Counter(
        count = counter,
        onClick = {
            counter++
        }
    )
}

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

