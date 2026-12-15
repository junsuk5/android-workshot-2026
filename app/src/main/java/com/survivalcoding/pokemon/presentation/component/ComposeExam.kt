package com.survivalcoding.pokemon.presentation.component

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

// comp
@Composable
fun Greeting(name: String) {
    Text("Hello $name")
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