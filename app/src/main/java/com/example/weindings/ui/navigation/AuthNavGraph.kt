package com.example.weindings.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.weindings.ui.screens.auth.LoginScreen
import com.example.weindings.ui.screens.auth.RegisterScreen

object AuthDestinations {
    const val LOGIN = "login"
    const val REGISTER = "register"
}

@Composable
fun AuthNavGraph(
    navController: NavHostController,
    onAuthSuccess: () -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = AuthDestinations.LOGIN
    ) {
        composable(AuthDestinations.LOGIN) {
            LoginScreen(
                onLoginSuccess = onAuthSuccess,
                onNavigateToRegister = {
                    navController.navigate(AuthDestinations.REGISTER)
                }
            )
        }
        composable(AuthDestinations.REGISTER) {
            RegisterScreen(
                onRegisterSuccess = onAuthSuccess,
                onNavigateToLogin = {
                    navController.popBackStack()
                }
            )
        }
    }
}
