package com.veterinaria.mascota.mapper;

import com.veterinaria.mascota.dto.MascotaRequestDTO;
import com.veterinaria.mascota.dto.MascotaResponseDTO;
import com.veterinaria.mascota.entity.Mascota;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MascotaMapper {

    Mascota toEntity(MascotaRequestDTO dto);

    MascotaResponseDTO toResponseDto(Mascota mascota);

    List<MascotaResponseDTO> toResponseDtoList(List<Mascota> mascotas);
}

