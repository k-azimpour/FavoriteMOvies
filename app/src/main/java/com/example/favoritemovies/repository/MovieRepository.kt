package com.example.favoritemovies.repository
import com.example.favoritemovies.data.MovieItem
import com.example.favoritemovies.data.Movie
import com.example.favoritemovies.data.MovieDao
import com.example.favoritemovies.data.remote.NetWorkMovie
import com.example.favoritemovies.data.remote.RetrofitInstance
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
class MovieRepository (private val movieDao: MovieDao){
    val favoriteMovies : Flow<List<Movie>> = movieDao.getAllMovie()
//database can only talk to room so we used Movie(for list)
suspend fun getMovies(): List<MovieItem> {
    // 1. Get from Internet
    val networkMovies = RetrofitInstance.api.getMovies().data
    val databaseFavorites = movieDao.getFavoritesList()
    return networkMovies.map { networkMovie ->
        val isFav = databaseFavorites.any { it.id == networkMovie.id }
        MovieItem(
            id = networkMovie.id,
            title = networkMovie.title,
            poster = networkMovie.poster,
            isFavorite = isFav
        )
    }
}
    suspend fun addFavorite(movie: MovieItem){
        val databaseMovie = Movie(
            id = movie.id ,
            title = movie.title,
            poster = movie.poster
        )
        movieDao.insertMovie(databaseMovie)
    }
    suspend fun removeFav(movie: MovieItem){
        val databaseMovie = Movie(
            id = movie.id,
            title = movie.title,
            poster = movie.poster
        )
        movieDao.DeletMovie(databaseMovie)
    }
}

