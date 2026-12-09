package com.example.a19

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.a19.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private val adapter = MovieAdapter { movie -> openDetails(movie) }
    
    private var sortByRating = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.rvMovies.layoutManager = LinearLayoutManager(this)
        binding.rvMovies.adapter = adapter

        // ★ Кнопка сортировки: переключаем режим
        binding.btnSortRating.setOnClickListener {
            sortByRating = !sortByRating
            applyFilter()
        }

        binding.etSearch.doAfterTextChanged { _ ->
            applyFilter()
        }

        applyFilter()
    }

    private fun applyFilter() {
        val query = binding.etSearch.text.toString().trim()

        var result = MovieRepository.movies.filter {
            it.title.contains(query, ignoreCase = true) ||
                    it.genre.contains(query, ignoreCase = true)
        }

        if (sortByRating) {
            result = result.sortedByDescending { it.rating }
        }

        adapter.submitList(result)

        binding.tvEmpty.visibility =
            if (result.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun openDetails(movie: Movie) {
        val intent = Intent(this, DetailsActivity::class.java)
        intent.putExtra(DetailsActivity.EXTRA_MOVIE_ID, movie.id)
        startActivity(intent)
    }
}