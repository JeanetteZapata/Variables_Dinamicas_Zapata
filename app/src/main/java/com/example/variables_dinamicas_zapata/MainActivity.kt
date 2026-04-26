package com.example.variables_dinamicas_zapata

// IA generated: Necessary imports for Tip Calculator functionality, background, and overlay
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.variables_dinamicas_zapata.ui.theme.Variables_Dinamicas_ZapataTheme
import java.util.Locale

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Variables_Dinamicas_ZapataTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    // IA generated: Main screen call
                    TipCalculatorScreen(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

// IA generated: Main UI Composable for the Tip Calculator with background and overlay
@Composable
fun TipCalculatorScreen(modifier: Modifier = Modifier) {
    var amountInput by remember { mutableStateOf("") }
    var tipPercentInput by remember { mutableStateOf("") }

    val amount = amountInput.toDoubleOrNull() ?: 0.0
    val tipPercent = tipPercentInput.toDoubleOrNull() ?: 0.0
    val tip = amount * (tipPercent / 100)
    val total = amount + tip

    // IA generated: Box added to allow stacking the background, overlay, and content
    Box(modifier = modifier.fillMaxSize()) {
        // IA generated: Background image implementation
        Image(
            painter = painterResource(id = R.drawable.fondo_calculadora),
            contentDescription = null,
            modifier = Modifier.fillMaxSize(),
            contentScale = ContentScale.Crop
        )

        // IA generated: Overlay added to reduce background intensity and improve text visibility
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black.copy(alpha = 0.5f))
        )

        // IA generated: UI content placed ON TOP of the background and overlay
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // IA generated: Styled text for better visibility on dark overlay
            Text(
                text = "Calculadora de Propinas Dinámica",
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            TextField(
                value = amountInput,
                onValueChange = { amountInput = it },
                label = { Text("Monto de la cuenta") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            TextField(
                value = tipPercentInput,
                onValueChange = { tipPercentInput = it },
                label = { Text("Porcentaje de propina (%)") },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // IA generated: Styled result texts
                Text(
                    text = "Propina: $${String.format(Locale.US, "%.2f", tip)}",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Total a Pagar: $${String.format(Locale.US, "%.2f", total)}",
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
            }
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
