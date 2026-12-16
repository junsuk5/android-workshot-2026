package com.survivalcoding.pokemon.presentation.pokemon

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.survivalcoding.pokemon.data.model.Pokemon
import com.survivalcoding.pokemon.presentation.component.PokemonCard

@Composable
fun PokemonScreen(
    modifier: Modifier = Modifier,
    state: PokemonState,
    onPokemonClick: (Pokemon) -> Unit = {},
    onChangeQuery: (String) -> Unit = {},
    onSearchClick: () -> Unit = {},
) {
    Box(
        modifier = modifier
            .safeContentPadding()
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Column {
            Row {
                TextField(
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("입력해 주세요") },
                    label = { Text("Label") },
                    value = state.query,
                    onValueChange = {
                        onChangeQuery(it)
                    }
                )

                Button(
                    onClick = {
                        onSearchClick()
                    }
                ) {
                    Text("검색")
                }
            }

            LazyVerticalGrid(
                modifier = Modifier.fillMaxSize(),
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                contentPadding = PaddingValues(16.dp)
            ) {
                items(
                    items = state.pokemons,
                ) {
                    PokemonCard(
                        pokemon = it,
                        onClick = { onPokemonClick(it) },
                    )
                }
            }
        }

        if (state.pokemons.isEmpty()) {
            Text(
                text = "데이터가 없습니다",
                style = TextStyle(
                    fontSize = 24.sp,
                )
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun PokemonScreenPreview() {
    PokemonScreen(
        state = PokemonState()
    )
}

@Preview(showBackground = true)
@Composable
private fun PokemonScreenPreview2() {
    PokemonScreen(
        state = PokemonState(
            pokemons = listOf(
                Pokemon(
                    name = "eevee",
                    imageUrl = "",
                ),
                Pokemon(
                    name = "홍길동",
                    imageUrl = "",
                ),
                Pokemon(
                    name = "한석봉",
                    imageUrl = "",
                ),
            )
        )
    )
}