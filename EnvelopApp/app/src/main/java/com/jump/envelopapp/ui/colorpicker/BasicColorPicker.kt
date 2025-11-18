package com.jump.envelopapp.ui.colorpicker

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun BasicColorPicker() {
    // State variables for RGB values
    var red by remember { mutableIntStateOf(0) }
    var green by remember { mutableIntStateOf(0) }
    var blue by remember { mutableIntStateOf(0) }

    // Calculate current color and hex code
    val currentColor = Color(red, green, blue)
    val hexCode = "#${String.format("%02X%02X%02X", red, green, blue)}"
    val context = LocalContext.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Color Preview Box
        Box(
            modifier = Modifier
                .size(200.dp)
                .background(currentColor)
        )

        // Hex Code Display
        Text(
            text = hexCode,
            fontSize = 24.sp
        )

        // Copy Button
        Button(
            onClick = {
                val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val clip = ClipData.newPlainText("Hex Color", hexCode)
                clipboard.setPrimaryClip(clip)
                Toast.makeText(context, "Color copied to clipboard", Toast.LENGTH_SHORT).show()
            }
        ) {
            Text("Copy Hex Code")
        }

        // RGB Sliders
        Text("Red: $red")
        Slider(
            value = red.toFloat(),
            onValueChange = { red = it.toInt() },
            valueRange = 0f..255f,
            colors = SliderDefaults.colors(
                thumbColor = Color.Red,
                activeTrackColor = Color.Red
            )
        )

        Text("Green: $green")
        Slider(
            value = green.toFloat(),
            onValueChange = { green = it.toInt() },
            valueRange = 0f..255f,
            colors = SliderDefaults.colors(
                thumbColor = Color.Green,
                activeTrackColor = Color.Green
            )
        )

        Text("Blue: $blue")
        Slider(
            value = blue.toFloat(),
            onValueChange = { blue = it.toInt() },
            valueRange = 0f..255f,
            colors = SliderDefaults.colors(
                thumbColor = Color.Blue,
                activeTrackColor = Color.Blue
            )
        )
    }
}
