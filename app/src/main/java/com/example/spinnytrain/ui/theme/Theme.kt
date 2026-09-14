package com.example.spinnytrain.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val EsquemaSpinnyTrain = darkColorScheme(
    primary = RojoSpinny,
    onPrimary = Blanco,
    primaryContainer = GrisTarjeta,
    onPrimaryContainer = Blanco,
    secondary = GrisTexto,
    onSecondary = NegroFondo,
    secondaryContainer = GrisTarjeta,
    onSecondaryContainer = Blanco,
    tertiary = RojoOscuro,
    onTertiary = Blanco,
    background = NegroFondo,
    onBackground = Blanco,
    surface = GrisSuperficie,
    onSurface = Blanco,
    surfaceContainer = GrisSuperficie,
    surfaceVariant = GrisTarjeta,
    onSurfaceVariant = GrisTexto,
    inverseSurface = GrisTarjeta,
    inverseOnSurface = Blanco,
    error = RojoError,
    onError = Blanco,
    errorContainer = RojoOscuro,
    onErrorContainer = Blanco,
    outline = GrisTexto,
)

@Composable
fun SpinnyTrainTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaSpinnyTrain,
        typography = Typography,
        content = content,
    )
}
