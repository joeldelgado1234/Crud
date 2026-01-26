package com.example.apiCrud.service;

import com.example.apiCrud.dto.EstudianteActualizacionDTO;
import com.example.apiCrud.model.Estudiante;

import java.util.List;

public interface IEstudianteService {
    List<Estudiante> listarEstudiantes();
    Estudiante obtenerEstudiantePorCedula(String cedula);
    Estudiante guardarEstudiante(Estudiante estudiante);
    Estudiante actualizarPorCedula(String cedula, EstudianteActualizacionDTO datos);
    void eliminarEstudiantePorCedula(String cedula);

}

