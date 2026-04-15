package com.example.simpleapp.feature.auth.presentation.signup

data class SignupUiState(
    val firstName: String = "",
    val lastName: String = "",
    val email: String = "",
    val password: String = "",
    val termsAccepted: Boolean = false,
    val hasSubmitted: Boolean = false
)
