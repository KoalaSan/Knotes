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

package com.opennotes.ui.theme.egirl

import androidx.compose.ui.graphics.Color

/** E-girl Theme - Dark aesthetic with neon accents */
object EGirlColorScheme {
    // Primary colors - Neon pink/purple
    val Primary = Color(0xFFE66ACB)     // Electric pink
    val OnPrimary = Color(0xFF191622)    // Deep purple
    val PrimaryContainer = Color(0xFF31273E)
    val OnPrimaryContainer = Color(0xFFFFF8F0)
    
    // Secondary colors - Violet
    val Secondary = Color(0xFFB48AFF)
    val OnSecondary = Color(0xFF191622)
    val SecondaryContainer = Color(0xFF2F253C)
    val OnSecondaryContainer = Color(0xFFE6E5F0)
    
    // Background & surfaces - Dark
    val Background = Color(0xFF191622)   // Deep purple-black
    val OnBackground = Color(0xFFE66ACB)
    val Surface = Color(0xFF1A1723)
    val OnSurface = Color(0xFFE66ACB)
    val SurfaceVariant = Color(0xFF31273E)
    val OnSurfaceVariant = Color(0xFFD8D8D8)
    
    // Error
    val Error = Color(0xFFCF6679)
    val OnError = Color(0xFF212121)
    
    // Outline - subtle
    val Outline = Color(0xFF525252)
    
    // Note colors (dark theme palette)
    val NoteColors = listOf(
        Color(0xFF191622),    // Deep purple
        Color(0xFF31273E),    // Dark violet
        Color(0xFF492D5C),    // Dark pink
        Color(0xFF5C2B4B),    // Berry
        Color(0xFF7D3C6A),    // Mulberry
        Color(0xFF994D80),    // Orchid
        Color(0xFFB35DA8),    // Medium violet-red
        Color(0xFFCD75B8),    // Light purple
        Color(0xFFE66ACB),    // Electric pink
        Color(0xFFF0BDFF),    // Light pink
        Color(0xFFD8BAD7),    // Lavender
        Color(0xFFC1A2C4),    // Mauve
    )
}