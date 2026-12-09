/*
 * Copyright (c) 2026 Knotes Team
 * Licensed under GPL-3.0
 */

package com.opennotes.ui.theme.egirl

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

val EgirlPrimaryDark = Color(0xFFFF71CE)       // Neón Rosa e-girl
val EgirlSecondaryDark = Color(0xFF01CDFE)     // Cian ciber
val EgirlTertiaryDark = Color(0xFFB967FF)      // Violeta eléctrico
val EgirlBackgroundDark = Color(0xFF120814)    // Negro carbón con tinte violeta
val EgirlSurfaceDark = Color(0xFF1E1022)       // Superficie oscura angular
val EgirlSurfaceContainerDark = Color(0xFF28142D)
val EgirlOnPrimaryDark = Color(0xFF120814)
val EgirlOnBackgroundDark = Color(0xFFFFB6C1)  // Rosa pálido
val EgirlOnSurfaceDark = Color(0xFFFFF0F5)

val EgirlPrimaryLight = Color(0xFFD63384)      // Rosa fucsia intenso
val EgirlSecondaryLight = Color(0xFF0099CC)    // Cian oscuro
val EgirlTertiaryLight = Color(0xFF8833FF)     // Violeta fuerte
val EgirlBackgroundLight = Color(0xFFFAF0F5)   // Fondo lavanda rosado pálido
val EgirlSurfaceLight = Color(0xFFFFFFFF)
val EgirlSurfaceContainerLight = Color(0xFFF3E5F5)
val EgirlOnPrimaryLight = Color(0xFFFFFFFF)
val EgirlOnBackgroundLight = Color(0xFF2A1B2E)
val EgirlOnSurfaceLight = Color(0xFF2A1B2E)

val EgirlDarkColorScheme = darkColorScheme(
    primary = EgirlPrimaryDark,
    onPrimary = EgirlOnPrimaryDark,
    primaryContainer = Color(0xFF5A1835),
    onPrimaryContainer = Color(0xFFFF99CC),
    secondary = EgirlSecondaryDark,
    onSecondary = EgirlOnPrimaryDark,
    secondaryContainer = Color(0xFF004455),
    onSecondaryContainer = Color(0xFF88EEFF),
    tertiary = EgirlTertiaryDark,
    onTertiary = EgirlOnPrimaryDark,
    background = EgirlBackgroundDark,
    onBackground = EgirlOnBackgroundDark,
    surface = EgirlSurfaceDark,
    onSurface = EgirlOnSurfaceDark,
    surfaceContainer = EgirlSurfaceContainerDark,
    surfaceContainerHigh = Color(0xFF331A3B),
    surfaceContainerHighest = Color(0xFF452250),
    outline = Color(0xFFFF71CE),
    outlineVariant = Color(0xFFB967FF)
)

val EgirlLightColorScheme = lightColorScheme(
    primary = EgirlPrimaryLight,
    onPrimary = EgirlOnPrimaryLight,
    primaryContainer = Color(0xFFFFD6E8),
    onPrimaryContainer = Color(0xFF660033),
    secondary = EgirlSecondaryLight,
    onSecondary = EgirlOnPrimaryLight,
    secondaryContainer = Color(0xFFCCE5FF),
    onSecondaryContainer = Color(0xFF002244),
    tertiary = EgirlTertiaryLight,
    onTertiary = EgirlOnPrimaryLight,
    background = EgirlBackgroundLight,
    onBackground = EgirlOnBackgroundLight,
    surface = EgirlSurfaceLight,
    onSurface = EgirlOnSurfaceLight,
    surfaceContainer = EgirlSurfaceContainerLight,
    surfaceContainerHigh = Color(0xFFE1BEE7),
    surfaceContainerHighest = Color(0xFFCE93D8),
    outline = Color(0xFFD63384),
    outlineVariant = Color(0xFF8833FF)
)
