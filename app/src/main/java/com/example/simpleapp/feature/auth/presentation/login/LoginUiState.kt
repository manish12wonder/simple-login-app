package com.example.simpleapp.feature.auth.presentation.login

data class LoginUiState(
    val email: String = "",
    val password: String = "",
    val hasSubmitted: Boolean = false
)
