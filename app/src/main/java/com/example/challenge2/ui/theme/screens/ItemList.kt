package com.example.challenge2.ui.theme.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.challenge2.ui.theme.components.Brown
import com.example.challenge2.ui.theme.components.BuyButton

private data class Product(
    val title: String,
    val price: String,
    val description: String,
    val imageUrl: String
)

@Composable
fun ItemList() {
    val products = List(10) { index ->
        Product(
            title = "Leather boots",
            price = "27,5 $",
            description = "Great warm shoes from the artificial leather. You can buy this model only in our shop",
            imageUrl = "https://laleopolda.com/wp-content/uploads/2024/03/botas-cuero-suela-akira-03-640x800.webp"
        )
    }

    LazyColumn(
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(products) { product ->
            ProductCard(product = product)
        }
    }
}

@Composable
private fun ProductCard(product: Product) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
    ) {
        // Imagen superior
        AsyncImage(
            model = product.imageUrl,
            contentDescription = product.title,
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(topStart = 24.dp, topEnd = 24.dp))
                .aspectRatio(16f / 11f),
            contentScale = ContentScale.Crop
        )

        // Contenido
        Column(modifier = Modifier.padding(16.dp)) {
            Text(
                text = product.title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = product.price,
                style = MaterialTheme.typography.bodyMedium,
                color = Color.Black
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = product.description,
                style = MaterialTheme.typography.bodyMedium,
                color = Color(0xFF5F6368)
            )
            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                OutlinedButton(
                    onClick = { /* TODO: add to favourite */ },
                    shape = RoundedCornerShape(24.dp),
                    border = BorderStroke(1.dp, Brown),
                    colors = ButtonDefaults.outlinedButtonColors(contentColor = Brown)
                ) {
                    Text("Add to favourite")
                }

                BuyButton()

            }
        }
    }
}