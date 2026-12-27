package com.example.kron_2k.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val KronColorScheme = lightColorScheme(
    primary = KronCoral,
    onPrimary = Color.White,
    secondary = KronForest,
    onSecondary = Color.White,
    background = KronCream,
    onBackground = KronForest,
    surface = KronForest,
    onSurface = Color.White
)

@Composable
fun Kron_2KTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = KronColorScheme,
        typography = Typography,
        content = content
    )
}
