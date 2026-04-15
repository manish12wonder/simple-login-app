package com.example.simpleapp.core.designsystem.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = AuthPrimaryBlue,
    onPrimary = AuthTitleText,
    secondary = AuthPrimaryBlueDark,
    background = AuthScreenBackground,
    onBackground = AuthBodyText,
    surface = AuthCardBackground,
    onSurface = AuthBodyText,
    error = AuthError
)

private val DarkColorScheme = darkColorScheme(
    primary = AuthPrimaryBlue,
    onPrimary = AuthTitleText,
    secondary = AuthPrimaryBlueDark,
    background = ColorTokens.DarkBackground,
    onBackground = ColorTokens.DarkOnBackground,
    surface = ColorTokens.DarkSurface,
    onSurface = ColorTokens.DarkOnSurface,
    error = AuthError
)

private object ColorTokens {
    val DarkBackground = androidx.compose.ui.graphics.Color(0xFF101521)
    val DarkOnBackground = androidx.compose.ui.graphics.Color(0xFFE5EAF3)
    val DarkSurface = androidx.compose.ui.graphics.Color(0xFF151D2B)
    val DarkOnSurface = androidx.compose.ui.graphics.Color(0xFFE5EAF3)
}

@Composable
fun SimpleAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
