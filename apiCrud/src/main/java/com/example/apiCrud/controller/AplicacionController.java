package com.example.apiCrud.controller;

import com.example.apiCrud.model.Estudiante;
import com.example.apiCrud.service.EstudianteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/estudiantes")
public class AplicacionController {

    @Autowired
    private EstudianteService estudianteService;

    @GetMapping
    public List<Estudiante>listar(){
         return estudianteService.listarEstudiantes();
    }

    @GetMapping("/{cedula}")
    public Estudiante obtenerEstudiantePorCedula(@PathVariable String cedula){
        return estudianteService.obtenerEstufiantePorCedula(cedula);
    }

    @PutMapping("/{id}")
    public Estudiante actualizarEstudiante(@PathVariable Long id,@Valid @RequestBody Estudiante estudiante){
        return estudianteService.actualizarEstudiante(id, estudiante);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Estudiante guardarEstudiante(@Valid @RequestBody Estudiante estudiante){
        return estudianteService.guardarEstudiante(estudiante);
    }

    @DeleteMapping("/{cedula}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void eliminarEstudiantePorCedula(@PathVariable String cedula) {
        estudianteService.EliminarEstudiantePorCedula(cedula);
    }


}
