package com.veterinaria.cita.dto;

import lombok.Data;
import java.time.LocalDate;

@Data
public class CitaResponseDTO {
    private Long id;
    private Long mascotaId;
    private String nombreMascota;
    private String nombreDuenio;
    private String motivo;
    private LocalDate fechaCita;
    private String estado;
}
