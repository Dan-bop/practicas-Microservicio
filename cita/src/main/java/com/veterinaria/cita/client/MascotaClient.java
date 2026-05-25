package com.veterinaria.cita.client;

import com.veterinaria.cita.dto.MascotaResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "mascota-service", url = "http://localhost:8081/api/v1/mascotas")
public interface MascotaClient {

    @GetMapping("/{id}")
    MascotaResponseDTO obtenerPorId(@PathVariable("id") Long id);
}
