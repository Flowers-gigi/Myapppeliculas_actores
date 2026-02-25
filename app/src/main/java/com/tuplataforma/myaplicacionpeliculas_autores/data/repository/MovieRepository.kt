package com.tuplataforma.myaplicacionpeliculas_autores.data.repository

import com.tuplataforma.myaplicacionpeliculas_autores.data.local.dao.MovieDao
import com.tuplataforma.myaplicacionpeliculas_autores.data.local.entities.Movie
import kotlinx.coroutines.flow.Flow

class MovieRepository(private val movieDao: MovieDao) {
    val allMovies: Flow<List<Movie>> = movieDao.getAllMovies()

    fun getMoviesByActor(actorId: Int): Flow<List<Movie>> = movieDao.getMoviesByActor(actorId)

    suspend fun insertMovie(movie: Movie) {
        movieDao.insertMovie(movie)
    }

    suspend fun updateMovie(movie: Movie) {
        movieDao.updateMovie(movie)
    }

    suspend fun deleteMovie(movie: Movie) {
        movieDao.deleteMovie(movie)
    }
}
