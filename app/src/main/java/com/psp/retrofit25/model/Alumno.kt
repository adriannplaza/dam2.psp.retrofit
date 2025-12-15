package com.psp.retrofit25.model

enum class Curso {
    DAM1, DAM2, SMR1, SMR2
}

data class AlumnoResponse(
    val alumnos: List<Alumno>
)

data class Alumno(
    val id: String,
    val nombre: String/*,
    val curso: Curso*/
)
