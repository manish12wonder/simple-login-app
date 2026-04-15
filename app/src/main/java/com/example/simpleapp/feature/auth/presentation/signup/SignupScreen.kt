package com.example.simpleapp.feature.auth.presentation.signup

import androidx.compose.foundation.background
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
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.simpleapp.core.designsystem.components.AuthDividerWithText
import com.example.simpleapp.core.designsystem.components.AuthFieldLabel
import com.example.simpleapp.core.designsystem.components.AuthFormContainer
import com.example.simpleapp.core.designsystem.components.AuthHeaderCard
import com.example.simpleapp.core.designsystem.components.AuthPrimaryButton
import com.example.simpleapp.core.designsystem.components.AuthSecondaryButton
import com.example.simpleapp.core.designsystem.components.AuthTermsCheckRow
import com.example.simpleapp.core.designsystem.components.AuthTextField
import com.example.simpleapp.core.designsystem.theme.AuthMutedText
import com.example.simpleapp.core.designsystem.theme.AuthScreenBackground
import com.example.simpleapp.core.designsystem.theme.SimpleAppTheme
import com.example.simpleapp.feature.auth.presentation.common.MAX_PASSWORD_LENGTH
import com.example.simpleapp.feature.auth.presentation.common.validateEmail
import com.example.simpleapp.feature.auth.presentation.common.validatePassword
import com.example.simpleapp.feature.auth.presentation.common.validateRequired

@Composable
fun SignupScreen(
    onSignInInsteadClick: () -> Unit,
    onCreateAccountClick: (String, String, String, String) -> Unit = { _, _, _, _ -> }
) {
    val firstName = rememberSaveable { androidx.compose.runtime.mutableStateOf("") }
    val lastName = rememberSaveable { androidx.compose.runtime.mutableStateOf("") }
    val email = rememberSaveable { androidx.compose.runtime.mutableStateOf("") }
    val password = rememberSaveable { androidx.compose.runtime.mutableStateOf("") }
    val termsAccepted = rememberSaveable { androidx.compose.runtime.mutableStateOf(false) }
    val hasSubmitted = rememberSaveable { androidx.compose.runtime.mutableStateOf(false) }
    val uiState = SignupUiState(
        firstName = firstName.value,
        lastName = lastName.value,
        email = email.value,
        password = password.value,
        termsAccepted = termsAccepted.value,
        hasSubmitted = hasSubmitted.value
    )

    val firstNameError = if (uiState.hasSubmitted) validateRequired(uiState.firstName, "First name") else null
    val lastNameError = if (uiState.hasSubmitted) validateRequired(uiState.lastName, "Last name") else null
    val emailError = if (uiState.hasSubmitted) validateEmail(uiState.email) else null
    val passwordError = if (uiState.hasSubmitted) validatePassword(uiState.password) else null
    val termsError = if (uiState.hasSubmitted && !uiState.termsAccepted) {
        "You must accept terms to continue"
    } else {
        null
    }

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
                title = "Create account",
                subtitle = "Join thousands of teams already using Nexus"
            )

            AuthFormContainer(
                modifier = Modifier.offset(y = (-26).dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        AuthFieldLabel(label = "First Name")
                        AuthTextField(
                            value = uiState.firstName,
                            onValueChange = { firstName.value = it },
                            placeholder = "Alex",
                            errorMessage = firstNameError
                        )
                    }

                    Column(modifier = Modifier.weight(1f)) {
                        AuthFieldLabel(label = "Last Name")
                        AuthTextField(
                            value = uiState.lastName,
                            onValueChange = { lastName.value = it },
                            placeholder = "Morgan",
                            errorMessage = lastNameError
                        )
                    }
                }

                AuthFieldLabel(label = "Work Email")
                AuthTextField(
                    value = uiState.email,
                    onValueChange = { email.value = it },
                    placeholder = "you@company.com",
                    errorMessage = emailError
                )

                AuthFieldLabel(label = "Password")
                AuthTextField(
                    value = uiState.password,
                    onValueChange = { password.value = it.take(MAX_PASSWORD_LENGTH) },
                    placeholder = "Min. 8 characters",
                    isPassword = true,
                    errorMessage = passwordError
                )

                AuthTermsCheckRow(
                    checked = uiState.termsAccepted,
                    onCheckedChange = { termsAccepted.value = it },
                    leadingText = "I agree to the ",
                    emphasisText = "Terms of Service and Privacy Policy",
                    trailingText = ""
                )

                if (termsError != null) {
                    Text(
                        text = termsError,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodyMedium
                    )
                }

                AuthPrimaryButton(
                    text = "Create account",
                    onClick = {
                        hasSubmitted.value = true
                        val submittedState = uiState.copy(hasSubmitted = true)

                        val hasErrors = validateRequired(submittedState.firstName, "First name") != null ||
                            validateRequired(submittedState.lastName, "Last name") != null ||
                            validateEmail(submittedState.email) != null ||
                            validatePassword(submittedState.password) != null ||
                            !submittedState.termsAccepted
                        if (!hasErrors) {
                            onCreateAccountClick(
                                submittedState.firstName,
                                submittedState.lastName,
                                submittedState.email,
                                submittedState.password
                            )
                        }
                    }
                )

                AuthDividerWithText(text = "already have an account?")

                AuthSecondaryButton(
                    text = "Sign in instead",
                    onClick = onSignInInsteadClick
                )

                Text(
                    text = "Form fields are validated on submit to keep the learning flow simple.",
                    color = AuthMutedText,
                    style = MaterialTheme.typography.bodyMedium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 2.dp)
                )
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SignupScreenPreview() {
    SimpleAppTheme {
        SignupScreen(onSignInInsteadClick = {})
    }
}
