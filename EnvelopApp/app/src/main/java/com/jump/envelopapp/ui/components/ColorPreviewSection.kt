package com.jump.envelopapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jump.envelopapp.Constants.DEFAULT_PADDING
import com.jump.envelopapp.ui.colorpicker.ColorState

@Composable
fun ColorPreviewSection(
    modifier: Modifier = Modifier,
    colorState: ColorState
) {
    Column(
        modifier = modifier.fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
//        ColorPreviewBox(colorState.currentColor)
        Spacer(modifier = Modifier.height(DEFAULT_PADDING.dp))
        HexCodeSection(colorState)
    }
}