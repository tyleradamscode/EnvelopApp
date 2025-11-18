package com.jump.envelopapp.ui.colorpicker


import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private object Constants {
    const val COLOR_PREVIEW_SIZE = 200
    const val SLIDER_RANGE_START = 0f
    const val SLIDER_RANGE_END = 255f
    const val DEFAULT_PADDING = 16
    const val SMALL_SPACING = 8
    const val HEX_CODE_FONT_SIZE = 24
    const val LABEL_FONT_SIZE = 16
}

@Composable
fun ColorPickerScreen() {
    var red by rememberSaveable { mutableIntStateOf(0) }
    var green by rememberSaveable { mutableIntStateOf(0) }
    var blue by rememberSaveable { mutableIntStateOf(0) }

    val currentColor = Color(red, green, blue)
    val hexCode = "#${String.format("%02X%02X%02X", red, green, blue)}"
    val configuration = LocalConfiguration.current
    val isLandscape = configuration.screenWidthDp > configuration.screenHeightDp

    if (isLandscape) {
        LandscapeLayout(
            red = red,
            green = green,
            blue = blue,
            currentColor = currentColor,
            hexCode = hexCode,
            onRedChange = { red = it },
            onGreenChange = { green = it },
            onBlueChange = { blue = it }
        )
    } else {
        PortraitLayout(
            red = red,
            green = green,
            blue = blue,
            currentColor = currentColor,
            hexCode = hexCode,
            onRedChange = { red = it },
            onGreenChange = { green = it },
            onBlueChange = { blue = it }
        )
    }
}

@Composable
private fun LandscapeLayout(
    red: Int,
    green: Int,
    blue: Int,
    currentColor: Color,
    hexCode: String,
    onRedChange: (Int) -> Unit,
    onGreenChange: (Int) -> Unit,
    onBlueChange: (Int) -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(Constants.DEFAULT_PADDING.dp),
        horizontalArrangement = Arrangement.spacedBy(Constants.DEFAULT_PADDING.dp)
    ) {
        ColorPreviewSection(
            modifier = Modifier.weight(1f),
            currentColor = currentColor,
            hexCode = hexCode
        )
        SlidersSection(
            modifier = Modifier.weight(1f),
            red = red,
            green = green,
            blue = blue,
            onRedChange = onRedChange,
            onGreenChange = onGreenChange,
            onBlueChange = onBlueChange
        )
    }
}

@Composable
private fun PortraitLayout(
    red: Int,
    green: Int,
    blue: Int,
    currentColor: Color,
    hexCode: String,
    onRedChange: (Int) -> Unit,
    onGreenChange: (Int) -> Unit,
    onBlueChange: (Int) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(Constants.DEFAULT_PADDING.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(Constants.DEFAULT_PADDING.dp)
    ) {
        ColorPreviewBox(currentColor)
        HexCodeSection(hexCode)
        SlidersSection(
            modifier = Modifier.fillMaxWidth(),
            red = red,
            green = green,
            blue = blue,
            onRedChange = onRedChange,
            onGreenChange = onGreenChange,
            onBlueChange = onBlueChange
        )
    }
}

@Composable
private fun ColorPreviewSection(
    modifier: Modifier = Modifier,
    currentColor: Color,
    hexCode: String
) {
    Column(
        modifier = modifier.fillMaxHeight(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        ColorPreviewBox(currentColor)
        Spacer(modifier = Modifier.height(Constants.DEFAULT_PADDING.dp))
        HexCodeSection(hexCode)
    }
}

@Composable
private fun ColorPreviewBox(color: Color) {
    Box(
        modifier = Modifier
            .size(Constants.COLOR_PREVIEW_SIZE.dp)
            .background(color)
    )
}

@Composable
private fun HexCodeSection(hexCode: String) {
    val context = LocalContext.current

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = hexCode,
            fontSize = Constants.HEX_CODE_FONT_SIZE.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.width(Constants.SMALL_SPACING.dp))
        CopyButton(
            onCopy = { copyToClipboard(context, hexCode) }
        )
    }
}

@Composable
private fun CopyButton(
    onCopy: () -> Unit
) {
    Button(onClick = onCopy) {
        Text("Copy")
    }
}

@Composable
private fun SlidersSection(
    modifier: Modifier = Modifier,
    red: Int,
    green: Int,
    blue: Int,
    onRedChange: (Int) -> Unit,
    onGreenChange: (Int) -> Unit,
    onBlueChange: (Int) -> Unit
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ColorSlider(
            value = red,
            onValueChange = onRedChange,
            label = "Red",
            color = Color.Red
        )

        ColorSlider(
            value = green,
            onValueChange = onGreenChange,
            label = "Green",
            color = Color.Green
        )

        ColorSlider(
            value = blue,
            onValueChange = onBlueChange,
            label = "Blue",
            color = Color.Blue
        )
    }
}

@Composable
private fun ColorSlider(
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
                fontSize = Constants.LABEL_FONT_SIZE.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = value.toString(),
                fontSize = Constants.LABEL_FONT_SIZE.sp
            )
        }
        Slider(
            value = value.toFloat(),
            onValueChange = { onValueChange(it.toInt()) },
            valueRange = Constants.SLIDER_RANGE_START..Constants.SLIDER_RANGE_END,
            colors = SliderDefaults.colors(
                thumbColor = color,
                activeTrackColor = color
            )
        )
    }
}

private fun copyToClipboard(context: Context, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    val clip = ClipData.newPlainText("Hex Color", text)
    clipboard.setPrimaryClip(clip)
    Toast.makeText(context, "Color copied to clipboard", Toast.LENGTH_SHORT).show()
}
