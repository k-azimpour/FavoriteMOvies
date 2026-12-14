package com.example.favoritemovies.VIewModel
import com.example.favoritemovies.data.MovieItem
sealed class MovieUiState {
    object Loading : MovieUiState() //Shows spinner
    data class Success(val movies: List<MovieItem>) : MovieUiState() // when it happens it shows the list
    data class Error(val message: String) : MovieUiState()
}