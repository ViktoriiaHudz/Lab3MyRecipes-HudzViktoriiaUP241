
package com.example.lab3.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val YellowLightScheme = lightColorScheme(
    primary = Color(0xFFE8B84F),
    onPrimary = Color(0xFF3D2C12),

    secondary = Color(0xFFF4D477),
    onSecondary = Color(0xFF493716),

    tertiary = Color(0xFFB98242),

    background = Color(0xFFFFF8E8),
    onBackground = Color(0xFF59452D),

    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF59452D),

    surfaceVariant = Color(0xFFFFF0CD),
    onSurfaceVariant = Color(0xFF796344),

    outline = Color(0xFFE6D5B3),

    error = Color(0xFFBA4545)
)

private val YellowDarkScheme = darkColorScheme(
    primary = Color(0xFFF4D477),
    onPrimary = Color(0xFF3D2C12),

    secondary = Color(0xFFE8B84F),
    onSecondary = Color(0xFF3D2C12),

    background = Color(0xFF28231B),
    onBackground = Color(0xFFFFF2D8),

    surface = Color(0xFF393126),
    onSurface = Color(0xFFFFF2D8),

    surfaceVariant = Color(0xFF514431),
    onSurfaceVariant = Color(0xFFE9D9B8),

    outline = Color(0xFF88734F),

    error = Color(0xFFFF7777)
)

@Composable
fun Lab3Theme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit
) {
    val colors = if (darkTheme) {
        YellowDarkScheme
    } else {
        YellowLightScheme
    }

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}
