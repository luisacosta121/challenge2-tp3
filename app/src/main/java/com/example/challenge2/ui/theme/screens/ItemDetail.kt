// Kotlin
package com.example.challenge2.ui.theme.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import com.example.challenge2.ui.theme.components.DropDownMenu

@Composable
fun ItemDetail() {

    Column {
        DropDownMenu("Select Size", "Size")

        DropDownMenu("Count of Producy", "Count", (1..5).toList())
    }


}
