package com.example.movieapp.presentation

import android.app.Activity
import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.databinding.DataBindingUtil
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.movieapp.R
import com.example.movieapp.data.model.Movie
import com.example.movieapp.data.model.MovieList
import com.example.movieapp.databinding.ListItemBinding

class MovieAdapter(private val activity: Activity): RecyclerView.Adapter<MovieAdapter.MovieViewHolder>() {
    private val movieList = ArrayList<Movie>()

    fun setList(movies: List<Movie>){
        movieList.clear()
        movieList.addAll(movies)
    }
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MovieViewHolder {
        val layoutInflater = LayoutInflater.from(parent.context)
        val binding: ListItemBinding = DataBindingUtil.inflate(
            layoutInflater,
            R.layout.list_item,
            parent,
            false
        )
        return MovieViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: MovieViewHolder,
        position: Int
    ) {
        holder.bind(movieList[position])
    }

    override fun getItemCount(): Int {
        return movieList.size
    }


   inner class MovieViewHolder(val binding: ListItemBinding): RecyclerView.ViewHolder(binding.root){

        fun bind(movie: Movie){
           binding.textView.text = movie.title
            val rating = movie.voteAverage.toDoubleOrNull() ?: 0.0
            binding.ratingTextView.text = "⭐ %.1f".format(rating)
            binding.releaseDateTextView.text = "Release Date: ${movie.releaseDate}"

            val posterURL = "https://image.tmdb.org/t/p/w500/" + movie.posterPath

            Glide.with(binding.imageView.context)
                .load(posterURL)
                .into(binding.imageView)

            if (movie.isFavorite) {
                R.drawable.fav_selected     // filled red heart
            } else {
                R.drawable.fav_unselected // outline heart
            }
            binding.favoriteIcon.setOnClickListener {
                movie.isFavorite = !movie.isFavorite
                notifyFavoriteChanged(movie)
            }
            binding.root.setOnClickListener {
                val intent = Intent(binding.root.context, MovieDetails::class.java)
                intent.putExtra(MovieDetails.EXTRA_MOVIE, movie)
                activity.startActivityForResult(intent, MainActivity.REQUEST_CODE_DETAILS)
            }

        }
        private fun notifyFavoriteChanged(movie: Movie) {
            val favIcon = if (movie.isFavorite) {
                R.drawable.fav_selected
            } else {
                R.drawable.fav_unselected
            }
            binding.favoriteIcon.setImageResource(favIcon)
        }
    }

}