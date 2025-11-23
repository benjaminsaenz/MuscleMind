package com.example.musclemind.repository

import com.example.musclemind.data.RoutineDao
import com.example.musclemind.model.RoutineEntity

class RoutineRepository(private val routineDao: RoutineDao) {
    suspend fun save(routine: RoutineEntity){
        routineDao.insert(routine)
    }

    suspend fun all(): List<RoutineEntity>{
        return routineDao.getAll()
    }

    suspend fun delete(id: String){
        routineDao.deleteById(id)
    }
}
