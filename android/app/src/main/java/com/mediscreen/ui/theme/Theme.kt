package com.mediscreen.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

/**
 * Light color scheme matching the web app's design.
 */
private val LightColorScheme = lightColorScheme(
    primary = Primary600,
    onPrimary = Gray50,
    primaryContainer = Primary100,
    onPrimaryContainer = Primary900,
    
    secondary = Primary500,
    onSecondary = Gray50,
    secondaryContainer = Primary50,
    onSecondaryContainer = Primary800,
    
    tertiary = Success500,
    onTertiary = Gray50,
    tertiaryContainer = Success50,
    onTertiaryContainer = Success700,
    
    error = Danger500,
    onError = Gray50,
    errorContainer = Danger50,
    onErrorContainer = Danger700,
    
    background = Gray50,
    onBackground = Gray800,
    
    surface = Gray50,
    onSurface = Gray800,
    surfaceVariant = Gray100,
    onSurfaceVariant = Gray600,
    
    outline = Gray300,
    outlineVariant = Gray200
)

/**
 * Dark color scheme for dark mode support.
 */
private val DarkColorScheme = darkColorScheme(
    primary = Primary400,
    onPrimary = Primary900,
    primaryContainer = Primary700,
    onPrimaryContainer = Primary100,
    
    secondary = Primary300,
    onSecondary = Primary900,
    secondaryContainer = Primary800,
    onSecondaryContainer = Primary100,
    
    tertiary = Success400,
    onTertiary = Success900,
    tertiaryContainer = Success700,
    onTertiaryContainer = Success100,
    
    error = Danger400,
    onError = Danger900,
    errorContainer = Danger700,
    onErrorContainer = Danger100,
    
    background = Gray900,
    onBackground = Gray100,
    
    surface = Gray900,
    onSurface = Gray100,
    surfaceVariant = Gray800,
    onSurfaceVariant = Gray400,
    
    outline = Gray600,
    outlineVariant = Gray700
)

// Note: Success400, Success900, Danger400, Danger900 are now defined in Color.kt

/**
 * MediScreen app theme.
 * Supports both light and dark modes.
 */
@Composable
fun MediScreenTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.primary.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
