package com.veterinaria.cita.service.impl;

import com.veterinaria.cita.client.MascotaClient;
import com.veterinaria.cita.dto.CitaRequestDTO;
import com.veterinaria.cita.dto.CitaResponseDTO;
import com.veterinaria.cita.dto.MascotaResponseDTO;
import com.veterinaria.cita.entity.Cita;
import com.veterinaria.cita.mapper.CitaMapper;
import com.veterinaria.cita.repository.CitaRepository;
import com.veterinaria.cita.service.CitaService;
import feign.FeignException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitaServiceImpl implements CitaService {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private MascotaClient mascotaClient;

    @Autowired
    private CitaMapper citaMapper;

    @Override
    public CitaResponseDTO registrarCita(CitaRequestDTO requestDTO) {
        try {
            MascotaResponseDTO mascota = mascotaClient.obtenerPorId(requestDTO.getMascotaId());

            Cita cita = citaMapper.toEntity(requestDTO);
            cita.setNombreMascota(mascota.getNombre());
            cita.setNombreDuenio(mascota.getNombreDuenio());
            cita.setEstado("PROGRAMADA");

            Cita citaGuardada = citaRepository.save(cita);
            return citaMapper.toResponseDto(citaGuardada);

        } catch (FeignException.NotFound e) {
            throw new RuntimeException("Error: La mascota con ID " + requestDTO.getMascotaId() + " no existe.");
        }
    }

    @Override
    public List<CitaResponseDTO> listarCitas() {
        List<Cita> citas = citaRepository.findAll();
        return citaMapper.toResponseDtoList(citas);
    }

    @Override
    public CitaResponseDTO obtenerCitaPorId(Long id) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error: La cita con ID " + id + " no fue encontrada."));
        return citaMapper.toResponseDto(cita);
    }

    @Override
    public CitaResponseDTO actualizarCita(Long id, CitaRequestDTO requestDTO) {
        Cita citaExistente = citaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error: La cita con ID " + id + " no existe."));

        try {
            // Si modificaron el ID de la mascota, volvemos a validar por Feign
            if (!citaExistente.getMascotaId().equals(requestDTO.getMascotaId())) {
                MascotaResponseDTO nuevaMascota = mascotaClient.obtenerPorId(requestDTO.getMascotaId());
                citaExistente.setMascotaId(requestDTO.getMascotaId());
                citaExistente.setNombreMascota(nuevaMascota.getNombre());
                citaExistente.setNombreDuenio(nuevaMascota.getNombreDuenio());
            }

            // Actualizamos los demás campos de la cita
            citaExistente.setMotivo(requestDTO.getMotivo());
            citaExistente.setFechaCita(requestDTO.getFechaCita());

            Cita citaActualizada = citaRepository.save(citaExistente);
            return citaMapper.toResponseDto(citaActualizada);

        } catch (FeignException.NotFound e) {
            throw new RuntimeException("Error al actualizar: La nueva mascota con ID " + requestDTO.getMascotaId() + " no existe.");
        }
    }

    @Override
    public void eliminarCita(Long id) {
        Cita cita = citaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Error: La cita con ID " + id + " no existe."));
        citaRepository.delete(cita);
    }
}