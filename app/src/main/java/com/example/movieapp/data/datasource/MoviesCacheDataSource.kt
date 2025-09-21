package com.example.movieapp.data.datasource

import com.example.movieapp.data.model.Movie

interface MoviesCacheDataSource {
    suspend fun getMoviesFromCache(): List<Movie>

    suspend fun saveMoviesToCache(movies: List<Movie>)


}