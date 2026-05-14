package com.example.hlplf.pract.task3

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Task1DivisionScreen(modifier: Modifier = Modifier, onBack: () -> Unit) {
    var inputA by remember { mutableStateOf("") }
    var inputB by remember { mutableStateOf("") }
    var result by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Завдання 1: Ділення", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = inputA,
            onValueChange = { inputA = it },
            label = { Text("Число a") },
            modifier = Modifier.fillMaxWidth()
        )

        OutlinedTextField(
            value = inputB,
            onValueChange = { inputB = it },
            label = { Text("Число b") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val a = inputA.toDoubleOrNull()
                val b = inputB.toDoubleOrNull()
                result = when {
                    a == null || b == null -> "Помилка: введіть числа"
                    b == 0.0 -> "Помилка: ділення на нуль"
                    else -> "Результат: ${a / b}"
                }
            },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Обчислити")
        }

        if (result.isNotEmpty()) {
            Text(result, style = MaterialTheme.typography.bodyLarge)
        }

        Spacer(modifier = Modifier.weight(1f))

        OutlinedButton(onClick = onBack) {
            Text("Назад")
        }
    }
}
