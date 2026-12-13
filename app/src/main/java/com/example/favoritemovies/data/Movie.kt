package com.example.favoritemovies.data
import androidx.room.Entity
import androidx.room.PrimaryKey
@Entity(tableName = "favorite_movies")
data class Movie(
    @PrimaryKey
    val id: Int,
    val title: String,
    val poster: String
)
