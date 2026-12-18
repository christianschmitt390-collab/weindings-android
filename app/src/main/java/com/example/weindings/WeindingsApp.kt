package com.example.weindings

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.navigation.compose.rememberNavController
import com.example.weindings.data.local.TokenManager
import com.example.weindings.ui.navigation.AuthNavGraph
import com.example.weindings.ui.navigation.MainApp

@Composable
fun WeindingsApp(
    tokenManager: TokenManager
) {
    var isLoggedIn = remember { mutableStateOf(tokenManager.isLoggedIn()) }

    if (isLoggedIn.value) {
        MainApp(
            onLogout = {
                tokenManager.clearAllSessionData()
                isLoggedIn.value = false
            }
        )
    } else {
        val authNavController = rememberNavController()
        AuthNavGraph(
            navController = authNavController,
            onAuthSuccess = { isLoggedIn.value = true }
        )
    }
}
