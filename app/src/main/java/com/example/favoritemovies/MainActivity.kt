package com.example.favoritemovies

import android.os.Bundle
import android.widget.ViewSwitcher
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.favoritemovies.VIewModel.MovieViewModel
import com.example.favoritemovies.VIewModel.MovieViewModelFactory
import com.example.favoritemovies.data.MovieDao
import com.example.favoritemovies.data.MovieDatabase
import com.example.favoritemovies.repository.MovieRepository
import com.example.favoritemovies.ui.theme.FavoriteMoviesTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.favoritemovies.VIewModel.MovieUiState
import com.example.favoritemovies.data.MovieItem
import java.nio.file.WatchEvent

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        // manual dependency injection
        val database = MovieDatabase.getDatabase(applicationContext)
        val repository = MovieRepository(database.movieDao())
        val factory = MovieViewModelFactory(repository)
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FavoriteMoviesTheme {

             MovieScreen(factory)

            }
        }
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MovieScreen(factory: MovieViewModelFactory) {
val viewmodel : MovieViewModel = viewModel(factory = factory)
val uiSate by viewmodel.uiState.collectAsState()
    Scaffold(
        topBar = {
            TopAppBar( title = { Text("Favorite Movies")})
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ){
            when(val state = uiSate){
              is MovieUiState.Loading -> {
                  CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
              }
                is MovieUiState.Error -> {
                    Text(
                        text = "Error: ${state.message}",
                        color = Color.Red,
                        modifier = Modifier.align(Alignment.Center)
                    )

                }
               is MovieUiState.Success ->{
                   LazyColumn(modifier = Modifier.fillMaxSize()) { items(state.movies){ movie ->
                       MovieCards(
                           movie = movie ,
                           onFavoriteClick ={ viewmodel.toggleFavorite(movie)}
                       )

                   }
                   }
               }


        }

        }

    }

}

@Composable
fun MovieCards(movie: MovieItem ,onFavoriteClick :() -> Unit) {
    Card(
        modifier = Modifier.fillMaxSize().padding(8.dp)
    ){
        Row(
            modifier = Modifier.fillMaxSize().padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            AsyncImage(
                model = movie.poster,
                contentDescription = movie.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.size(100.dp)
            )
            Spacer(modifier = Modifier.width(16.dp))
             Text(
                 text = movie.title ,
                 style = MaterialTheme.typography.titleMedium ,
                 fontWeight = FontWeight.Bold,
                 modifier = Modifier.weight(1f)
             )
            IconButton(onClick = onFavoriteClick) {
                Icon(
                    imageVector = if(movie.isFavorite) Icons.Filled.Favorite else Icons.Filled.FavoriteBorder,
                    contentDescription = "favorite movie",
                    tint = if(movie.isFavorite) Color.Red else Color.Gray
                )
            }

        }



    }

    
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    FavoriteMoviesTheme {

    }
}