package com.tuplataforma.myaplicacionpeliculas_autores.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tuplataforma.myaplicacionpeliculas_autores.data.local.entities.Actor
import com.tuplataforma.myaplicacionpeliculas_autores.ui.viewmodel.ActorViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActorListScreen(
    viewModel: ActorViewModel,
    onActorClick: (Int) -> Unit,
    onAddActorClick: () -> Unit
) {
    val actors by viewModel.allActors.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Actors") })
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onAddActorClick) {
                Icon(Icons.Default.Add, contentDescription = "Add Actor")
            }
        }
    ) { padding ->
        LazyColumn(modifier = Modifier.padding(padding)) {
            items(actors) { actor ->
                ActorItem(
                    actor = actor,
                    onClick = { onActorClick(actor.id) },
                    onDelete = { viewModel.delete(actor) }
                )
            }
        }
    }
}

@Composable
fun ActorItem(actor: Actor, onClick: () -> Unit, onDelete: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .clickable { onClick() }
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = actor.name, style = MaterialTheme.typography.titleLarge)
                Text(text = actor.bio, style = MaterialTheme.typography.bodyMedium)
            }
            IconButton(onClick = onDelete) {
                Icon(Icons.Default.Delete, contentDescription = "Delete")
            }
        }
    }
}
