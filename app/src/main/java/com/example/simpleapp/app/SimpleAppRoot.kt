package com.example.simpleapp.app

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.simpleapp.feature.auth.presentation.login.LoginScreen
import com.example.simpleapp.feature.auth.presentation.signup.SignupScreen

@Composable
fun SimpleAppRoot(modifier: Modifier = Modifier) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AuthRoute.Login.route,
        modifier = modifier.fillMaxSize()
    ) {
        composable(AuthRoute.Login.route) {
            LoginScreen(
                onSignupClick = { navController.navigate(AuthRoute.Signup.route) }
            )
        }
        composable(AuthRoute.Signup.route) {
            SignupScreen(
                onSignInInsteadClick = { navController.popBackStack() }
            )
        }
    }
}
