package com.example.movieapp.data.datasource

import com.example.movieapp.data.model.Movie

interface MovieLocalDataSource {
    suspend fun getMovieFromDB(): List<Movie>
    suspend fun saveMoviesToDB(movies: List<Movie>)
    suspend fun clearAll()
}