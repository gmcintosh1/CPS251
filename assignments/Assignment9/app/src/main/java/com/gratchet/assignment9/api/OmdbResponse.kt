package com.gratchet.assignment9.api

// What is the purpose of the data classes (e.g., OmdbMovieDetailResponse, MovieSearchItem) in this
// project? How do they relate to the JSON responses from the OMDB API?
data class OmdbSearchResponse (
    val Search: List<MovieSearchItem>?,
    val totalResults: String?,
    val Response: String?,
    val Error: String?
)

data class OmdbMovieDetailResponse (
    val Title: String?,
    val Year: String?,
    val Rated: String?,
    val Director: String?,
    val Actors: String?,
    val Plot: String?,
    val Poster: String?,
    val Ratings: List<RatingSearchItem>?,
    val imdbRating: String?,
    val BoxOffice: String?,
    val Response: String?
)

data class MovieSearchItem (
    val Title: String?,
    val Year: String?,
    val imdbID: String?,
    val Poster: String?
)

data class RatingSearchItem (
    val Source: String?,
    val Value: String?
)