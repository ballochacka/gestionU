package com.example.gestionu.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val Couleurs = lightColorScheme(
    primary = BleuPrincipal,
    onPrimary = Blanc,
    primaryContainer = BleuClair,
    onPrimaryContainer = BleuPrincipal,
    secondary = Orange,
    onSecondary = TexteFonce,
    secondaryContainer = BleuClair,
    onSecondaryContainer = BleuPrincipal,
    background = Fond,
    onBackground = TexteFonce,
    surface = Blanc,
    onSurface = TexteFonce,
    error = Rouge,
    onError = Blanc
)

private val Formes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp)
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