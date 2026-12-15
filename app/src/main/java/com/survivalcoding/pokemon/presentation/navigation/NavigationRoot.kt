package com.survivalcoding.pokemon.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.navigation3.rememberViewModelStoreNavEntryDecorator
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.runtime.rememberNavBackStack
import androidx.navigation3.runtime.rememberSaveableStateHolderNavEntryDecorator
import androidx.navigation3.ui.NavDisplay
import com.survivalcoding.pokemon.presentation.pokemon.PokemonRoot
import com.survivalcoding.pokemon.presentation.pokemon_detail.PokemonDetailScreen

@Composable
fun NavigationRoot(
    modifier: Modifier = Modifier,
) {
    // 백스택: 시작 화면은 포켓몬 목록
    val backStack = rememberNavBackStack(Route.PokemonList)

    NavDisplay(
        modifier = modifier,
        backStack = backStack,
        onBack = { backStack.removeLastOrNull() },
        entryDecorators = listOf(
            rememberSaveableStateHolderNavEntryDecorator(),
            // 화면(entry)마다 ViewModel 을 따로 관리
            rememberViewModelStoreNavEntryDecorator(),
        ),
        entryProvider = entryProvider {
            entry<Route.PokemonList> {
                PokemonRoot(
                    onPokemonClick = { pokemon ->
                        backStack.add(
                            Route.PokemonDetail(
                                name = pokemon.name,
                                imageUrl = pokemon.imageUrl,
                            )
                        )
                    },
                )
            }
            entry<Route.PokemonDetail> { key ->
                PokemonDetailScreen(
                    name = key.name,
                    imageUrl = key.imageUrl,
                    onBackClick = { backStack.removeLastOrNull() },
                )
            }
        },
    )
}
