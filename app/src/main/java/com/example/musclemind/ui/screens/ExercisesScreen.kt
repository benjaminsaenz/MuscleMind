package com.example.musclemind.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.musclemind.model.Exercise
import com.example.musclemind.viewmodel.ExercisesViewModel

@Composable
fun ExercisesScreen(
    vm: ExercisesViewModel,
    navController: NavHostController
) {
    val list = remember { vm.exercises }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Ejercicios") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        }
    ) { innerPadding ->

        if (list.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentAlignment = androidx.compose.ui.Alignment.Center
            ) {
                Text("No hay ejercicios disponibles.")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(bottom = 16.dp)
            ) {
                items(list) { ex ->
                    ExerciseCard(
                        ex = ex,
                        isAdded = vm.currentRoutine.contains(ex.id),
                        onAdd = { vm.addToRoutine(ex) }
                    )
                }
            }
        }
    }
}

@Composable
private fun ExerciseCard(
    ex: Exercise,
    isAdded: Boolean,
    onAdd: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = 6.dp,
        shape = MaterialTheme.shapes.medium
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = ex.name,
                style = MaterialTheme.typography.subtitle1
            )
            Text(
                text = ex.muscleGroup,
                style = MaterialTheme.typography.caption
            )
            Text(
                text = ex.description,
                style = MaterialTheme.typography.body2
            )

            Spacer(Modifier.height(6.dp))

            Button(
                onClick = onAdd,
                enabled = !isAdded,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (isAdded) "Agregado a rutina ✓" else "Agregar a rutina")
            }
        }
    }
}
