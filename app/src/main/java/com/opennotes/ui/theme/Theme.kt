/*
 * Copyright (c) 2026 Dhanush Sugganahalli <dhanush41230@gmail.com>
 * Copyright (c) 2026 Knotes Team
 * Licensed under GPL-3.0
 */

package com.opennotes.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3ExpressiveApi
import androidx.compose.material3.MaterialExpressiveTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.materialkolor.dynamicColorScheme
import com.opennotes.settings.domain.model.KnotesTheme
import com.opennotes.settings.domain.model.Settings
import com.opennotes.settings.domain.model.ThemeMode
import com.opennotes.ui.theme.egirl.EgirlDarkColorScheme
import com.opennotes.ui.theme.egirl.EgirlLightColorScheme
import com.opennotes.ui.theme.kawaii.KawaiiDarkColorScheme
import com.opennotes.ui.theme.kawaii.KawaiiLightColorScheme
import com.opennotes.ui.theme.minimalista.MinimalistDarkColorScheme
import com.opennotes.ui.theme.minimalista.MinimalistLightColorScheme

// Formas Minimalistas: Rectas y limpias
private val MinimalistShapes = Shapes(
    small = RoundedCornerShape(0.dp),
    medium = RoundedCornerShape(4.dp),
    large = RoundedCornerShape(8.dp)
)

// Formas E-girl: Angulares y agresivas
private val EgirlShapes = Shapes(
    small = RoundedCornerShape(2.dp),
    medium = RoundedCornerShape(0.dp),
    large = RoundedCornerShape(4.dp)
)

// Formas Kawaii: Muy redondeadas y suaves
private val KawaiiShapes = Shapes(
    small = RoundedCornerShape(16.dp),
    medium = RoundedCornerShape(24.dp),
    large = RoundedCornerShape(32.dp)
)

// AMOLED Color Scheme - preserves Material Design colors with black background
private val AmoledColorScheme =
    darkColorScheme(
        primary = Color(0xFFBB86FC),
        onPrimary = Color.Black,
        primaryContainer = Color(0xFF3700B3),
        onPrimaryContainer = Color(0xFFE1BEFF),
        secondary = Color(0xFF03DAC6),
        onSecondary = Color.Black,
        secondaryContainer = Color(0xFF005047),
        onSecondaryContainer = Color(0xFF70F2E8),
        tertiary = Color(0xFFCF6679),
        onTertiary = Color.Black,
        background = Color.Black,
        onBackground = Color.White,
        surface = Color.Black,
        onSurface = Color.White,
        surfaceVariant = Color(0xFF111111),
        onSurfaceVariant = Color(0xFFCAC4D0),
        surfaceContainer = Color(0xFF080808),
        surfaceContainerHigh = Color(0xFF0A0A0A),
        surfaceContainerHighest = Color(0xFF1A1A1A),
        surfaceContainerLow = Color.Black,
        surfaceContainerLowest = Color.Black,
        outline = Color(0xFF938F99),
        outlineVariant = Color(0xFF49454F),
        error = Color(0xFFCF6679),
        onError = Color.Black,
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD6),
    )

// Regular Dark Color Scheme
private val DarkColorScheme =
    darkColorScheme(
        primary = Color.White,
        background = Color(0xFF121212),
        onBackground = Color.White,
        surface = Color(0xFF1E1E1E),
        onSurface = Color.White,
        surfaceContainer = Color(0xFF2A2A2A),
        surfaceContainerHigh = Color(0xFF333333),
        surfaceContainerHighest = Color(0xFF3A3A3A),
    )

// Light theme
private val LightColorScheme =
    lightColorScheme(
        primary = Color(0xFF333333),
        background = Color.White,
        onBackground = Color(0xFF333333),
        surface = Color(0xFFF5F5F5),
        onSurface = Color.Black,
        surfaceContainer = Color(0xFFEEEEEE),
        surfaceContainerHigh = Color(0xFFE8E8E8),
        surfaceContainerHighest = Color(0xFFE0E0E0),
    )

private val AppTypography = Apptypography

@OptIn(ExperimentalMaterial3ExpressiveApi::class)
@Composable
fun OpenNotesTheme(
    settings: Settings,
    content: @Composable () -> Unit,
) {
    val context = LocalContext.current
    val systemInDarkTheme = isSystemInDarkTheme()

    val isDarkTheme =
        when (settings.themeMode) {
            ThemeMode.SYSTEM -> systemInDarkTheme
            ThemeMode.LIGHT -> false
            ThemeMode.DARK -> true
        }

    val initialColorScheme =
        when {
            // Dynamic colors on Android 12+
            settings.dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
                val scheme =
                    if (isDarkTheme) {
                        dynamicDarkColorScheme(context)
                    } else {
                        dynamicLightColorScheme(context)
                    }

                // Override secondaryContainer to prevent unexpected OEM Monet colors
                scheme.copy(
                    secondaryContainer = scheme.primaryContainer,
                    onSecondaryContainer = scheme.onPrimaryContainer,
                )
            }
            // Custom color scheme selected
            settings.colorScheme != 0L -> {
                val seedColor = Color(settings.colorScheme)
                dynamicColorScheme(seedColor, isDark = isDarkTheme, isAmoled = isDarkTheme && settings.blackTheme)
            }
            // Preset Knotes themes (Minimalist, E-girl, Kawaii)
            else -> {
                when (settings.knotesTheme) {
                    KnotesTheme.MINIMALIST -> if (isDarkTheme) MinimalistDarkColorScheme else MinimalistLightColorScheme
                    KnotesTheme.EGIRL -> if (isDarkTheme) EgirlDarkColorScheme else EgirlLightColorScheme
                    KnotesTheme.KAWAII -> if (isDarkTheme) KawaiiDarkColorScheme else KawaiiLightColorScheme
                }
            }
        }

    val colorScheme =
        if (isDarkTheme && settings.blackTheme) {
            initialColorScheme.copy(
                background = Color.Black,
                surface = Color.Black,
                surfaceVariant = Color(0xFF111111),
                surfaceContainer = Color(0xFF080808),
                surfaceContainerLow = Color.Black,
                surfaceContainerLowest = Color.Black,
                surfaceContainerHigh = Color(0xFF0A0A0A),
                surfaceContainerHighest = Color(0xFF1A1A1A),
                outlineVariant = Color(0xFF49454F),
            )
        } else {
            initialColorScheme
        }

    val shapes = when (settings.knotesTheme) {
        KnotesTheme.MINIMALIST -> MinimalistShapes
        KnotesTheme.EGIRL -> EgirlShapes
        KnotesTheme.KAWAII -> KawaiiShapes
    }

    MaterialExpressiveTheme(
        colorScheme = colorScheme,
        typography = AppTypography,
        shapes = shapes,
        content = content,
    )
}
