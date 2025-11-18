package com.jump.envelopapp.ui.components

import androidx.compose.foundation.layout.Row
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier

@Composable
fun IncomeInput(onAdd: (Double) -> Unit) {
    var text by remember { mutableStateOf("") }

    Row {
        TextField(
            value = text,
            onValueChange = { text = it },
            label = { Text("Add Income") },
            modifier = Modifier.weight(1f)
        )
        Button(onClick = {
            text.toDoubleOrNull()?.let {
                onAdd(it)
                text = ""
            }
        }) {
            Text("Add")
        }
    }
}
