package com.example.challenge2.ui.theme.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import androidx.compose.ui.layout.ContentScale

// Definición del color Brown
val Brown = Color(0xFF795548)

@Composable
fun ProductCard() {
    // Conversión exacta de px -> dp para 362px de ancho y 80px de alto
    val widthDp = with(LocalDensity.current) { 362.dp }
    val heightDp = with(LocalDensity.current) { 80.dp }
    val imageWidthDp = 80.dp // ancho exacto en dp como solicitaste

    Box(
        modifier = Modifier.fillMaxWidth(),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .height(heightDp)
                .width(widthDp), // exactamente 362 px de ancho
            shape = RoundedCornerShape(8.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxSize(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Spacer(modifier = Modifier.width(12.dp))

                Surface(
                    modifier = Modifier.size(40.dp),
                    shape = CircleShape,
                    color = Color.Transparent,
                    border = BorderStroke(1.dp, Brown)
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = "1", // valor fijo ejemplo
                            style = MaterialTheme.typography.bodyMedium,
                            color = Brown,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }

                Spacer(modifier = Modifier.width(12.dp))

                Column(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Producto Ejemplo", // valor fijo ejemplo
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1
                    )
                    Text(
                        text = "$99.99", // valor fijo ejemplo
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.Black,
                        maxLines = 1
                    )
                }

                Spacer(modifier = Modifier.width(12.dp))

                AsyncImage(
                    model = "https://laleopolda.com/wp-content/uploads/2024/03/botas-cuero-suela-akira-03-640x800.webp", // misma imagen que ItemList
                    contentDescription = "Producto Ejemplo",
                    modifier = Modifier
                        .width(imageWidthDp)
                        .fillMaxHeight()
                        .clip(RoundedCornerShape(topEnd = 8.dp, bottomEnd = 8.dp)),
                    contentScale = ContentScale.Crop
                )
            }
        }
    }
}
