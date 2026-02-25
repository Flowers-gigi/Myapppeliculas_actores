package com.tuplataforma.myaplicacionpeliculas_autores.data.local.dao

import androidx.room.*
import com.tuplataforma.myaplicacionpeliculas_autores.data.local.entities.Movie
import kotlinx.coroutines.flow.Flow

@Dao
interface MovieDao {
    @Query("SELECT * FROM movies")
    fun getAllMovies(): Flow<List<Movie>>

    @Query("SELECT * FROM movies WHERE actorId = :actorId")
    fun getMoviesByActor(actorId: Int): Flow<List<Movie>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMovie(movie: Movie)

    @Update
    suspend fun updateMovie(movie: Movie)

    @Delete
    suspend fun deleteMovie(movie: Movie)
}
