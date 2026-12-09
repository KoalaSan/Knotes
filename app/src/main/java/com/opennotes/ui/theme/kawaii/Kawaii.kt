/*
 * Copyright (c) 2026 Knotes Team
 * Licensed under GPL-3.0
 */

package com.opennotes.ui.theme.kawaii

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val KawaiiPrimaryDark = Color(0xFFFFB7E8)      // Rosa pastel brillante
val KawaiiSecondaryDark = Color(0xFFB39DDB)    // Lavanda pastel
val KawaiiTertiaryDark = Color(0xFFC8E6C9)     // Menta suave
val KawaiiBackgroundDark = Color(0xFF2C242A)   // Fondo oscuro cálido y suave
val KawaiiSurfaceDark = Color(0xFF3D323A)      // Superficie redondeada oscura
val KawaiiSurfaceContainerDark = Color(0xFF4A3D47)
val KawaiiOnPrimaryDark = Color(0xFF5A1835)
val KawaiiOnBackgroundDark = Color(0xFFFFE0F0) // Rosa muy suave
val KawaiiOnSurfaceDark = Color(0xFFFFF0F5)

val KawaiiPrimaryLight = Color(0xFFFF99CC)     // Rosa chicle
val KawaiiSecondaryLight = Color(0xFF9575CD)   // Lavanda intenso
val KawaiiTertiaryLight = Color(0xFFA5D6A7)    // Menta
val KawaiiBackgroundLight = Color(0xFFFFF5FB) // Blanco rosado
val KawaiiSurfaceLight = Color(0xFFFFFFFF)
val KawaiiSurfaceContainerLight = Color(0xFFFCE4EC)
val KawaiiOnPrimaryLight = Color(0xFFFFFFFF)
val KawaiiOnBackgroundLight = Color(0xFF4A3040)
val KawaiiOnSurfaceLight = Color(0xFF4A3040)

val KawaiiDarkColorScheme = darkColorScheme(
    primary = KawaiiPrimaryDark,
    onPrimary = KawaiiOnPrimaryDark,
    primaryContainer = Color(0xFF884060),
    onPrimaryContainer = Color(0xFFFFD0E8),
    secondary = KawaiiSecondaryDark,
    onSecondary = KawaiiOnPrimaryDark,
    secondaryContainer = Color(0xFF4A3B66),
    onSecondaryContainer = Color(0xFFD1C4E9),
    tertiary = KawaiiTertiaryDark,
    onTertiary = KawaiiOnPrimaryDark,
    background = KawaiiBackgroundDark,
    onBackground = KawaiiOnBackgroundDark,
    surface = KawaiiSurfaceDark,
    onSurface = KawaiiOnSurfaceDark,
    surfaceContainer = KawaiiSurfaceContainerDark,
    surfaceContainerHigh = Color(0xFF5C4B59),
    surfaceContainerHighest = Color(0xFF6E5D6A),
    outline = Color(0xFFFFB7E8),
    outlineVariant = Color(0xFFB39DDB)
)

val KawaiiLightColorScheme = lightColorScheme(
    primary = KawaiiPrimaryLight,
    onPrimary = KawaiiOnPrimaryLight,
    primaryContainer = Color(0xFFFFC0E0),
    onPrimaryContainer = Color(0xFF4A1430),
    secondary = KawaiiSecondaryLight,
    onSecondary = KawaiiOnPrimaryLight,
    secondaryContainer = Color(0xFFE1BEE7),
    onSecondaryContainer = Color(0xFF311B92),
    tertiary = KawaiiTertiaryLight,
    onTertiary = KawaiiOnPrimaryLight,
    background = KawaiiBackgroundLight,
    onBackground = KawaiiOnBackgroundLight,
    surface = KawaiiSurfaceLight,
    onSurface = KawaiiOnSurfaceLight,
    surfaceContainer = KawaiiSurfaceContainerLight,
    surfaceContainerHigh = Color(0xFFF8BBD0),
    surfaceContainerHighest = Color(0xFFF48FB1),
    outline = Color(0xFFFF99CC),
    outlineVariant = Color(0xFF9575CD)
)
