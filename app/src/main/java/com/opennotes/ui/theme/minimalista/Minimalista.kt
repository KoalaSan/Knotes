/*
 *
 *  *  Copyright (c) 2026 Knotes <knotes@example.com>
 *  *
 *  *  This program is free software; you can redistribute it and/or modify it under
 *  *  the terms of the GNU General Public License as published by the Free Software
 *  *  Foundation; either version 3 of the License, or (at your option) any later
 *  *  version.
 *  *
 *  *  This program is distributed in the hope that it will be useful, but WITHOUT ANY
 *  *  WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *  *  PARTICULAR PURPOSE. See the GNU General Public License for more details.
 *  *
 *  *  You should have received a copy of the GNU General Public License along with
 *  *  this program.  If not, see <http://www.gnu.org/licenses/>.
 *
 */

package com.opennotes.ui.theme.minimalista

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Minimalista: crema, gris, tipografía sobria, tarjetas rectas, espacios amplios.

internal val MinimalistLightColorScheme =
    lightColorScheme(
        primary = Color(0xFF43474E),
        onPrimary = Color(0xFFFFFFFF),
        primaryContainer = Color(0xFFE3E1EC),
        onPrimaryContainer = Color(0xFF151B22),
        secondary = Color(0xFF74777F),
        onSecondary = Color(0xFFFFFFFF),
        secondaryContainer = Color(0xFFECEBF0),
        onSecondaryContainer = Color(0xFF1A1C22),
        tertiary = Color(0xFF8A8F98),
        onTertiary = Color(0xFFFFFFFF),
        tertiaryContainer = Color(0xFFF5F3F7),
        onTertiaryContainer = Color(0xFF1F2126),
        error = Color(0xFFBA1A1A),
        onError = Color(0xFFFFFFFF),
        errorContainer = Color(0xFFFFDAD6),
        onErrorContainer = Color(0xFF410002),
        background = Color(0xFFFAF8F3),
        onBackground = Color(0xFF1B1C1E),
        surface = Color(0xFFFAF8F3),
        onSurface = Color(0xFF1B1C1E),
        surfaceVariant = Color(0xFFF0EEE8),
        onSurfaceVariant = Color(0xFF43474E),
        surfaceContainer = Color(0xFFFFFFFF),
        surfaceContainerHigh = Color(0xFFF4F2EC),
        surfaceContainerHighest = Color(0xFFEEECE6),
        surfaceContainerLow = Color(0xFFFCFAF5),
        surfaceContainerLowest = Color(0xFFFFFFFF),
        outline = Color(0xFF75777C),
        outlineVariant = Color(0xFFC7C6D0),
        inverseSurface = Color(0xFF303030),
        inverseOnSurface = Color(0xFFF3F0EB),
        scrim = Color(0xFF000000),
    )

internal val MinimalistDarkColorScheme =
    darkColorScheme(
        primary = Color(0xFFC4C6D0),
        onPrimary = Color(0xFF2E3135),
        primaryContainer = Color(0xFF43474E),
        onPrimaryContainer = Color(0xFFE3E1EC),
        secondary = Color(0xFFC2C6CF),
        onSecondary = Color(0xFF2C3135),
        secondaryContainer = Color(0xFF42474E),
        onSecondaryContainer = Color(0xFFDEE2EB),
        tertiary = Color(0xFFB6BAC1),
        onTertiary = Color(0xFF2C3135),
        tertiaryContainer = Color(0xFF4C5056),
        onTertiaryContainer = Color(0xFFE6E8EE),
        error = Color(0xFFFFB4AB),
        onError = Color(0xFF690005),
        errorContainer = Color(0xFF93000A),
        onErrorContainer = Color(0xFFFFDAD6),
        background = Color(0xFF1B1C1E),
        onBackground = Color(0xFFE4E2E6),
        surface = Color(0xFF1B1C1E),
        onSurface = Color(0xFFE4E2E6),
        surfaceVariant = Color(0xFF43474E),
        onSurfaceVariant = Color(0xFFC4C6D0),
        surfaceContainer = Color(0xFF26282B),
        surfaceContainerHigh = Color(0xFF313438),
        surfaceContainerHighest = Color(0xFF3C3F43),
        surfaceContainerLow = Color(0xFF1F2226),
        surfaceContainerLowest = Color(0xFF15171A),
        outline = Color(0xFF8E9199),
        outlineVariant = Color(0xFF43474E),
        inverseSurface = Color(0xFFE4E2E6),
        inverseOnSurface = Color(0xFF1B1C1E),
        scrim = Color(0xFF000000),
    )