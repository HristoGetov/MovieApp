package com.example.movieapp.data.api

import com.example.movieapp.data.model.MovieList
import retrofit2.Response

import retrofit2.http.GET
import retrofit2.http.Header

interface TMDBService {

    @GET("movie/popular")
    suspend fun getMovies(
       @Header("Authorization") header : String
    ): Response<MovieList>
}