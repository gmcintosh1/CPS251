package com.gratchet.assignment8

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import androidx.core.view.WindowCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        WindowCompat.getInsetsController(window, window.decorView).isAppearanceLightStatusBars = true
        enableEdgeToEdge()

        val viewModel: ContactViewModel by viewModels {
            ContactViewModel.provideFactory(application)
        }

        setContent {
            MaterialTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    //Briefly describe the overall architecture of this application, mentioning the
                    // key layers (UI, ViewModel, Repository, Database) and how they interact. Why
                    // is this architectural pattern beneficial?
                    ContactScreen(viewModel)
                }
            }
        }
    }
}