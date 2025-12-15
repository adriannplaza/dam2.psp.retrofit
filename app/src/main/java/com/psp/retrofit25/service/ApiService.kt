package com.psp.retrofit25.service

import com.psp.retrofit25.model.Alumno
import retrofit2.Response
import retrofit2.http.GET

interface ApiService {
    @GET("/alumnos")
    suspend fun getAlumnos(): List<Alumno>
}