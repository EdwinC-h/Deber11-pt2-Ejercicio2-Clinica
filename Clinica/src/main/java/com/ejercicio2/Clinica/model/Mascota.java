package com.ejercicio2.Clinica.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Mascota {
    private int id;
    private String nombre;
    private String especie;
    private String fechaNacimiento;
    private String propietario;
}
