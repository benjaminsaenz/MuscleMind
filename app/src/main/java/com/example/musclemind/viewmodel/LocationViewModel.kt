package com.example.musclemind.viewmodel

import androidx.lifecycle.ViewModel
import com.example.musclemind.model.GymLocation
import com.example.musclemind.repository.ExerciseRepository

class LocationViewModel: ViewModel() {
    // Haversine formula
    private fun haversine(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val R = 6371.0
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = Math.sin(dLat/2)*Math.sin(dLat/2) + Math.cos(Math.toRadians(lat1))*Math.cos(Math.toRadians(lat2))*Math.sin(dLon/2)*Math.sin(dLon/2)
        val c = 2*Math.atan2(Math.sqrt(a), Math.sqrt(1-a))
        return R*c
    }

    fun getNearbyGyms(userLat: Double, userLon: Double, maxKm: Double = 10.0): List<Pair<GymLocation, Double>>{
        return ExerciseRepository.getAllGyms()
            .map { it to haversine(userLat, userLon, it.lat, it.lon) }
            .filter { it.second <= maxKm }
            .sortedBy { it.second }
    }
}
