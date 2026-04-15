package com.example.simpleapp.feature.auth.presentation.common

import android.util.Patterns

const val MAX_PASSWORD_LENGTH = 15

fun validateRequired(value: String, fieldName: String): String? {
    return if (value.isBlank()) "$fieldName is required" else null
}

fun validateEmail(email: String): String? {
    if (email.isBlank()) return "Email is required"
    if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) return "Please enter a valid email"
    return null
}

fun validatePassword(
    password: String,
    minLength: Int = 8,
    maxLength: Int = MAX_PASSWORD_LENGTH
): String? {
    if (password.isBlank()) return "Password is required"
    if (password.length < minLength) return "Password must be at least $minLength characters"
    if (password.length > maxLength) return "Password must be at most $maxLength characters"
    return null
}
