package com.veterinaria.mascota.service;

import com.veterinaria.mascota.dto.MascotaRequestDTO;
import com.veterinaria.mascota.dto.MascotaResponseDTO;

import java.util.List;

public interface MascotaService {
    MascotaResponseDTO registrarMascota(MascotaRequestDTO mascotaDTO);
    List<MascotaResponseDTO> listarTodas();
    MascotaResponseDTO obtenerMascotaPorId(Long id);

}
