package com.example.module4_6

import android.content.Context
import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                TimerScreen()
            }
        }
    }
}

@Composable
fun TimerScreen() {
    val context = LocalContext.current
    var secondsInput by remember { mutableStateOf("") }
    var isRunning by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Таймер обратного отсчёта",
            fontSize = 24.sp,
            modifier = Modifier.padding(bottom = 32.dp)
        )

        OutlinedTextField(
            value = secondsInput,
            onValueChange = { secondsInput = it.filter { char -> char.isDigit() } },
            label = { Text("Введите количество секунд") },
            placeholder = { Text("Например: 30") },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isRunning
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                val seconds = secondsInput.toIntOrNull()
                if (seconds != null && seconds > 0) {
                    isRunning = true
                    startTimer(context, seconds)
                } else {
                    Toast.makeText(context, "Введите корректное число", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isRunning
        ) {
            Text("Запустить таймер", fontSize = 18.sp)
        }

        if (isRunning) {
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Таймер запущен...",
                color = MaterialTheme.colorScheme.primary
            )
        }
    }
}

private fun startTimer(context: Context, seconds: Int) {
    val intent = android.content.Intent(context, TimerService::class.java).apply {
        action = TimerService.ACTION_START_TIMER
        putExtra(TimerService.EXTRA_SECONDS, seconds)
    }
    context.startService(intent)
}