package com.example.gestionu.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val Couleurs = lightColorScheme(
    primary = Bleu,
    onPrimary = Blanc,
    primaryContainer = BleuClair,
    onPrimaryContainer = Noir,
    secondary = Noir,
    onSecondary = Blanc,
    secondaryContainer = BleuClair,
    onSecondaryContainer = Noir,
    background = Fond,
    onBackground = Encre,
    surface = Blanc,
    onSurface = Encre,
    surfaceContainer = Blanc,
    error = Rouge,
    onError = Blanc
)

private val Formes = Shapes(
    small = RoundedCornerShape(16.dp),
    medium = RoundedCornerShape(22.dp),
    large = RoundedCornerShape(32.dp)
)

@Composable
fun GestionUTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = Couleurs,
        typography = Typography,
        shapes = Formes,
        content = content
    )
}