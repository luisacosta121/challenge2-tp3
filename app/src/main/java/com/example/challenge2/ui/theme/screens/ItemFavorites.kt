// Kotlin
package com.example.challenge2.ui.theme.screens

import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.challenge2.ui.theme.components.ProductCard

@Composable
fun ItemFavorites(favoriteIndex: Int) {
    LazyColumn(modifier = Modifier.padding(top = 20.dp)) {
        item() {
            ProductCard()
        }
        item() {
            ProductCard()
        }
        item() {
            ProductCard()
        }

    }
}