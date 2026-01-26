package com.example.apiCrud.model;


import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;


@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class Estudiante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(min=3, max=50)
    private String nombre;

    @NotBlank(message = "El apellido no puede estar vacío")
    @Size(min=3, max=50)
    private String apellido;

    @NotNull(message = "La edad es obligatoria")
    @Min(value = 0, message = "La edad no puede ser negativa")
    @Max(value = 102, message = "La edad no puede ser mayor a 102")
    private Integer edad;

    @Email(message = "El correo electrónico no es válido")
    @NotBlank(message = "El correo electrónico no puede estar vacío")
    @Column(unique = true)
    private String email;

    @NotBlank(message = "La carrera no puede estar vacía")
    @Size(max=100, message = "La carrera no puede exceder los 100 caracteres")
    private String carrera;


    @NotBlank(message = "La cédula no puede estar vacía")
    @Size(min = 10, max = 10, message = "La cédula debe tener exactamente 10 caracteres")
    @Column(unique = true, length = 10)
    private String cedula;

    private LocalDate fechaRegistro;
}
