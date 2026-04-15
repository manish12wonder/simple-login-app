package com.example.simpleapp.feature.auth.presentation.login

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.simpleapp.core.designsystem.components.AuthDividerWithText
import com.example.simpleapp.core.designsystem.components.AuthFieldLabel
import com.example.simpleapp.core.designsystem.components.AuthFormContainer
import com.example.simpleapp.core.designsystem.components.AuthHeaderCard
import com.example.simpleapp.core.designsystem.components.AuthPrimaryButton
import com.example.simpleapp.core.designsystem.components.AuthSecondaryButton
import com.example.simpleapp.core.designsystem.components.AuthTextField
import com.example.simpleapp.core.designsystem.components.GoogleBadge
import com.example.simpleapp.core.designsystem.theme.AuthBodyText
import com.example.simpleapp.core.designsystem.theme.AuthLinkText
import com.example.simpleapp.core.designsystem.theme.AuthMutedText
import com.example.simpleapp.core.designsystem.theme.AuthScreenBackground
import com.example.simpleapp.core.designsystem.theme.SimpleAppTheme
import com.example.simpleapp.feature.auth.presentation.common.MAX_PASSWORD_LENGTH
import com.example.simpleapp.feature.auth.presentation.common.validateEmail
import com.example.simpleapp.feature.auth.presentation.common.validatePassword

@Composable
fun LoginScreen(
    onSignupClick: () -> Unit,
    onSignInClick: (String, String) -> Unit = { _, _ -> },
    onForgotPasswordClick: () -> Unit = {},
    onGoogleSignInClick: () -> Unit = {}
) {
    val email = rememberSaveable { androidx.compose.runtime.mutableStateOf("") }
    val password = rememberSaveable { androidx.compose.runtime.mutableStateOf("") }
    val hasSubmitted = rememberSaveable { androidx.compose.runtime.mutableStateOf(false) }
    val uiState = LoginUiState(
        email = email.value,
        password = password.value,
        hasSubmitted = hasSubmitted.value
    )

    val emailError = if (uiState.hasSubmitted) validateEmail(uiState.email) else null
    val passwordError = if (uiState.hasSubmitted) validatePassword(uiState.password) else null

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(AuthScreenBackground)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
        ) {
            AuthHeaderCard(
                title = "Welcome back",
                subtitle = "Sign in to continue to your workspace"
            )

            AuthFormContainer(
                modifier = Modifier.offset(y = (-26).dp)
            ) {
                AuthFieldLabel(label = "Email Address")
                AuthTextField(
                    value = uiState.email,
                    onValueChange = { email.value = it },
                    placeholder = "you@example.com",
                    errorMessage = emailError
                )

                AuthFieldLabel(label = "Password")
                AuthTextField(
                    value = uiState.password,
                    onValueChange = { password.value = it.take(MAX_PASSWORD_LENGTH) },
                    placeholder = "********",
                    isPassword = true,
                    errorMessage = passwordError
                )

                Text(
                    text = "Forgot password?",
                    color = AuthLinkText,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Medium,
                    modifier = Modifier
                        .align(Alignment.End)
                        .clickable(onClick = onForgotPasswordClick)
                )

                AuthPrimaryButton(
                    text = "Sign in",
                    onClick = {
                        hasSubmitted.value = true
                        val submittedState = uiState.copy(hasSubmitted = true)

                        val hasErrors = validateEmail(submittedState.email) != null ||
                            validatePassword(submittedState.password) != null
                        if (!hasErrors) {
                            onSignInClick(submittedState.email, submittedState.password)
                        }
                    }
                )

                AuthDividerWithText(text = "or continue with")

                AuthSecondaryButton(
                    text = "Continue with Google",
                    onClick = onGoogleSignInClick,
                    leadingContent = { GoogleBadge() }
                )

                Text(
                    text = "By continuing, you agree to our Terms and Privacy Policy",
                    color = AuthMutedText,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp)
                )

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 6.dp),
                    horizontalArrangement = Arrangement.Center
                ) {
                    Text(
                        text = "Don't have an account?",
                        color = AuthBodyText,
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = " Create account",
                        color = AuthLinkText,
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.clickable(onClick = onSignupClick)
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun LoginScreenPreview() {
    SimpleAppTheme {
        LoginScreen(onSignupClick = {})
    }
}
