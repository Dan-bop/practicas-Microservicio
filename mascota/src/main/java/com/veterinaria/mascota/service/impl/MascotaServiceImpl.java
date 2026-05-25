package com.veterinaria.mascota.service.impl;

import com.veterinaria.mascota.dto.MascotaRequestDTO;
import com.veterinaria.mascota.dto.MascotaResponseDTO;
import com.veterinaria.mascota.entity.Mascota;
import com.veterinaria.mascota.exception.ResourceNotFoundException;
import com.veterinaria.mascota.mapper.MascotaMapper;
import com.veterinaria.mascota.repository.MascotaRepository;
import com.veterinaria.mascota.service.MascotaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MascotaServiceImpl implements MascotaService {

    @Autowired
    private MascotaRepository mascotaRepository;

    @Autowired
    private MascotaMapper mascotaMapper;

    @Override
    public MascotaResponseDTO registrarMascota(MascotaRequestDTO requestDTO) {
        // 1. Convertir RequestDTO a Entidad
        Mascota mascota = mascotaMapper.toEntity(requestDTO);

        // 2. Guardar en Base de Datos
        Mascota nuevaMascota = mascotaRepository.save(mascota);

        // 3. Convertir Entidad a ResponseDTO y retornarlo
        return mascotaMapper.toResponseDto(nuevaMascota);
    }

    @Override
    public List<MascotaResponseDTO> listarTodas() {
        List<Mascota> mascotas = mascotaRepository.findAll();
        return mascotaMapper.toResponseDtoList(mascotas);
    }

    @Override
    public MascotaResponseDTO obtenerMascotaPorId(Long id) {
        Mascota mascota = mascotaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Mascota con ID " + id + " no encontrada"));
        return mascotaMapper.toResponseDto(mascota);
    }
}

