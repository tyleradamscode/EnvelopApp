package com.jump.envelopapp.ui.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.jump.envelopapp.Constants.LABEL_FONT_SIZE
import com.jump.envelopapp.Constants.SLIDER_RANGE_END
import com.jump.envelopapp.Constants.SLIDER_RANGE_START

@Composable
fun ColorSlider(
    value: Int,
    onValueChange: (Int) -> Unit,
    label: String,
    color: Color
) {
    Column(
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = label,
                fontSize = LABEL_FONT_SIZE.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = value.toString(),
                fontSize = LABEL_FONT_SIZE.sp
            )
        }
        Slider(
            value = value.toFloat(),
            onValueChange = { onValueChange(it.toInt()) },
            valueRange = SLIDER_RANGE_START..SLIDER_RANGE_END,
            colors = SliderDefaults.colors(
                thumbColor = color,
                activeTrackColor = color
            )
        )
    }
}