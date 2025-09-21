package com.example.movieapp.presentation

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import com.google.android.material.snackbar.Snackbar
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.navigateUp
import androidx.navigation.ui.setupActionBarWithNavController
import com.bumptech.glide.Glide
import com.example.movieapp.R
import com.example.movieapp.data.model.Movie
import com.example.movieapp.databinding.ActivityMovieDetailsBinding

class MovieDetails : AppCompatActivity() {

    companion object {
        const val EXTRA_MOVIE = "extra_movie"
    }

    private lateinit var binding: ActivityMovieDetailsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMovieDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val movie = intent.getParcelableExtra<Movie>(EXTRA_MOVIE)
        movie?.let { populateMovieDetails(it) }
    }

    private fun populateMovieDetails(movie: Movie) {
        binding.titleTextView.text = movie.title
        binding.releaseDateTextView.text = "Release: ${movie.releaseDate}"
        binding.ratingTextView.text = "⭐ %.1f".format(movie.voteAverage.toDoubleOrNull() ?: 0.0)
        binding.overviewTextView.text = movie.overview  // add overview to your Movie class

        val posterURL = "https://image.tmdb.org/t/p/w500/${movie.posterPath}"
        Glide.with(this)
            .load(posterURL)
            .into(binding.posterImageView)

        val favIcon = if (movie.isFavorite) R.drawable.fav_selected else R.drawable.fav_unselected
        binding.favoriteIcon.setImageResource(favIcon)

        binding.favoriteIcon.setOnClickListener {
            movie.isFavorite = !movie.isFavorite
            binding.favoriteIcon.setImageResource(
                if (movie.isFavorite) R.drawable.fav_selected else R.drawable.fav_unselected
            )
        }
        binding.backButton.setOnClickListener {
            val resultIntent = Intent()
            resultIntent.putExtra("movie_id", movie.id)
            resultIntent.putExtra("is_favorite", movie.isFavorite)
            setResult(Activity.RESULT_OK, resultIntent)
            finish()
        }
    }

}