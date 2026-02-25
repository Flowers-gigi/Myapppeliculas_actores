package com.tuplataforma.myaplicacionpeliculas_autores.data.local.dao

import androidx.room.*
import com.tuplataforma.myaplicacionpeliculas_autores.data.local.entities.Actor
import kotlinx.coroutines.flow.Flow

@Dao
interface ActorDao {
    @Query("SELECT * FROM actors")
    fun getAllActors(): Flow<List<Actor>>

    @Query("SELECT * FROM actors WHERE id = :id")
    suspend fun getActorById(id: Int): Actor?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertActor(actor: Actor)

    @Update
    suspend fun updateActor(actor: Actor)

    @Delete
    suspend fun deleteActor(actor: Actor)
}
