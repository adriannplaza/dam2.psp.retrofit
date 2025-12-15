package com.psp.retrofit25.service

import com.psp.retrofit25.model.Alumno

// Nos sirve de intermediario entre el ViewModel y el ApiService
class ApiAlumnosService (private val apiService: ApiService) {

    // Fetch the list of users from the API
    suspend fun getAlumnos(): List<Alumno> {
        return apiService.getAlumnos()
    }

}