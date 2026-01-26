package com.example.apiCrud.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class EstudianteActualizacionDTO {

    @Size(min = 3, max = 50)
    private String nombre;

    @Size(min = 3, max = 50)
    private String apellido;

    @Min(0)
    @Max(120)
    private Integer edad;

    @Email
    private String email;

    @Size(max = 100)
    private String carrera;


}
