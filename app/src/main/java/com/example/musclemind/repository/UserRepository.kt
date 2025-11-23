package com.example.musclemind.repository

import com.example.musclemind.data.UserDao
import com.example.musclemind.model.UserEntity

class UserRepository(private val dao: UserDao){

    suspend fun register(user: UserEntity){
        dao.insert(user)
    }

    suspend fun findByEmail(email: String): UserEntity? {
        return dao.findByEmail(email)
    }
}
