package com.gratchet.assignment10.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.ui.unit.dp

// The app defines a custom shapes system with different corner radius values for different sizes
// (extraSmall, small, medium, large, extraLarge). Explain how this hierarchical shape system
// contributes to visual consistency in the Material Design system?
val Shapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(28.dp)
)