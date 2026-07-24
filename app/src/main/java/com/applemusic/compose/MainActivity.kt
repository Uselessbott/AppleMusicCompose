package com.applemusic.compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.rememberNavController
import com.applemusic.compose.ui.screens.HomeScreen
import com.applemusic.compose.ui.theme.AppleMusicTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            AppleMusicTheme {
                val navController = rememberNavController()
                HomeScreen(navController)
            }
        }
    }
}
