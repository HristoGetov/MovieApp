package com.example.movieapp.presentation.di

import com.example.movieapp.data.MovieRepositoryImpl
import com.example.movieapp.data.datasource.MovieLocalDataSource
import com.example.movieapp.data.datasource.MovieRemoteDataSource
import com.example.movieapp.data.datasource.MoviesCacheDataSource
import com.example.movieapp.domain.repository.MovieRepository
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class RepositoryModule {

    @Singleton
    @Provides
    fun provideMovieRepo(
        movieRemoteDaSource: MovieRemoteDataSource,
        movieLocalDataSource: MovieLocalDataSource,
        movieCacheDataSource: MoviesCacheDataSource
    ): MovieRepository{
        return MovieRepositoryImpl(
            movieRemoteDaSource,
            movieLocalDataSource,
            movieCacheDataSource
        )
    }
}