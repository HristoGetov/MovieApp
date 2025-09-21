package com.example.movieapp.presentation

import android.app.Activity
import android.app.ComponentCaller
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.databinding.DataBindingUtil
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.movieapp.R
import com.example.movieapp.data.model.Movie
import com.example.movieapp.databinding.ActivityMainBinding
import com.example.movieapp.presentation.di.Injector
import okhttp3.internal.notify
import javax.inject.Inject

class MainActivity : AppCompatActivity() {
    @Inject
    lateinit var factory: ViewModelFactory
    private lateinit var movieViewmodel: MovieViewModel
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: MovieAdapter
    companion object {
        const val REQUEST_CODE_DETAILS = 100
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DataBindingUtil.setContentView(this, R.layout.activity_main)

        (application as Injector).createMovieSubComponent().inject(this)

        movieViewmodel = ViewModelProvider(this,factory)
            .get(MovieViewModel::class.java)

        initRecyclerView()

    }

    private fun initRecyclerView() {
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = MovieAdapter(this)
        binding.recyclerView.adapter = adapter
        displayMovies()
    }

    private fun displayMovies() {
        binding.movieProgressBarr.visibility = View.VISIBLE
        val responseLiveData = movieViewmodel.getMovies()

        responseLiveData.observe(this, Observer{
            if(it != null){
                adapter.setList(it)
                adapter.notifyDataSetChanged()
                binding.movieProgressBarr.visibility = View.GONE
            }else{
                binding.movieProgressBarr.visibility = View.GONE
                Toast.makeText(applicationContext, "No Data Available", Toast.LENGTH_LONG).show()
            }
        })
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        val inflater: MenuInflater = menuInflater
        inflater.inflate(R.menu.update, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId){
            R.id.action_update -> {
                updateMovies()
                true
            }else -> super.onOptionsItemSelected(item)
        }
    }

    private fun updateMovies() {
        binding.movieProgressBarr.visibility = View.VISIBLE
        val response = movieViewmodel.updateMovies()
        response.observe(this, Observer{
            if(it !=null){
                adapter.setList(it)
                adapter.notifyDataSetChanged()
                binding.movieProgressBarr.visibility = View.GONE
            }else{
                binding.movieProgressBarr.visibility = View.GONE
            }
        })
    }


}