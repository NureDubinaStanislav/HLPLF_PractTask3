package com.example.hlplf.pract.task3

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun Task2DiceGameScreen(modifier: Modifier = Modifier, onBack: () -> Unit) {
    var diceCountInput by remember { mutableStateOf("3") }
    var player1Rolls by remember { mutableStateOf<List<Int>>(emptyList()) }
    var player2Rolls by remember { mutableStateOf<List<Int>>(emptyList()) }
    var rolled by remember { mutableStateOf(false) }

    val player1Sum = player1Rolls.sum()
    val player2Sum = player2Rolls.sum()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Завдання 2: Гра в кості", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = diceCountInput,
            onValueChange = { diceCountInput = it },
            label = { Text("Кількість кубиків (1–10)") },
            modifier = Modifier.fillMaxWidth()
        )

        Button(
            onClick = {
                val count = diceCountInput.toIntOrNull()?.coerceIn(1, 10) ?: 3
                player1Rolls = List(count) { (1..6).random() }
                player2Rolls = List(count) { (1..6).random() }
                rolled = true
            },
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Кинути")
        }

        if (rolled) {
            HorizontalDivider()

            Text("Гравець 1: ${player1Rolls.joinToString(", ")} → Сума: $player1Sum",
                style = MaterialTheme.typography.bodyLarge)

            Text("Гравець 2: ${player2Rolls.joinToString(", ")} → Сума: $player2Sum",
                style = MaterialTheme.typography.bodyLarge)

            HorizontalDivider()

            val winner = when {
                player1Sum > player2Sum -> "Переміг Гравець 1!"
                player2Sum > player1Sum -> "Переміг Гравець 2!"
                else -> "Нічия!"
            }
            Text(winner, style = MaterialTheme.typography.titleMedium)
        }

        Spacer(modifier = Modifier.weight(1f))

        OutlinedButton(onClick = onBack) {
            Text("Назад")
        }
    }
}
