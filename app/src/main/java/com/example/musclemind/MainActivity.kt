package com.example.musclemind

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.material.MaterialTheme
import androidx.compose.material.Surface
import androidx.navigation.compose.rememberNavController
import com.example.musclemind.data.AppDatabase
import com.example.musclemind.repository.UserRepository
import com.example.musclemind.ui.navigation.SetupNavGraph
import com.example.musclemind.ui.theme.MuscleMindTheme
import com.example.musclemind.viewmodel.AuthVMFactory
import com.example.musclemind.viewmodel.AuthViewModel
import com.example.musclemind.viewmodel.ExercisesVMFactory
import com.example.musclemind.viewmodel.ExercisesViewModel
import com.example.musclemind.viewmodel.LocationViewModel
import com.example.musclemind.repository.RoutineRepository

class MainActivity : ComponentActivity() {

    // --- DB ---
    private val db by lazy { AppDatabase.getInstance(this) }

    // --- Repos ---
    private val userRepo by lazy { UserRepository(db.userDao()) }
    private val routineRepo by lazy { RoutineRepository(db.routineDao()) }

    // --- ViewModels con Factory ---
    private val authVm by viewModels<AuthViewModel> {
        AuthVMFactory(userRepo)
    }

    private val exVm by viewModels<ExercisesViewModel> {
        ExercisesVMFactory(routineRepo)
    }

    private val locVm by viewModels<LocationViewModel>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MuscleMindTheme {
                Surface(color = MaterialTheme.colors.background) {
                    val navController = rememberNavController()
                    SetupNavGraph(
                        navController = navController,
                        authViewModel = authVm,
                        exercisesViewModel = exVm,
                        locationViewModel = locVm
                    )
                }
            }
        }
    }
}
