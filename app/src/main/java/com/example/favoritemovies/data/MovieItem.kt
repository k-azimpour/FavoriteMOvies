package com.example.favoritemovies.data

data class MovieItem(
    // we use this to combine both movie(with entity) and NetWorkMovie
    val id: Int,
    val title: String,
    val poster: String,
    val isFavorite: Boolean
)
