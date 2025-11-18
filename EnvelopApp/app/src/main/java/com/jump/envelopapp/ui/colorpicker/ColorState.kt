package com.jump.envelopapp.ui.colorpicker

import androidx.compose.ui.graphics.Color

data class ColorState(
    var red: Int,
    var green: Int,
    var blue: Int,
    val currentColor: Color,
    val hexCode: String
)