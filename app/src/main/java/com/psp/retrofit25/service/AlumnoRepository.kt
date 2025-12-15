package com.psp.retrofit25.service

import com.psp.retrofit25.model.Alumno
import com.psp.retrofit25.model.Curso

class AlumnoRepository(private val apiService: ApiService) {
    suspend fun getAlumnos() : List<Alumno> {
        return listOf(/*
            Alumno(1, "Alumno1", Curso.DAM1),
            Alumno(2, "Alumno2", Curso.DAM2),
            Alumno(3, "Alumno3", Curso.DAM1)*/
        )
    }
}