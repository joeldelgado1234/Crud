package com.example.apiCrud.service;

import com.example.apiCrud.exceptions.RecursosNoEncontradosException;
import com.example.apiCrud.model.Estudiante;
import com.example.apiCrud.repository.EstudianteRepository;
import com.example.apiCrud.repository.IEstudianteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteService {


    @Autowired
    private IEstudianteRepository estudianteRepository;

    public List<Estudiante>listarEstudiantes() {
        return estudianteRepository.findAll();
    }

    public Estudiante obtenerEstufiantePorCedula(String cedula){
        return estudianteRepository.findByCedula(cedula).orElseThrow(()->
                new RecursosNoEncontradosException(
                        "Estudiante con cédula " + cedula + " no encontrado."
                ));
    }
    public Estudiante guardarEstudiante(Estudiante estudiante) {
        return estudianteRepository.save(estudiante);
    }

    public void EliminarEstudiantePorCedula(String cedula) {
        if (!estudianteRepository.existsByCedula(cedula)) {
            throw new RecursosNoEncontradosException(
                    "Estudiante con cédula " + cedula + " no encontrado."
            );
        }
        estudianteRepository.deleteByCedula(cedula);
    }

    public Estudiante actualizarEstudiante(Long id, Estudiante estudiante) {
        Estudiante estudianteExistente = estudianteRepository.findById(id).orElse(null);
        if (estudianteExistente != null) {
            estudianteExistente.setNombre(estudiante.getNombre());
            estudianteExistente.setApellido(estudiante.getApellido());
            estudianteExistente.setEmail(estudiante.getEmail());
            return estudianteRepository.save(estudianteExistente);
        }
        return null;
    }

}
