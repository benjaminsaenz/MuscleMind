package com.example.musclemind.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.musclemind.ui.screens.*
import com.example.musclemind.viewmodel.AuthViewModel
import com.example.musclemind.viewmodel.ExercisesViewModel
import com.example.musclemind.viewmodel.LocationViewModel

@Composable
fun SetupNavGraph(
    navController: NavHostController,
    authViewModel: AuthViewModel,
    exercisesViewModel: ExercisesViewModel,
    locationViewModel: LocationViewModel
) {
    // ✅ Si está logeado parte en HOME, si no en LOGIN
    val start = if (authViewModel.isLoggedIn) NavRoutes.HOME else NavRoutes.LOGIN

    NavHost(navController = navController, startDestination = start) {

        composable(NavRoutes.LOGIN) {
            // ✅ Si ya está logeado, saltar a HOME
            LaunchedEffect(authViewModel.isLoggedIn) {
                if (authViewModel.isLoggedIn) {
                    navController.navigate(NavRoutes.HOME) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            }

            LoginScreen(
                onLogin = { email ->
                    authViewModel.login(email)
                },
                onRegisterNav = { navController.navigate(NavRoutes.REGISTER) }
            )
        }

        composable(NavRoutes.REGISTER) {
            // ✅ Si ya está logeado, saltar a HOME
            LaunchedEffect(authViewModel.isLoggedIn) {
                if (authViewModel.isLoggedIn) {
                    navController.navigate(NavRoutes.HOME) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            }

            RegisterScreen(
                onRegister = { name, email ->
                    authViewModel.register(name, email)
                }
            )
        }

        composable(NavRoutes.HOME) {
            // ✅ Guard: si NO está logeado, afuera
            LaunchedEffect(authViewModel.isLoggedIn) {
                if (!authViewModel.isLoggedIn) {
                    navController.navigate(NavRoutes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            }

            HomeScreen(
                onNavigate = { route -> navController.navigate(route) },
                onLogout = {
                    authViewModel.logout()
                    navController.navigate(NavRoutes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            )
        }

        composable(NavRoutes.EXERCISES) {
            // ✅ Guard
            LaunchedEffect(authViewModel.isLoggedIn) {
                if (!authViewModel.isLoggedIn) {
                    navController.navigate(NavRoutes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            }

            ExercisesScreen(
                vm = exercisesViewModel,
                navController = navController
            )
        }

        composable(NavRoutes.ROUTINE) {
            // ✅ Guard
            LaunchedEffect(authViewModel.isLoggedIn) {
                if (!authViewModel.isLoggedIn) {
                    navController.navigate(NavRoutes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            }

            RoutineBuilderScreen(
                vm = exercisesViewModel,
                navController = navController
            )
        }

        composable(NavRoutes.GYMS) {
            // ✅ Guard
            LaunchedEffect(authViewModel.isLoggedIn) {
                if (!authViewModel.isLoggedIn) {
                    navController.navigate(NavRoutes.LOGIN) {
                        popUpTo(0) { inclusive = true }
                    }
                }
            }

            GymsNearbyScreen(
                vm = locationViewModel,
                navController = navController
            )
        }
    }
}
