package com.example.weindings

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.weindings.ui.navigation.BottomNavBar
import com.example.weindings.ui.navigation.Screen
import com.example.weindings.ui.screens.DiscoverScreen
import com.example.weindings.ui.screens.FavoritesScreen
import com.example.weindings.ui.screens.ProfileScreen

@Composable
fun WeindingsApp() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = { BottomNavBar(navController) }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Discover.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Discover.route) { DiscoverScreen() }
            composable(Screen.Favorites.route) { FavoritesScreen() }
            composable(Screen.Profile.route) { ProfileScreen() }
        }
    }
}
