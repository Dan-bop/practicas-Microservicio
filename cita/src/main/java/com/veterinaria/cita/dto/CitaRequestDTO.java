package com.veterinaria.cita.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class CitaRequestDTO {
    private Long mascotaId;
    private String motivo;
    private LocalDate fechaCita;
}
