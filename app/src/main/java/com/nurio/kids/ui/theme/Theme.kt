package com.nurio.kids.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val NurioColorScheme = lightColorScheme(
    primary = NurioPurple,
    secondary = NurioBlue,
    tertiary = NurioYellow,
    background = NurioBackground,
    surface = NurioWhite,
    onPrimary = NurioWhite,
    onSecondary = NurioWhite,
    onBackground = NurioDark,
    onSurface = NurioDark
)

@Composable
fun NurioTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = NurioColorScheme,
        content = content
    )
}
