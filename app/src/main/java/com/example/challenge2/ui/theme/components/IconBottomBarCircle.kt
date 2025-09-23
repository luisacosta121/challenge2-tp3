package com.example.challenge2.ui.theme.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun RowScope.IconBottomBarCircle(
    iconRes: Int,
    circleColor: Color,
    tint: Color = Color.White,
    label: String = "",
    offsetY: Dp = (-12).dp
) {
    Column(
        modifier = Modifier
            .weight(1f)
            .offset(y = offsetY),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(circleColor, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = iconRes),
                contentDescription = label,
                tint = tint,
                modifier = Modifier.size(24.dp)
            )
        }
        if (label.isNotEmpty()) {
            Text(
                text = label,
                fontSize = 12.sp,
                color = circleColor
            )
        }
    }
}
