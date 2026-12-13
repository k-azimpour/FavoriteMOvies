package com.example.favoritemovies.data
import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
@Database(entities = [Movie::class], version = 1, exportSchema = false)
abstract class MovieDatabase: RoomDatabase() {
    abstract fun movieDao(): MovieDao
    companion object{
        @Volatile
        private var INSTANCE : MovieDatabase? = null
        fun getDatabase(context: Context): MovieDatabase{ // context is like a permission
            return INSTANCE ?: synchronized(this){
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MovieDatabase::class.java,
                    "favorite_movies_db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}