package com.tuplataforma.myaplicacionpeliculas_autores.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.tuplataforma.myaplicacionpeliculas_autores.data.local.entities.Movie
import com.tuplataforma.myaplicacionpeliculas_autores.data.repository.MovieRepository
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MovieViewModel(private val repository: MovieRepository) : ViewModel() {

    val allMovies: StateFlow<List<Movie>> = repository.allMovies.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun getMoviesByActor(actorId: Int): StateFlow<List<Movie>> = 
        repository.getMoviesByActor(actorId).stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun insert(movie: Movie) = viewModelScope.launch {
        repository.insertMovie(movie)
    }

    fun update(movie: Movie) = viewModelScope.launch {
        repository.updateMovie(movie)
    }

    fun delete(movie: Movie) = viewModelScope.launch {
        repository.deleteMovie(movie)
    }
}

class MovieViewModelFactory(private val repository: MovieRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(MovieViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return MovieViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
