package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val CheerfulGreenWhiteColorScheme =
  lightColorScheme(
    primary = GreenPrimaryLight,
    onPrimary = GreenOnPrimaryLight,
    primaryContainer = GreenPrimaryContainerLight,
    onPrimaryContainer = GreenOnPrimaryContainerLight,
    secondary = GreenSecondaryLight,
    onSecondary = GreenOnSecondaryLight,
    secondaryContainer = GreenSecondaryContainerLight,
    onSecondaryContainer = GreenOnSecondaryContainerLight,
    tertiary = GreenTertiaryLight,
    onTertiary = GreenOnTertiaryLight,
    tertiaryContainer = GreenTertiaryContainerLight,
    onTertiaryContainer = GreenOnTertiaryContainerLight,
    error = GreenAlertLight,
    onError = GreenOnAlertLight,
    errorContainer = GreenAlertContainerLight,
    onErrorContainer = GreenOnAlertContainerLight,
    background = GreenBackgroundLight,
    onBackground = GreenOnSurfaceLight,
    surface = GreenSurfaceLight,
    onSurface = GreenOnSurfaceLight,
    surfaceVariant = GreenSurfaceVariantLight,
    onSurfaceVariant = GreenOnSurfaceVariantLight,
    surfaceContainerLowest = GreenSurfaceContainerLight,
    surfaceContainerLow = GreenSurfaceContainerLowLight,
    surfaceContainer = GreenSurfaceContainerLight,
    surfaceContainerHigh = GreenSurfaceContainerHighLight,
    outline = GreenOutlineLight,
    outlineVariant = GreenOutlineVariantLight,
  )

@Composable
fun DiagnosaAcTheme(
  content: @Composable () -> Unit,
) {
  MaterialTheme(
    colorScheme = CheerfulGreenWhiteColorScheme,
    typography = AppTypography,
    content = content,
  )
}
