package com.frameforge.test.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val FrameForgeColorScheme = lightColorScheme(
    primary = EmeraldDeep,
    onPrimary = MintBackground,
    primaryContainer = MintSurface,
    onPrimaryContainer = ForestDark,
    secondary = EmeraldMid,
    onSecondary = MintBackground,
    secondaryContainer = MintSurface,
    onSecondaryContainer = ForestDark,
    background = MintBackground,
    onBackground = SlateBody,
    surface = MintBackground,
    onSurface = SlateBody,
    surfaceVariant = MintSurface,
    onSurfaceVariant = MutedTeal,
    outline = TealBorder,
    error = ErrorRed,
    onError = MintBackground,
)

@Composable
fun ServiceAppSPRBTTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = FrameForgeColorScheme,
        typography = Typography,
        content = content,
    )
}

@Composable
fun ServiceFRFGTheme(content: @Composable () -> Unit) = ServiceAppSPRBTTheme(content = content)
