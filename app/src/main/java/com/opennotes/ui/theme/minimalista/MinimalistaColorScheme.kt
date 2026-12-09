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

package com.opennotes.ui.theme.minimalista

import androidx.compose.ui.graphics.Color

/** Minimalista Theme - Clean, neutral, professional */
object MinimalistaColorScheme {
    // Primary colors
    val Primary = Color(0xFF77664D)       // Warm brown
    val OnPrimary = Color(0xFFFFFFFF)
    val PrimaryContainer = Color(0xFFE8E3D9)
    val OnPrimaryContainer = Color(0xFF292929)
    
    // Secondary colors
    val Secondary = Color(0xFFD4C8B5)
    val OnSecondary = Color(0xFF292929)
    val SecondaryContainer = Color(0xFF49453F)
    val OnSecondaryContainer = Color(0xFFFFFFFF)
    
    // Background & surfaces
    val Background = Color(0xFFF4F1EB)   // Warm cream
    val OnBackground = Color(0xFF292929)
    val Surface = Color(0xFFFFFFFF)
    val OnSurface = Color(0xFF292929)
    val SurfaceVariant = Color(0xFFE8E3D9)
    val OnSurfaceVariant = Color(0xFF49453F)
    
    // Error
    val Error = Color(0xFFB3262B)
    val OnError = Color(0xFFFFFFFF)
    
    // Outline
    val Outline = Color(0xFF797471)
    
    // Note colors (cream/neutral tones)
    val NoteColors = listOf(
        Color(0xFFFFF8F0),    // Cream
        Color(0xFFE8E3D9),    // Light taupe
        Color(0xFFD4C8B5),    // Beige
        Color(0xFFC1B599),    // Sand
        Color(0xFFAEB98B),    // Sage
        Color(0xFF9CAF88),    // Olive
        Color(0xFF8A9E7A),    // Muted green
        Color(0xFF778969),    // Forest
        Color(0xFF637B5A),    // Deep forest
        Color(0xFF587049),    // Darker green
        Color(0xFFFFFFFF),    // Pure white
        Color(0xFFF4F1EB),    // Background
    )
}