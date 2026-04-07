package com.gratchet.assignment9.api

import retrofit2.http.GET
import retrofit2.http.Query

interface OmdbApiService {
    @GET("/")
    suspend fun searchMovies(
        @Query("s") s: String,
        @Query("apikey") apikey: String
    ): OmdbSearchResponse

    @GET("/")
    suspend fun getMovieDetails(
        @Query("i") i: String,
        @Query("apikey") apikey: String
    ): OmdbMovieDetailResponse
}