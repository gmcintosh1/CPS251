package com.example.bookexamplesapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.core.view.WindowCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.getInsetsController(window,window.decorView).isAppearanceLightStatusBars = true
        setContent {
            MaterialTheme {
                helloClass()
            }
        }
    }
}

@Composable
fun helloClass() {
    Column(modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally) {
        Text("Hello Class")
        Text(text = "Welcome to CPS251")
        Text(text = "Programming in Android")
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun helloClassPreview() {
    helloClass()
}