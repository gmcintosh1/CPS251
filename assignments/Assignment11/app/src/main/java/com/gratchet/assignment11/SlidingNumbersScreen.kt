package com.gratchet.assignment11

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SlidingNumbersScreen(
    viewModel: NumbersViewModel = viewModel()
) {
    val numbers = viewModel.numbers
    val isSolved = viewModel.isSolved
    val moves = viewModel.moves

    LaunchedEffect(Unit) {
        viewModel.newPuzzle()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Sliding Number Puzzle") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
                )
            )
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            MaterialTheme.colorScheme.surface,
                            MaterialTheme.colorScheme.surfaceVariant
                        )
                    )
                )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (isSolved) {
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary
                        ),
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Puzzle Solved!",
                                style = MaterialTheme.typography.headlineMedium
                            )
                            Text(
                                text = "You solved it in $moves moves!",
                                style = MaterialTheme.typography.bodyLarge
                            )
                        }
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(16.dp, Alignment.CenterHorizontally)
                ) {
                    StatCard(label = "Moves", value = "$moves")
                    StatCard(label = "Status", value = if (isSolved) "Solved" else "Playing")
                }

                Button(
                    onClick = { viewModel.newPuzzle() },
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.secondary
                    ),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier.fillMaxWidth(0.6f)
                ) {
                    Text(
                        text = "New Puzzle",
                        style = MaterialTheme.typography.labelLarge
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Why use LazyVerticalGrid instead of a regular Column with Row composables? What
                // are the performance and code organization benefits?
                LazyVerticalGrid(
                    columns = GridCells.Fixed(3),
                    modifier = Modifier.size(320.dp),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                    userScrollEnabled = false
                ) {
                    itemsIndexed(numbers) { index, number ->
                        NumberTile(
                            number = number,
                            onSwipe = { dx, dy ->
                                viewModel.tryMove(index, dx, dy)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun StatCard(label: String, value: String) {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant,
            contentColor = MaterialTheme.colorScheme.onSurfaceVariant
        ),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier.width(120.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium
            )
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}

@Composable
fun NumberTile(number: Int, onSwipe: (Float, Float) -> Unit) {
    var isPressed by remember { mutableStateOf(false) }
    val scale by animateFloatAsState(if (isPressed && number != 0) 0.9f else 1f, label = "scale")

    var deltaX by remember { mutableStateOf(0f) }
    var deltaY by remember { mutableStateOf(0f) }

    Card(
        modifier = Modifier
            .size(90.dp)
            .scale(scale)
            .pointerInput(number) {
                if (number == 0) return@pointerInput
                // How does the drag gesture system determine when a tile should move?
                detectDragGestures(
                    onDragStart = {
                        isPressed = true
                        deltaX = 0f
                        deltaY = 0f
                    },
                    onDrag = { _, dragAmount ->
                        deltaX += dragAmount.x
                        deltaY += dragAmount.y
                    },
                    onDragEnd = {
                        isPressed = false
                        onSwipe(deltaX, deltaY)
                    },
                    onDragCancel = {
                        isPressed = false
                    }
                )
            },
        // When a tile moves, which parts of the UI recompose? How does Compose know what to update
        // when the puzzle state changes?
        colors = CardDefaults.cardColors(
            containerColor = if (number == 0) Color.Transparent else Color(0xFFE3F2FD)
        ),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(
            defaultElevation = if (number == 0) 0.dp else if (isPressed) 2.dp else 6.dp
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            if (number != 0) {
                Text(
                    text = "$number",
                    color = Color(0xFF1565C0),
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}