package com.example.challenge2

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.example.challenge2.ui.theme.components.AppTopBar
import com.example.challenge2.ui.theme.components.BottomNavigation
import com.example.challenge2.ui.theme.screens.ItemFavorites
import com.example.challenge2.ui.theme.screens.SettingsPage

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MaterialTheme {
                Scaffold(
                    topBar = {
                        AppTopBar("Menu", onMenuClick = {}, onProfileClick = {})
                    },
                    bottomBar = {
                        BottomNavigation()
                    },
                    containerColor = Color.White,
                    modifier = Modifier.fillMaxSize()
                ) { innerPadding ->
                    Box(
                        Modifier
                            .fillMaxSize()
                            .background(Color(0xFFF4EDEB))
                            .padding(innerPadding)
                    ) {
                        //ItemList()
                        //ItemDetail()
                        //ItemFavorites(5)
                        SettingsPage()
                    }
                }
            }
        }
    }
}