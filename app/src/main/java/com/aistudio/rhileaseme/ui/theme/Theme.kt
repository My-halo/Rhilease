package com.aistudio.rhileaseme.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

val RhileasemeShapes = Shapes(
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp)
)

@Composable
fun RhileasemeTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = RhileasemeColorScheme,
        typography = RhileasemeTypography,
        shapes = RhileasemeShapes,
        content = content
    )
}
