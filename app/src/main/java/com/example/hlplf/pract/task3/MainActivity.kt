package com.example.hlplf.pract.task3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.hlplf.pract.task3.ui.theme.HLPLFPractTask3Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            HLPLFPractTask3Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    AppNavigation(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun AppNavigation(modifier: Modifier = Modifier) {
    var currentScreen by remember { mutableStateOf("menu") }

    when (currentScreen) {
        "menu" -> MainMenu(modifier = modifier, onNavigate = { currentScreen = it })
        "task1" -> Task1DivisionScreen(modifier = modifier, onBack = { currentScreen = "menu" })
        "task2" -> Task2DiceGameScreen(modifier = modifier, onBack = { currentScreen = "menu" })
        "task3" -> Task3SentenceCountScreen(modifier = modifier, onBack = { currentScreen = "menu" })
        "task4" -> Task4DuplicateLinesScreen(modifier = modifier, onBack = { currentScreen = "menu" })
    }
}

@Composable
fun MainMenu(modifier: Modifier = Modifier, onNavigate: (String) -> Unit) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Головне меню", style = MaterialTheme.typography.headlineMedium)

        Button(onClick = { onNavigate("task1") }, modifier = Modifier.fillMaxWidth()) {
            Text("Завдання 1: Ділення")
        }
        Button(onClick = { onNavigate("task2") }, modifier = Modifier.fillMaxWidth()) {
            Text("Завдання 2: Гра в кості")
        }
        Button(onClick = { onNavigate("task3") }, modifier = Modifier.fillMaxWidth()) {
            Text("Завдання 3: Підрахунок речень")
        }
        Button(onClick = { onNavigate("task4") }, modifier = Modifier.fillMaxWidth()) {
            Text("Завдання 4: Однакові рядки")
        }
    }
}
