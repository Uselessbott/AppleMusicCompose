package com.applemusic.compose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LibraryMusic
import androidx.compose.material.icons.filled.Radio
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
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
                var selected by remember { mutableIntStateOf(0) }

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        NavigationBar {

                            NavigationBarItem(
                                selected = selected == 0,
                                onClick = { selected = 0 },
                                icon = { Icon(Icons.Default.Home, null) },
                                label = { Text("Home") }
                            )

                            NavigationBarItem(
                                selected = selected == 1,
                                onClick = { selected = 1 },
                                icon = { Icon(Icons.Default.Explore, null) },
                                label = { Text("Browse") }
                            )

                            NavigationBarItem(
                                selected = selected == 2,
                                onClick = { selected = 2 },
                                icon = { Icon(Icons.Default.Radio, null) },
                                label = { Text("Radio") }
                            )

                            NavigationBarItem(
                                selected = selected == 3,
                                onClick = { selected = 3 },
                                icon = { Icon(Icons.Default.LibraryMusic, null) },
                                label = { Text("Library") }
                            )

                            NavigationBarItem(
                                selected = selected == 4,
                                onClick = { selected = 4 },
                                icon = { Icon(Icons.Default.Search, null) },
                                label = { Text("Search") }
                            )
                        }
                    }
                ) { _ ->
                    HomeScreen(navController)
                }
            }
        }
    }
}
