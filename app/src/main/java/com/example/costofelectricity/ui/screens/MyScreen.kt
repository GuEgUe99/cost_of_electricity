package com.example.costofelectricity.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

@Composable
fun MyScreen(modifier: Modifier = Modifier) {

    var consumptionInput by remember { mutableStateOf("1000") }
    var priceSlider by remember { mutableFloatStateOf(25f) }
    var reducedVat by remember { mutableStateOf(true) }

    val consumption = consumptionInput.toIntOrNull() ?: 0
    val pricePerKwh = priceSlider.roundToInt() / 100f
    val vatPercent = if (reducedVat) 10 else 24

    val cost = consumption * pricePerKwh
    val vat = cost * vatPercent / 100
    val payment = cost + vat

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        // Title
        Text(
            text = "Cost of electricity",
            style = MaterialTheme.typography.titleLarge
        )

        // Consumption input
        OutlinedTextField(
            value = consumptionInput,
            onValueChange = { consumptionInput = it },
            label = { Text("Consumption in kWh") },
            modifier = Modifier.fillMaxWidth()
        )

        // Price label
        Text(text = "Price/kWh ${"%.2f".format(pricePerKwh)}")

        // Slider
        Slider(
            value = priceSlider,
            onValueChange = { priceSlider = it },
            valueRange = 1f..100f,
            modifier = Modifier.padding(horizontal = 22.dp)
        )

        // VAT checkbox
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Checkbox(
                checked = reducedVat,
                onCheckedChange = { reducedVat = it }
            )
            Text(text = "VAT 10%")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Result box (centered)
        Box(
            modifier = Modifier.fillMaxWidth(),
            contentAlignment = Alignment.Center
        ) {
            Surface(
                color = MaterialTheme.colorScheme.primary,
                shape = MaterialTheme.shapes.small
            ) {
                Text(
                    text = "${payment.roundToInt()}€",
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp),
                    color = MaterialTheme.colorScheme.onPrimary,
                    style = MaterialTheme.typography.titleMedium
                )
            }
        }
    }
}