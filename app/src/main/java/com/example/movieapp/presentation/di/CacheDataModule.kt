package com.example.movieapp.presentation.di

import com.example.movieapp.data.datasource.MoviesCacheDataSource
import com.example.movieapp.data.datasourceImpl.MovieCacheDatasourceImpl
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class CacheDataModule {
    @Singleton
    @Provides
    fun provideMovieCacheDataSource(): MoviesCacheDataSource{
        return MovieCacheDatasourceImpl()
    }
}