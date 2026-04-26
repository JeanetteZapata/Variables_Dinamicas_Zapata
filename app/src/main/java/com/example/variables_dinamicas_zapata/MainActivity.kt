package com.example.variables_dinamicas_zapata

// IA generated: Necessary imports for Tip Calculator functionality
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.variables_dinamicas_zapata.ui.theme.Variables_Dinamicas_ZapataTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Variables_Dinamicas_ZapataTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // IA generated: Call to the calculator screen with padding from Scaffold
                    TipCalculatorScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// IA generated: Main UI Composable for the Tip Calculator
@Composable
fun TipCalculatorScreen(modifier: Modifier = Modifier) {
    // IA generated: Using remember { mutableStateOf("") } to manage reactive state for inputs
    var amountInput by remember { mutableStateOf("") }
    var tipPercentInput by remember { mutableStateOf("") }

    // IA generated: Logic to calculate tip and total automatically when state changes
    val amount = amountInput.toDoubleOrNull() ?: 0.0
    val tipPercent = tipPercentInput.toDoubleOrNull() ?: 0.0
    val tip = amount * (tipPercent / 100)
    val total = amount + tip

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // IA generated: Simple header text
        Text(text = "CALCULADORA DE PROPINAS")

        // IA generated: TextField for the bill amount, linked to amountInput state
        TextField(
            value = amountInput,
            onValueChange = { amountInput = it },
            label = { Text("Monto de la cuenta") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        // IA generated: TextField for the tip percentage, linked to tipPercentInput state
        TextField(
            value = tipPercentInput,
            onValueChange = { tipPercentInput = it },
            label = { Text("Porcentaje de propina (%)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        // IA generated: Display area for results that update in real-time
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.Start,
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Text(text = "Propina: $${String.format("%.2f", tip)}")
            Text(text = "Total a Pagar: $${String.format("%.2f", total)}")
        }
    }
}

@Preview(showBackground = true)
@Composable
fun TipCalculatorPreview() {
    Variables_Dinamicas_ZapataTheme {
        TipCalculatorScreen()
    }
}
