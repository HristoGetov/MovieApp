package com.example.movieapp.data.datasourceImpl

import com.example.movieapp.data.datasource.MoviesCacheDataSource
import com.example.movieapp.data.model.Movie

class MovieCacheDatasourceImpl : MoviesCacheDataSource{
    private var movieList = ArrayList<Movie>()
    override suspend fun getMoviesFromCache(): List<Movie> {
        return movieList
    }

    override suspend fun saveMoviesToCache(movies: List<Movie>) {
        movieList.clear()
        movieList = ArrayList(movies)
    }
}