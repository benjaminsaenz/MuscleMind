package com.example.musclemind.ui.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.musclemind.R

@Composable
fun LoginScreen(
    onLogin: (String) -> Unit,
    onRegisterNav: () -> Unit
) {
    var email by remember { mutableStateOf("") }
    var emailError by remember { mutableStateOf<String?>(null) }

    fun validateEmail(): Boolean {
        emailError = when {
            email.isBlank() -> "El email es obligatorio"
            !email.contains("@") || !email.contains(".") -> "Email inválido"
            else -> null
        }
        return emailError == null
    }

    val isFormValid = email.isNotBlank() &&
            email.contains("@") &&
            email.contains(".")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Image(
            painter = painterResource(id = R.drawable.musclemindlogo),
            contentDescription = "MuscleMind Logo",
            modifier = Modifier
                .padding(top = 32.dp, bottom = 32.dp)
                .size(220.dp)
        )

        Text(
            text = "MuscleMind - Login",
            style = MaterialTheme.typography.h6,
            modifier = Modifier.padding(bottom = 16.dp)
        )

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
                modifier = Modifier
                    .align(Alignment.Start)
                    .padding(top = 6.dp)
            )
        }

        Button(
            onClick = {
                if (validateEmail()) onLogin(email)
            },
            enabled = isFormValid,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 12.dp)
        ) {
            Text("Login")
        }

        OutlinedButton(
            onClick = onRegisterNav,
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp)
        ) {
            Text("Crear cuenta")
        }
    }
}
