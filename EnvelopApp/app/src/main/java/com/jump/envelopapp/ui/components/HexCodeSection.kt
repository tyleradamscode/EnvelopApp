package com.jump.envelopapp.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.jump.envelopapp.Constants.HEX_CODE_FONT_SIZE
import com.jump.envelopapp.Constants.SMALL_SPACING
import com.jump.envelopapp.ui.colorpicker.ColorState

@Composable
fun HexCodeSection(colorState: ColorState) {
    val context = LocalContext.current

    Row(
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = colorState.hexCode,
            fontSize = HEX_CODE_FONT_SIZE.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(modifier = Modifier.width(SMALL_SPACING.dp))
        Button(
            onClick = { copyToClipboard(context, colorState.hexCode) }
        ) {
            Text("Copy")
        }
    }
}

private fun copyToClipboard(context: Context, text: String) {
    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    val clip = ClipData.newPlainText("Hex Color", text)
    clipboard.setPrimaryClip(clip)
    Toast.makeText(context, "Color copied to clipboard", Toast.LENGTH_SHORT).show()
}
