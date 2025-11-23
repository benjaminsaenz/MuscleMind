package com.example.musclemind.repository

import com.example.musclemind.model.Exercise
import com.example.musclemind.model.GymLocation

object ExerciseRepository {
    private val exercises = listOf(
        Exercise("ejercicio 1,Sentadilla","Sentadillas","Piernas","Sentadillas con barra o sin barra: postura, repeticiones..."),
        Exercise("ejercicio 2,Press de Banca","Press de banca","Pectoral","Press de banca: agarre, ejecución, variaciones..."),
        Exercise("ejercicio 3,Remo con Barra","Remo con barra","Espalda","Técnica del remo: espalda recta, tirar con codos..."),
        Exercise("ejercicio 4,Curl de Bicep","Curl de bíceps","Bíceps","Variantes: con barra, con mancuernas, 21s..."),
        Exercise("ejercicio 5, Plancha","Plancha","Core","Cómo mantener la plancha, respiración...")
    )

    fun getAll(): List<Exercise> = exercises

    private val gyms = listOf(
        GymLocation("g1","Gimnasio Centro Fit",-33.4421,-70.6535,"Av. Centro 123"),
        GymLocation("g2","Power Gym",-33.4500,-70.6400,"Calle Fuerza 45"),
        GymLocation("g3","Urban Gym",-33.4300,-70.6600,"Plaza Urbana 5")
    )

    fun getAllGyms(): List<GymLocation> = gyms
}
