package com.jump.envelopapp.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.jump.envelopapp.domain.Envelope

@Composable
fun EnvelopeList(
    envelopes: List<Envelope>,
    onAllocate: (Int, Double) -> Unit,
    onSpend: (Int, Double) -> Unit
) {
    Column {
        envelopes.forEach { envelope ->
            var allocateText by remember { mutableStateOf("") }
            var spendText by remember { mutableStateOf("") }

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(modifier = Modifier.padding(8.dp)) {
                    Text("${envelope.name}: $${String.format("%.2f", envelope.balance)}")

                    Row {
                        TextField(
                            value = allocateText,
                            onValueChange = { allocateText = it },
                            label = { Text("Allocate") },
                            modifier = Modifier.weight(1f)
                        )
                        Button(onClick = {
                            allocateText.toDoubleOrNull()?.let {
                                onAllocate(envelope.id, it)
                                allocateText = ""
                            }
                        }) {
                            Text("→")
                        }
                    }

                    Row {
                        TextField(
                            value = spendText,
                            onValueChange = { spendText = it },
                            label = { Text("Spend") },
                            modifier = Modifier.weight(1f)
                        )
                        Button(onClick = {
                            spendText.toDoubleOrNull()?.let {
                                onSpend(envelope.id, it)
                                spendText = ""
                            }
                        }) {
                            Text("−")
                        }
                    }
                }
            }
        }
    }
}
