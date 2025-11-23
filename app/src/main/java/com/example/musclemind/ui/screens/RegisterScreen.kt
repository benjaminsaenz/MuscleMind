package com.example.musclemind.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RegisterScreen(
    onRegister: (String, String) -> Unit
) {
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }

    var nameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }

    fun validateForm(): Boolean {
        nameError = when {
            name.isBlank() -> "El nombre es obligatorio"
            name.length < 3 -> "El nombre debe tener al menos 3 letras"
            else -> null
        }

        emailError = when {
            email.isBlank() -> "El email es obligatorio"
            !email.contains("@") || !email.contains(".") -> "Email inválido"
            else -> null
        }

        return nameError == null && emailError == null
    }

    val isFormValid =
        name.isNotBlank() && name.length >= 3 &&
                email.isNotBlank() && email.contains("@") && email.contains(".")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        Text(
            text = "MuscleMind - Registro",
            style = MaterialTheme.typography.h6
        )

        OutlinedTextField(
            value = name,
            onValueChange = {
                name = it
                if (nameError != null) nameError = null
            },
            label = { Text("Nombre") },
            isError = nameError != null,
            modifier = Modifier.fillMaxWidth()
        )

        nameError?.let {
            Text(
                text = it,
                color = MaterialTheme.colors.error,
                style = MaterialTheme.typography.caption,
                modifier = Modifier.padding(start = 4.dp)
            )
        }

        OutlinedTextField(
            value = email,
            onValueChange = {
                email = it
                if (emailError != null) emailError = null
            },
            label = { Text("Email") },
            isError = emailError != null,
            modifier = Modifier.fillMaxWidth()
        )

        emailError?.let {
            Text(
                text = it,
                color = MaterialTheme.colors.error,
                style = MaterialTheme.typography.caption,
                modifier = Modifier.padding(start = 4.dp)
            )
        }

        Button(
            onClick = {
                if (validateForm()) onRegister(name.trim(), email.trim())
            },
            enabled = isFormValid,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 6.dp)
        ) {
            Text("Registrar")
        }
    }
}
