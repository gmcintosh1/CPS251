package com.gratchet.assignment9

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Card
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import coil3.compose.AsyncImage
import com.gratchet.assignment9.api.OmdbMovieDetailResponse

@Composable
fun MovieDetailsScreen(navController: NavController, viewModel: MovieViewModel, imdbID: String) {
    var movieState by remember { mutableStateOf<OmdbMovieDetailResponse?>(null) }
    var isLoading by remember { mutableStateOf(true) }

    LaunchedEffect(imdbID) {
        isLoading = true
        movieState = viewModel.getMovieDetailsById(imdbID)
        isLoading = false
    }

    if (isLoading) {
        Text("Loading...")
        return
    }

    if (movieState == null) {
        Text("No movie found")
        return
    }

    val movie = movieState ?: return

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        Box(
            modifier = Modifier.fillMaxWidth()
                .background(MaterialTheme.colorScheme.primary)
        ) {
            Row {
                IconButton(
                    onClick = { navController.popBackStack() }
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Back")
                }
                Text(
                    text = movie.Title ?: "N/A",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
        }
        Card(
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
                    .padding(5.dp)
            ) {
                if (movie.Poster != null) {
                    AsyncImage(
                        model = movie.Poster,
                        contentDescription = (movie.Title ?: "N/A") + " Poster",
                        modifier = Modifier.height(200.dp).width(140.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        contentScale = ContentScale.Crop
                    )
                }
                Text(
                    text = movie.Title ?: "N/A",
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold
                )
            }
            Column(
                verticalArrangement = Arrangement.spacedBy(10.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                val boldStyle = SpanStyle(fontWeight = FontWeight.Bold)
                Text(
                    text = buildAnnotatedString {
                        withStyle(boldStyle) { append("Year: ") }
                        append("${movie.Year ?: "N/A"}\n")
                        withStyle(boldStyle) { append("Rated: ") }
                        append("${movie.Rated ?: "N/A"}\n")
                        withStyle(boldStyle) { append("Director: ") }
                        append("${movie.Director ?: "N/A"}\n")
                        withStyle(boldStyle) { append("Actors: ") }
                        append("${movie.Actors ?: "N/A"}\n")
                        withStyle(boldStyle) { append("Rotten Tomatoes: ") }
                        append("${movie.Ratings?.find { it.Source == "Rotten Tomatoes" }?.Value ?: "N/A"}\n")
                        withStyle(boldStyle) { append("IMDb Rating: ") }
                        append("${movie.imdbRating ?: "N/A"}/10\n")
                        withStyle(boldStyle) { append("Box Office: ") }
                        append(movie.BoxOffice ?: "N/A")
                    },
                    style = MaterialTheme.typography.bodyMedium
                )
                Text(
                    text = buildAnnotatedString {
                        withStyle(boldStyle) { append("Plot: ") }
                        append(movie.Plot ?: "N/A")
                    },
                    style = MaterialTheme.typography.bodySmall
                )
            }
        }
    }
}