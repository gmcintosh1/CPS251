package com.example.assignment3

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay
import java.util.Locale

/**
 * This project covers concepts from Chapter 6 lessons:
 * - "Understanding State in Compose" - for state management and updates
 * - "Stateless and Stateful Composables" - for component design patterns
 * - "Launched Effect" - for side effects and timers
 *
 * Students should review these lessons before starting:
 * - Understanding State in Compose lesson for state management
 * - Stateless and Stateful Composables lesson for component patterns
 * - Launched Effect lesson for side effects and timers
 */

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                StudyTimerApp()
            }
        }
    }
}

@Composable
fun StudyTimerApp() {
    // What are the advantages of using remember and mutableStateOf for managing state in
    // a Compose application, and how would you apply them to manage the isRunning and timeRemaining
    // states in this project?
    var isRunning by remember {mutableStateOf(false)}
    var timeRemaining by remember {mutableStateOf(300)}
    var sessionLength by remember {mutableStateOf(5)}
    var completedSessions by remember {mutableStateOf(0)}


    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // What is the difference between stateless and stateful composables, and why is it important
        // to keep TimerDisplay stateless in this project?
        TimerDisplay(timeRemaining, sessionLength)

        Spacer(modifier = Modifier.height(32.dp))

        TimerControls(isRunning) {
            isRunning = !isRunning
            if (!isRunning) timeRemaining = sessionLength * 60
        }

        Spacer(modifier = Modifier.height(32.dp))

        SessionSettings(sessionLength) {newLength ->
            sessionLength = newLength
            timeRemaining = newLength * 60
            isRunning = false
        }


        Spacer(modifier = Modifier.height(16.dp))

        Text(text = "Completed Sessions: $completedSessions", fontWeight = FontWeight.Bold)
    }

    // How would you implement a countdown timer using LaunchedEffect in Compose, and what
    // considerations should you make to ensure the timer stops when it reaches zero?

    // What is the role of LaunchedEffect in managing side effects in Compose, and how would you use
    // it to ensure the timer updates every second only when isRunning is true?
    LaunchedEffect(isRunning) {
        while (isRunning) {
            delay(1000)
            timeRemaining--
            if (timeRemaining == 0) {
                completedSessions++
                isRunning = false
                timeRemaining = sessionLength * 60
            }
        }
    }
}

@Composable
fun TimerDisplay(
    timeRemaining: Int,
    sessionLength: Int
) {
    val minutes = timeRemaining / 60
    val seconds = timeRemaining % 60
    val progress = 1f - (timeRemaining.toFloat() / (sessionLength * 60))

    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Study Timer", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(10.dp))
        Text(text = String.format(Locale.US,"%d:%02d", minutes, seconds), fontSize = 48.sp, fontWeight = FontWeight.Bold)
        Text(text = "${(progress * 100).toInt()}% Complete", fontSize = 12.sp)
    }
}

@Composable
fun TimerControls(
    isRunning: Boolean,
    onToggleTimer: () -> Unit
) {
    Button(onClick = onToggleTimer) {
        Text(text = if (isRunning) "Reset" else "Start")
    }
}

// Why is it beneficial to separate the TimerControls and SessionSettings into their own composables,
// and how does this improve the reusability and readability of the code?
@Composable
fun SessionSettings(
    sessionLength: Int,
    onSessionLengthChange: (Int) -> Unit
) {
    val options = listOf(5, 15, 25, 45)
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = "Session Length: $sessionLength minutes", fontWeight = FontWeight.Bold)
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
            options.forEach { length ->
                val isSelected = length == sessionLength
                Button(onClick = {
                    onSessionLengthChange(length)
                }, colors = ButtonDefaults.buttonColors(containerColor = if (isSelected) MaterialTheme.colorScheme.primary else Color.LightGray), modifier = Modifier.width(85.dp)) {
                    Text("${length}m")
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun StudyTimerPreview() {
    StudyTimerApp()
}