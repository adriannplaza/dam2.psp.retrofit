package com.psp.retrofit25.ui

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.psp.retrofit25.model.Alumno
import com.psp.retrofit25.service.ApiAlumnosService
import kotlinx.coroutines.launch

class AlumnoViewModel(private val alumnoService: ApiAlumnosService) : ViewModel() {

    private val _alumnos = MutableLiveData<List<Alumno>>()
    val alumnos: LiveData<List<Alumno>> get() = _alumnos

    // Fetch the list of alumnos from the repository
    fun getUsuarios() {
        viewModelScope.launch {
            _alumnos.value = alumnoService.getAlumnos()
        }
    }

}