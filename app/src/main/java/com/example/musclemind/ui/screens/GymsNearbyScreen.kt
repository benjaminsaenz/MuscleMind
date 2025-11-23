package com.example.musclemind.ui.screens

import android.Manifest
import android.annotation.SuppressLint
import android.widget.Toast
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.musclemind.viewmodel.LocationViewModel
import com.google.android.gms.location.LocationServices

@SuppressLint("MissingPermission")
@Composable
fun GymsNearbyScreen(
    vm: LocationViewModel,
    navController: NavHostController
) {
    val context = LocalContext.current
    val granted = remember { mutableStateOf(false) }
    val fusedClient = LocationServices.getFusedLocationProviderClient(context)

    val nearbyState = remember {
        mutableStateOf<List<Pair<com.example.musclemind.model.GymLocation, Double>>>(emptyList())
    }

    var loading by remember { mutableStateOf(false) }

    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        granted.value = isGranted
        if (!isGranted) {
            Toast.makeText(context, "Permiso de ubicación denegado", Toast.LENGTH_SHORT).show()
        }
    }

    fun loadNearby() {
        if (!granted.value) return
        loading = true

        fusedClient.lastLocation.addOnSuccessListener { location ->
            if (location != null) {
                nearbyState.value = vm.getNearbyGyms(location.latitude, location.longitude)
            } else {
                Toast.makeText(context, "No se pudo obtener ubicación", Toast.LENGTH_SHORT).show()
            }
            loading = false
        }.addOnFailureListener {
            Toast.makeText(context, "Error al obtener ubicación", Toast.LENGTH_SHORT).show()
            loading = false
        }
    }

    LaunchedEffect(Unit) {
        launcher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
    }

    LaunchedEffect(granted.value) {
        if (granted.value) loadNearby()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Gimnasios cercanos") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                },
                actions = {
                    TextButton(onClick = { loadNearby() }) {
                        Text("Actualizar", color = MaterialTheme.colors.onPrimary)
                    }
                }
            )
        }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            when {
                !granted.value -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text("Necesitas permiso de ubicación para ver gimnasios.")
                        Button(onClick = {
                            launcher.launch(Manifest.permission.ACCESS_FINE_LOCATION)
                        }) {
                            Text("Dar permiso")
                        }
                    }
                }

                loading -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        CircularProgressIndicator()
                        Spacer(Modifier.height(10.dp))
                        Text("Buscando gimnasios...")
                    }
                }

                nearbyState.value.isEmpty() -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Text("No se encontraron gimnasios cercanos.")
                        OutlinedButton(onClick = { loadNearby() }) {
                            Text("Reintentar")
                        }
                    }
                }

                else -> {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        contentPadding = PaddingValues(bottom = 16.dp)
                    ) {
                        items(nearbyState.value) { pair ->
                            val gym = pair.first
                            val dist = pair.second

                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                elevation = 6.dp,
                                shape = MaterialTheme.shapes.medium
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(14.dp),
                                    verticalArrangement = Arrangement.spacedBy(4.dp)
                                ) {
                                    Text(gym.name, style = MaterialTheme.typography.subtitle1)
                                    Text(
                                        text = String.format("%.2f km de ti", dist),
                                        style = MaterialTheme.typography.caption
                                    )
                                    Text(gym.address, style = MaterialTheme.typography.body2)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
