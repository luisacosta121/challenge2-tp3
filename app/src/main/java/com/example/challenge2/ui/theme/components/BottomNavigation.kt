package com.example.challenge2.ui.theme.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.challenge2.R



@Composable
fun BottomNavigation(modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .background(Color.White)
            .padding(30.dp)
            .height(75.dp)
    )
    {
        IconBottomBar(R.drawable.ic_home, Color(0xFF9A4521), label = "Product")
        IconBottomBar(R.drawable.ic_search, Color(0xFF9DB2CE), label = "Search")
        IconBottomBarCircle(
            R.drawable.ic_shop,
            circleColor = Color(0xFF9A4521),
            offsetY = (-20).dp
        )
        IconBottomBar(R.drawable.ic_bag, Color(0xFF9DB2CE), label = "Cart")
        IconBottomBar(R.drawable.ic_user, Color(0xFF9DB2CE), label = "Profile")


        





    }
}

