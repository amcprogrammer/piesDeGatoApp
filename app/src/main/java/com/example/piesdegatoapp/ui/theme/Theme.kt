package com.example.piesdegatoapp.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = SapphireBlue,
    onPrimary = WhitePrimary,
    secondary = SapphireLight,
    surface = WhitePrimary,
    background = BackgroundGray
)

@Composable
fun PiesDeGatoAppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        shapes = Shapes,
        content = content
    )
}