package com.chatterbox.bmicalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.chatterbox.bmicalculator.ui.theme.BMICalculatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BMICalculatorTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(innerPadding),
                        verticalArrangement = Arrangement.Center,
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        BMICalculatorDisplay()
                    }

                }
            }
        }
    }
}

fun calculateBMI(weight: String, height: String): Float {
    return weight.toFloat() / (height.toFloat() * height.toFloat())
}

@Preview(showBackground = true)
@Composable
fun BMICalculatorDisplay() {
    var bmi by remember {mutableFloatStateOf(0f)}
    var weight by remember {mutableStateOf("")}
    var height by remember {mutableStateOf("")}
    val bmiCategory = when {
        bmi < 18.5 -> "Underweight"
        bmi < 25 -> "Normal weight"
        bmi < 30 -> "Overweight"
        else -> "Obese"
    }

    ElevatedCard (
        modifier = Modifier
                    .height(300.dp)
                    .width(300.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer)
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Column(
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "BMI",
                    style = MaterialTheme.typography.displayLarge
                )
                Text(
                    text = "%.2f".format(bmi),
                    style = MaterialTheme.typography.headlineLarge
                )
                Text(
                    text = bmiCategory,
                    style = MaterialTheme.typography.bodyLarge
                )
            }
        }
    }

    Spacer(modifier = Modifier.height(16.dp))

    TextField(
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
        ),
        value = weight,
        onValueChange = {
            weight = it
        },
        label = { Text("Weight") },
    )

    Spacer(modifier = Modifier.height(4.dp))

    TextField(
        colors = TextFieldDefaults.colors(
            unfocusedContainerColor = MaterialTheme.colorScheme.secondaryContainer,
        ),
        value = height,
        onValueChange = {
            height = it
        },
        label = { Text("Height") }
    )

    Spacer(modifier = Modifier.height(2.dp))

    Button(onClick = {
        // BMI calculation
        if (weight.isNotEmpty() && height.isNotEmpty()) {
            bmi = calculateBMI(weight, height)
        }
    }) {
        Text(text = "Calculate BMI")
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    BMICalculatorTheme (){
        BMICalculatorDisplay()

    }
}