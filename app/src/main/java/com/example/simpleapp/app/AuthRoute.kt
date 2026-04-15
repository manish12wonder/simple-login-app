package com.example.simpleapp.app

sealed class AuthRoute(val route: String) {
    data object Login : AuthRoute("login")
    data object Signup : AuthRoute("signup")
}
