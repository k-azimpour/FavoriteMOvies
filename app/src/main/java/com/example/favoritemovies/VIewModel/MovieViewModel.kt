package com.example.favoritemovies.VIewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.favoritemovies.data.MovieItem
import com.example.favoritemovies.repository.MovieRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class MovieViewModel(private val repository: MovieRepository): ViewModel() {
    private val _uiState = MutableStateFlow<MovieUiState>(MovieUiState.Loading)
    val uiState: StateFlow<MovieUiState> = _uiState
    private val _favorits = MutableStateFlow<List<MovieItem>>(emptyList())
    val favorits: StateFlow<List<MovieItem>> = _favorits

    init {
        fetchMovies()
    }

    fun fetchMovies() {
        viewModelScope.launch {
            _uiState.value = MovieUiState.Loading
            try {
                val movies = repository.getMovies()
                _uiState.value = MovieUiState.Success(movies)
            } catch (e: Exception) {
                _uiState.value = MovieUiState.Error(e.message ?: "faild to load")
            }
        }
    }

    fun toggleFavorite(movie: MovieItem) {
        viewModelScope.launch {
            if (movie.isFavorite) {
                repository.removeFav(movie)
            } else {
                repository.addFavorite(movie)
            }
        }
    fetchMovies()

    }
}
