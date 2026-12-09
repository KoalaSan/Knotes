package com.opennotes.ui.theme

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp
import com.opennotes.settings.domain.model.KnotesTheme

/**
 * App-local adapter for KUI v0.2.0.
 *
 * KUI remains the shared source of truth for geometry, stroke weight and motion.
 * This adapter keeps the app dependency-free while guaranteeing that the three
 * Knotes themes use the same geometry as the KUI token set.
 */
internal data class KuiMetrics(val radiusDp: Int, val strokeDp: Int, val motionScale: Float)

internal fun kuiMetrics(theme: KnotesTheme): KuiMetrics = when (theme) {
    KnotesTheme.MINIMALIST -> KuiMetrics(12, 1, 1f)
    KnotesTheme.EGIRL -> KuiMetrics(8, 2, 1f)
    KnotesTheme.KAWAII -> KuiMetrics(24, 1, 0.85f)
}

internal fun kuiShapes(theme: KnotesTheme): Shapes = when (theme) {
    KnotesTheme.MINIMALIST -> Shapes(
        small = RoundedCornerShape(4.dp),
        medium = RoundedCornerShape(kuiMetrics(theme).radiusDp.dp),
        large = RoundedCornerShape((kuiMetrics(theme).radiusDp + 4).dp),
    )
    KnotesTheme.EGIRL -> Shapes(
        small = RoundedCornerShape(2.dp),
        medium = RoundedCornerShape(kuiMetrics(theme).radiusDp.dp),
        large = RoundedCornerShape((kuiMetrics(theme).radiusDp + 4).dp),
    )
    KnotesTheme.KAWAII -> Shapes(
        small = RoundedCornerShape(16.dp),
        medium = RoundedCornerShape(kuiMetrics(theme).radiusDp.dp),
        large = RoundedCornerShape((kuiMetrics(theme).radiusDp + 8).dp),
    )
}

internal val KuiArrangement = Arrangement.spacedBy(16.dp)