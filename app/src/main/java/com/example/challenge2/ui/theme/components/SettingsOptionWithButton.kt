package com.example.challenge2.ui.theme.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

@Composable
fun SettingsOptionWithButton(text: String) {
    Row(
        modifier = Modifier.width(350.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(text)
        Icon(
            painter = painterResource(id = com.example.challenge2.R.drawable.ic_button),
            contentDescription = null,
            modifier = Modifier.size(24.dp),
            tint = Color.Unspecified
        )
    }
}