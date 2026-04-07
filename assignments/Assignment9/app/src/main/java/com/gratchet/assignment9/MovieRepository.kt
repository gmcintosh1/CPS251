package com.gratchet.assignment9

import com.gratchet.assignment9.api.OmdbApiService
import com.gratchet.assignment9.api.OmdbMovieDetailResponse
import com.gratchet.assignment9.api.OmdbSearchResponse

// Why is a MovieRepository included in this project's architecture? What are the benefits of having
// a separate repository layer for data fetching, especially in a larger application?
class MovieRepository(
    private val apiService: OmdbApiService
) {
    private val API_KEY = "8b15279a"
    suspend fun searchMovies(query: String): Result<OmdbSearchResponse> {
        return try {
            val response = apiService.searchMovies(query, API_KEY)
            if (response.Response == "True") {
                Result.success(response)
            } else {
                Result.failure(Exception("Failed to search movies"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun getMovieDetails(imdbId: String): Result<OmdbMovieDetailResponse> {
        return try {
            val response = apiService.getMovieDetails(imdbId, API_KEY)
            if (response.Response == "True") {
                Result.success(response)
            } else {
                Result.failure(Exception("Failed to get movie details"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}