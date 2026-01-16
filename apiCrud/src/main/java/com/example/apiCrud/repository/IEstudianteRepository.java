package com.example.apiCrud.repository;

import com.example.apiCrud.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IEstudianteRepository extends JpaRepository<Estudiante, Long> {

    Optional<Estudiante> findByCedula(String cedula);

    void deleteByCedula(String cedula);

    boolean existsByCedula(String cedula);
}
