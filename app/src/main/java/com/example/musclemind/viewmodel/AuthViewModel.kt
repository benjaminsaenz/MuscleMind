package com.example.musclemind.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.musclemind.model.UserEntity
import com.example.musclemind.repository.UserRepository
import kotlinx.coroutines.launch

class AuthViewModel(private val repo: UserRepository? = null) : ViewModel() {

    var currentUser by mutableStateOf<UserEntity?>(null)
        private set

    // ✅ Nuevo estado para saber si hay sesión activa
    var isLoggedIn by mutableStateOf(false)
        private set

    fun register(name: String, email: String) {
        viewModelScope.launch {
            val user = UserEntity(
                id = java.util.UUID.randomUUID().toString(),
                name = name,
                email = email
            )
            repo?.register(user)
            currentUser = user
            isLoggedIn = true   // ✅ queda logeado al registrarse
        }
    }

    fun login(email: String) {
        viewModelScope.launch {
            val found = repo?.findByEmail(email)
            currentUser = found
            isLoggedIn = found != null   // ✅ true si existe, false si no
        }
    }

    fun logout() {
        currentUser = null
        isLoggedIn = false  // ✅ apaga sesión
    }
}
