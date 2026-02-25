package com.tuplataforma.myaplicacionpeliculas_autores.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.tuplataforma.myaplicacionpeliculas_autores.data.local.entities.Actor
import com.tuplataforma.myaplicacionpeliculas_autores.ui.viewmodel.ActorViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditActorScreen(
    viewModel: ActorViewModel,
    actorId: Int? = null,
    onBack: () -> Unit
) {
    val scope = rememberCoroutineScope()
    var name by remember { mutableStateOf("") }
    var bio by remember { mutableStateOf("") }
    var isEditMode by remember { mutableStateOf(false) }

    LaunchedEffect(actorId) {
        if (actorId != null && actorId != -1) {
            val actor = viewModel.getActorById(actorId)
            if (actor != null) {
                name = actor.name
                bio = actor.bio
                isEditMode = true
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text(if (isEditMode) "Edit Actor" else "Add Actor") })
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedTextField(
                value = name,
                onValueChange = { name = it },
                label = { Text("Name") },
                modifier = Modifier.fillMaxWidth()
            )
            OutlinedTextField(
                value = bio,
                onValueChange = { bio = it },
                label = { Text("Biography") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = {
                    val actor = if (isEditMode) {
                        Actor(id = actorId!!, name = name, bio = bio)
                    } else {
                        Actor(name = name, bio = bio)
                    }
                    if (isEditMode) viewModel.update(actor) else viewModel.insert(actor)
                    onBack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Save")
            }
        }
    }
}
