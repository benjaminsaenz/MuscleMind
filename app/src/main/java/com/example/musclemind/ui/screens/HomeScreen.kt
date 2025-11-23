package com.example.musclemind.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.Place
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.musclemind.ui.navigation.NavRoutes

@Composable
fun HomeScreen(
    onNavigate: (String) -> Unit,
    onLogout: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("MuscleMind") },
                actions = {
                    TextButton(onClick = onLogout) {
                        Text("Cerrar sesión", color = MaterialTheme.colors.onPrimary)
                    }
                }
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(18.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(
                text = "Bienvenido a MuscleMind 💪",
                style = MaterialTheme.typography.h5
            )
            Text(
                text = "¿Qué quieres hacer hoy?",
                style = MaterialTheme.typography.body2
            )

            HomeCard(
                title = "Ver ejercicios",
                subtitle = "Explora la biblioteca",
                icon = Icons.Default.List,
                onClick = { onNavigate(NavRoutes.EXERCISES) }
            )

            HomeCard(
                title = "Mi rutina",
                subtitle = "Crea y guarda rutinas",
                icon = Icons.Default.FitnessCenter,
                onClick = { onNavigate(NavRoutes.ROUTINE) }
            )

            HomeCard(
                title = "Gimnasios cercanos",
                subtitle = "Busca gyms por ubicación",
                icon = Icons.Default.Place,
                onClick = { onNavigate(NavRoutes.GYMS) }
            )
        }
    }
}

@Composable
private fun HomeCard(
    title: String,
    subtitle: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = 6.dp,
        shape = MaterialTheme.shapes.medium
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(MaterialTheme.colors.primary.copy(alpha = 0.12f)),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = MaterialTheme.colors.primary)
            }

            Spacer(Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.subtitle1)
                Text(subtitle, style = MaterialTheme.typography.body2)
            }

            Text("›", style = MaterialTheme.typography.h5)
        }
    }
}

