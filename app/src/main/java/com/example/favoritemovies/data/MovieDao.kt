package com.example.favoritemovies.data
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow
@Dao
interface MovieDao{
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovie(movie: Movie)
    @Delete
    suspend fun DeletMovie(movie: Movie)
    @Query("SELECT * FROM favorite_movies")
    fun getAllMovie(): Flow<List<Movie>>
    @Query("SELECT * FROM favorite_movies")
    suspend fun getFavoritesList(): List<Movie>
}