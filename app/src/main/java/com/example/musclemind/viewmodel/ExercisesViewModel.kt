package com.example.musclemind.viewmodel

import androidx.lifecycle.ViewModel
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import com.example.musclemind.model.Exercise
import com.example.musclemind.model.RoutineEntity
import com.example.musclemind.repository.ExerciseRepository
import com.example.musclemind.repository.RoutineRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class ExercisesViewModel(private val routineRepo: RoutineRepository? = null): ViewModel() {
    val exercises = ExerciseRepository.getAll()
    private val _currentRoutine = mutableStateListOf<String>() // exercise IDs
    val currentRoutine: List<String> get() = _currentRoutine

    var savedRoutines by mutableStateOf<List<RoutineEntity>>(emptyList())
        private set

    fun addToRoutine(exercise: Exercise){
        if(!_currentRoutine.contains(exercise.id)) _currentRoutine.add(exercise.id)
    }

    fun removeFromRoutine(exId: String){
        _currentRoutine.remove(exId)
    }

    fun clearRoutine(){ _currentRoutine.clear() }

    fun saveRoutine(name: String){
        CoroutineScope(Dispatchers.IO).launch {
            val r = RoutineEntity(id = java.util.UUID.randomUUID().toString(), name = name, exercises = _currentRoutine.toList())
            routineRepo?.save(r)
            loadRoutines()
        }
    }

    fun loadRoutines(){
        CoroutineScope(Dispatchers.IO).launch {
            savedRoutines = routineRepo?.all() ?: emptyList()
        }
    }

    fun deleteRoutine(id: String){
        CoroutineScope(Dispatchers.IO).launch {
            routineRepo?.delete(id)
            loadRoutines()
        }
    }
}
