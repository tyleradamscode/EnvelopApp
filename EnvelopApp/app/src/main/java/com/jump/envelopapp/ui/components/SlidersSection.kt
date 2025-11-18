package com.jump.envelopapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import com.jump.envelopapp.ui.colorpicker.ColorState

@Composable
fun SlidersSection(
    modifier: Modifier = Modifier,
    colorState: ColorState
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ColorSlider(
            value = colorState.red,
            onValueChange = { colorState.red = it },
            label = "Red",
            color = Color.Red
        )

        ColorSlider(
            value = colorState.green,
            onValueChange = { colorState.green = it },
            label = "Green",
            color = Color.Green
        )

        ColorSlider(
            value = colorState.blue,
            onValueChange = { colorState.blue = it },
            label = "Blue",
            color = Color.Blue
        )
    }
}