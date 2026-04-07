package com.gratchet.assignment9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.gratchet.assignment9.ui.theme.Assignment9Theme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.gratchet.assignment9.api.RetrofitInstance

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Assignment9Theme {
                // Describe how navigation between the MovieSearchScreen and MovieDetailsScreen is
                // handled in this project. How are arguments (like imdbId) passed between
                // composables during navigation?
                val navController = rememberNavController()
                val viewModel: MovieViewModel = viewModel(
                    factory = MovieViewModel.provideFactory(MovieRepository(RetrofitInstance.apiService))
                )

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "movie_search",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("movie_search") {
                            MovieSearchScreen(navController, viewModel)
                        }
                        composable("movie_details/{imdbID}") { backStackEntry ->
                            val imdbID = backStackEntry.arguments?.getString("imdbID")
                            MovieDetailsScreen(navController, viewModel, imdbID ?: "")
                        }
                    }
                }
            }
        }
    }
}