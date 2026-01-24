package com.example.apiCrud.controller;

import com.example.apiCrud.dto.EstudianteActualizacionDTO;
import com.example.apiCrud.model.Estudiante;
import com.example.apiCrud.service.EstudianteService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/api/estudiantes")
public class AplicacionController {

    @Autowired
    private EstudianteService service;

    // inyeccion por constructor
    //private final IEstudianteService service;
    //public AplicacionController(IEstudianteService service) {
    //    this.service = service;
    //}

    @GetMapping
    public ResponseEntity<List<Estudiante>> listar() {
        return ResponseEntity.ok(service.listarEstudiantes());
    }

    @GetMapping("/cedula/{cedula}")
    public ResponseEntity<Estudiante> obtenerPorCedula(
            @PathVariable String cedula) {
        return ResponseEntity.ok(service.obtenerEstudiantePorCedula(cedula));
    }

    @PostMapping
    public ResponseEntity<Estudiante> crear(
            @Valid @RequestBody Estudiante estudiante) {
        return new ResponseEntity<>(
                service.guardarEstudiante(estudiante),
                HttpStatus.CREATED
        );
    }

    @PatchMapping("/cedula/{cedula}")
    public ResponseEntity<Estudiante> actualizarPorCedula(
            @PathVariable String cedula,
            @RequestBody EstudianteActualizacionDTO dto) {

        return ResponseEntity.ok(
                service.actualizarPorCedula(cedula, dto)
        );
    }

    @DeleteMapping("/cedula/{cedula}")
    public ResponseEntity<Void> eliminar(
            @PathVariable String cedula) {

        service.eliminarEstudiantePorCedula(cedula);
        return ResponseEntity.noContent().build();
    }

    //  put alternativo por ID (uso interno)
    @PutMapping("/{id}")
    public ResponseEntity<Estudiante> actualizarPorId(
            @PathVariable Long id,
            @Valid @RequestBody Estudiante estudiante) {

        return ResponseEntity.ok(
                service.actualizarPorId(id, estudiante)
        );
    }

}
