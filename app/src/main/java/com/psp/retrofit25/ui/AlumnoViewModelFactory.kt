package com.psp.retrofit25.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.psp.retrofit25.service.ApiAlumnosService

class AlumnoViewModelFactory(private val alumnoService: ApiAlumnosService) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>) : T {
        if(modelClass.isAssignableFrom(AlumnoViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return AlumnoViewModel(alumnoService) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}