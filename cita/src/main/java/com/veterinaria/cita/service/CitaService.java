package com.veterinaria.cita.service;

import com.veterinaria.cita.dto.CitaRequestDTO;
import com.veterinaria.cita.dto.CitaResponseDTO;

import java.util.List;

public interface CitaService {
    CitaResponseDTO registrarCita(CitaRequestDTO requestDTO);

    List<CitaResponseDTO> listarCitas();

    CitaResponseDTO obtenerCitaPorId(Long id);

    CitaResponseDTO actualizarCita(Long id, CitaRequestDTO requestDTO);

    void eliminarCita(Long id);
}
