package com.veterinaria.cita.mapper;

import com.veterinaria.cita.dto.CitaRequestDTO;
import com.veterinaria.cita.dto.CitaResponseDTO;
import com.veterinaria.cita.entity.Cita;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CitaMapper {

    Cita toEntity(CitaRequestDTO requestDTO);

    CitaResponseDTO toResponseDto(Cita cita);

    List<CitaResponseDTO> toResponseDtoList(List<Cita> citas);
}