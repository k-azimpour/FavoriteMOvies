package com.example.favoritemovies.data.remote
import retrofit2.http.GET
interface MovieApi {
    @GET("api/v1/movies")
    suspend fun getMovies(): MovieResponse
}