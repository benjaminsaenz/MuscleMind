package com.example.musclemind.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.musclemind.viewmodel.ExercisesViewModel
import kotlinx.coroutines.launch

@Composable
fun RoutineBuilderScreen(
    vm: ExercisesViewModel,
    navController: NavHostController
) {
    // ✅ Cargar rutinas al entrar a la pantalla
    LaunchedEffect(Unit) {
        vm.loadRoutines()
    }

    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    var routineName by remember { mutableStateOf("") }
    var errorText by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Construir Rutina") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {

            OutlinedTextField(
                value = routineName,
                onValueChange = {
                    routineName = it
                    if (errorText != null) errorText = null
                },
                label = { Text("Nombre de la rutina") },
                isError = errorText != null,
                modifier = Modifier.fillMaxWidth()
            )

            errorText?.let {
                Text(it, color = MaterialTheme.colors.error)
            }

            Button(
                onClick = {
                    errorText = when {
                        routineName.isBlank() -> "Debe ingresar un nombre para la rutina"
                        vm.currentRoutine.isEmpty() -> "Debe agregar al menos un ejercicio"
                        else -> null
                    }

                    if (errorText == null) {
                        vm.saveRoutine(routineName)
                        routineName = ""

                        scope.launch {
                            snackbarHostState.showSnackbar("Rutina guardada correctamente ✔")
                        }
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Guardar rutina")
            }

            Divider()

            Text("Ejercicios en esta rutina:", style = MaterialTheme.typography.h6)

            if (vm.currentRoutine.isEmpty()) {
                Text("No hay ejercicios agregados.")
            } else {
                LazyColumn(
                    contentPadding = PaddingValues(vertical = 6.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(vm.currentRoutine) { exId ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            elevation = 2.dp
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(text = exId)
                                TextButton(onClick = { vm.removeFromRoutine(exId) }) {
                                    Text("Eliminar")
                                }
                            }
                        }
                    }
                }
            }

            Button(
                onClick = {
                    vm.clearRoutine()
                    scope.launch {
                        snackbarHostState.showSnackbar("Rutina vaciada")
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Limpiar rutina")
            }

            Divider()

            Text("Rutinas guardadas:", style = MaterialTheme.typography.h6)

            if (vm.savedRoutines.isEmpty()) {
                Text("No hay rutinas guardadas.")
            } else {
                LazyColumn(
                    modifier = Modifier.heightIn(max = 250.dp),
                    contentPadding = PaddingValues(vertical = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(vm.savedRoutines) { routine ->

                        // ✅ Convertir IDs a nombres de forma robusta:
                        // 1) intenta buscar por id real en vm.exercises
                        // 2) si no encuentra, usa texto después de la coma (ej: "ejercicio 1,Sentadilla")
                        val exerciseNames = routine.exercises.map { exId ->
                            vm.exercises.find { it.id == exId }?.name
                                ?: exId.substringAfter(",").trim()
                        }

                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            elevation = 2.dp
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {

                                // Nombre rutina + botón eliminar
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column {
                                        Text(
                                            text = routine.name,
                                            style = MaterialTheme.typography.subtitle1
                                        )
                                        Text(
                                            text = "${exerciseNames.size} ejercicios",
                                            style = MaterialTheme.typography.caption
                                        )
                                    }

                                    TextButton(onClick = { vm.deleteRoutine(routine.id) }) {
                                        Text("Eliminar")
                                    }
                                }

                                // ✅ Sugerencia visual: lista con viñetas
                                if (exerciseNames.isEmpty()) {
                                    Text("Sin ejercicios", style = MaterialTheme.typography.body2)
                                } else {
                                    exerciseNames.forEach { name ->
                                        Text("• $name", style = MaterialTheme.typography.body2)
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
