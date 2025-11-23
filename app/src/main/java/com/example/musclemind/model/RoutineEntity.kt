package com.example.musclemind.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.example.musclemind.data.Converters

@Entity(tableName = "routines")
@TypeConverters(Converters::class)
data class RoutineEntity(
    @PrimaryKey val id: String,
    val name: String,
    val exercises: List<String> // list of exercise IDs
)
