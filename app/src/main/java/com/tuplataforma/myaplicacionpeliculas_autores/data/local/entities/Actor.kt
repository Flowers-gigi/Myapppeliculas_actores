package com.tuplataforma.myaplicacionpeliculas_autores.data.local.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "actors")
data class Actor(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val bio: String
)
