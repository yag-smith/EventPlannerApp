package com.tecsup.eventplannerapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable


private val CorporateLightColorScheme = lightColorScheme(
    primary = PrimaryColor,
    onPrimary = TextOnPrimary,
    primaryContainer = PrimaryContainer,
    onPrimaryContainer = PrimaryDark,

    secondary = SecondaryColor,
    onSecondary = TextOnPrimary,
    secondaryContainer = SurfaceVariant,
    onSecondaryContainer = TextPrimary,

    tertiary = TertiaryColor,
    onTertiary = TextOnPrimary,

    background = BackgroundColor,
    onBackground = TextPrimary,
    surface = SurfaceColor,
    onSurface = TextPrimary,
    surfaceVariant = SurfaceVariant,
    onSurfaceVariant = TextSecondary,

    error = ErrorColor,
    onError = TextOnPrimary,

    outline = SecondaryColor,
    outlineVariant = SurfaceVariant,
    scrim = PrimaryDark.copy(alpha = 0.32f)
)

@Composable
fun EventPlannerAppTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = CorporateLightColorScheme,
        content = content
    )
}
