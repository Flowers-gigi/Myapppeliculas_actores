package com.tuplataforma.myaplicacionpeliculas_autores.data.repository

import com.tuplataforma.myaplicacionpeliculas_autores.data.local.dao.ActorDao
import com.tuplataforma.myaplicacionpeliculas_autores.data.local.entities.Actor
import kotlinx.coroutines.flow.Flow

class ActorRepository(private val actorDao: ActorDao) {
    val allActors: Flow<List<Actor>> = actorDao.getAllActors()

    suspend fun getActorById(id: Int): Actor? = actorDao.getActorById(id)

    suspend fun insertActor(actor: Actor) {
        actorDao.insertActor(actor)
    }

    suspend fun updateActor(actor: Actor) {
        actorDao.updateActor(actor)
    }

    suspend fun deleteActor(actor: Actor) {
        actorDao.deleteActor(actor)
    }
}
