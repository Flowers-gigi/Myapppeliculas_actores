package com.tuplataforma.myaplicacionpeliculas_autores.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.tuplataforma.myaplicacionpeliculas_autores.data.local.entities.Actor
import com.tuplataforma.myaplicacionpeliculas_autores.data.repository.ActorRepository
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ActorViewModel(private val repository: ActorRepository) : ViewModel() {

    val allActors: StateFlow<List<Actor>> = repository.allActors.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    fun insert(actor: Actor) = viewModelScope.launch {
        repository.insertActor(actor)
    }

    fun update(actor: Actor) = viewModelScope.launch {
        repository.updateActor(actor)
    }

    fun delete(actor: Actor) = viewModelScope.launch {
        repository.deleteActor(actor)
    }

    suspend fun getActorById(id: Int): Actor? {
        return repository.getActorById(id)
    }
}

class ActorViewModelFactory(private val repository: ActorRepository) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ActorViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ActorViewModel(repository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
