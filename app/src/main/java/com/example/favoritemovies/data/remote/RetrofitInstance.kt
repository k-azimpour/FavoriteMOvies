package com.example.favoritemovies.data.remote
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
object RetrofitInstance {
    // we use object because it is a singleton we only want one of it
    private const val BASE_URL = "http://moviesapi.ir/"
    val api: MovieApi by lazy{
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MovieApi::class.java)
    }
}