package com.example.movieapp

import android.app.Application
import com.example.movieapp.presentation.di.AppComponent
import com.example.movieapp.presentation.di.AppModule
import com.example.movieapp.presentation.di.DaggerAppComponent
import com.example.movieapp.presentation.di.Injector
import com.example.movieapp.presentation.di.MovieSubComponent
import com.example.movieapp.presentation.di.NetModule
import com.example.movieapp.presentation.di.RemoteDataModule

class App: Application(), Injector {

    private lateinit var appComponent: AppComponent

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerAppComponent
            .builder()
            .appModule(AppModule(applicationContext))
            .netModule(NetModule("https://api.themoviedb.org/3/"))
            .remoteDataModule(RemoteDataModule(" eyJhbGciOiJIUzI1NiJ9.eyJhdWQiOiIxZGUxYjgxODUzNjNjYTgxYzdlYzExZDkxN2NlZTBlMSIsIm5iZiI6MTY4MDUxMDUzMi4wNiwic3ViIjoiNjQyYThlNDRjMDQ0MjkwMjZiMTQwNTYxIiwic2NvcGVzIjpbImFwaV9yZWFkIl0sInZlcnNpb24iOjF9.3b0o_COczWQec05IhT9PCTJpgmz1HUf8gTy66y0RSS4"))
            .build()
    }

    override fun createMovieSubComponent(): MovieSubComponent {
        return appComponent.movieSubComponent().create()
    }
}