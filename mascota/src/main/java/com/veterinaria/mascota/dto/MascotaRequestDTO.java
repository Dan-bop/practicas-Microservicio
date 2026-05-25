package com.veterinaria.mascota.dto;

import lombok.Data;

@Data
public class MascotaRequestDTO {
    private String nombre;
    private String especie;
    private String raza;
    private Integer edad;
    private String nombreDuenio;
}
