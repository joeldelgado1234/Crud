package com.example.apiCrud.service;

import com.example.apiCrud.dto.EstudianteActualizacionDTO;
import com.example.apiCrud.exceptions.RecursosNoEncontradosException;
import com.example.apiCrud.model.Estudiante;
import com.example.apiCrud.repository.EstudianteRepository;
import com.example.apiCrud.repository.IEstudianteRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EstudianteService implements IEstudianteService{


    @Autowired
    private IEstudianteRepository estudianteRepository;

    public List<Estudiante>listarEstudiantes() {
        return estudianteRepository.findAll();
    }

    public Estudiante obtenerEstudiantePorCedula(String cedula){
        return estudianteRepository.findByCedula(cedula).orElseThrow(()->
                new RecursosNoEncontradosException(
                        "Estudiante con cédula " + cedula + " no encontrado."
                ));
    }
    public Estudiante guardarEstudiante(Estudiante estudiante) {
        estudiante.setFechaRegistro(LocalDate.now());
        return estudianteRepository.save(estudiante);
    }

    @Transactional
    public void eliminarEstudiantePorCedula(String cedula) {
        if (!estudianteRepository.existsByCedula(cedula)) {
            throw new RecursosNoEncontradosException(
                    "Estudiante con cédula " + cedula + " no encontrado."
            );
        }
        estudianteRepository.deleteByCedula(cedula);
    }

    public Estudiante actualizarPorCedula(
            String cedula,
            EstudianteActualizacionDTO dto) {

        Estudiante estudiante = estudianteRepository
                .findByCedula(cedula)
                .orElseThrow(() ->
                        new RecursosNoEncontradosException(
                                "Estudiante con cédula " + cedula + " no encontrado"
                        )
                );

        if (dto.getNombre() != null) {
            estudiante.setNombre(dto.getNombre());
        }
        if (dto.getApellido() != null) {
            estudiante.setApellido(dto.getApellido());
        }
        if (dto.getEdad() != null) {
            estudiante.setEdad(dto.getEdad());
        }
        if (dto.getEmail() != null) {
            estudiante.setEmail(dto.getEmail());
        }
        if (dto.getCarrera() != null) {
            estudiante.setCarrera(dto.getCarrera());
        }

        return estudianteRepository.save(estudiante);
    }


    public Estudiante actualizarPorId(Long id, Estudiante datos) {

        Estudiante estudiante = estudianteRepository.findById(id)
                .orElseThrow(() ->
                        new RecursosNoEncontradosException(
                                "Estudiante con id " + id + " no encontrado"
                        )
                );

        estudiante.setNombre(datos.getNombre());
        estudiante.setApellido(datos.getApellido());
        estudiante.setEdad(datos.getEdad());
        estudiante.setEmail(datos.getEmail());
        estudiante.setCarrera(datos.getCarrera());

        return estudianteRepository.save(estudiante);
    }


}
