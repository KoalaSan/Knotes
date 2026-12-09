/*
 *
 *  *  Copyright (c) 2026 Dhanush Sugganahalli <dhanush41230@gmail.com>
 *
 *  *  This program is free software; you can redistribute it and/or modify it under
 *  *  the terms of the GNU General Public License as published by the Free Software
 *  *  Foundation; either version 3 of the License, or (at your option) any later
 *  *  version.
 *
 *  *  This program is distributed in the hope that it will be useful, but WITHOUT ANY
 *  *  WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS FOR A
 *  *  PARTICULAR PURPOSE. See the GNU General Public License for more details.
 *
 *  *  You should have received a copy of the GNU General Public License along with
 *  *  this program.  If not, see <http://www.gnu.org/licenses/>.
 *
 */

package com.opennotes.ui.theme.kawaii

import androidx.compose.ui.graphics.Color

/** Kawaii Theme - Soft pastels, rounded shapes, cute aesthetic */
object KawaiiColorScheme {
    // Primary colors - Soft pink
    val Primary = Color(0xFFC46B9B)    // Rose pink
    val OnPrimary = Color(0xFFFFFFFF)
    val PrimaryContainer = Color(0xFFFFF0F6)
    val OnPrimaryContainer = Color(0xFF8B4C74)
    
    // Secondary colors - Lavender
    val Secondary = Color(0xFFDCD0EA)   // Soft lavender
    val OnSecondary = Color(0xFF4A4458)
    val SecondaryContainer = Color(0xFFE6DAF2)
    val OnSecondaryContainer = Color(0xFF5B5370)
    
    // Background & surfaces - Light pink/white
    val Background = Color(0xFFFFF0F6)   // Very light pink
    val OnBackground = Color(0xFF5C3560)
    val Surface = Color(0xFFFFFBFE)
    val OnSurface = Color(0xFF5C3560)
    val SurfaceVariant = Color(0xFFFFF0F6)
    val OnSurfaceVariant = Color(0xFF7A6E78)
    
    // Error - Soft
    val Error = Color(0xFFB05A69)
    val OnError = Color(0xFFFFFFFF)
    
    // Outline - very soft
    val Outline = Color(0xFF9E90A0)
    
    // Note colors (pastel palette)
    val NoteColors = listOf(
        Color(0xFFFFEBF2),    // Blush
        Color(0xFFFFDDE9),    // Pink
        Color(0xFFFFC1D3),    // Hot pink
        Color(0xFFFFE4C1),    // Peach
        Color(0xFFFFF5B0),    // Yellow
        Color(0xFFD1F5D1),    // Mint green
        Color(0xFFB3E5D6),    // Turquoise
        Color(0xFFCFE8FF),    // Baby blue
        Color(0xFFDCC8FF),    // Lavender
        Color(0xFFE6E0F0),    // Light lavender
        Color(0xFFFFFBFE),    // White
        Color(0xFFF5E6F0),    // Light pink
    )
}