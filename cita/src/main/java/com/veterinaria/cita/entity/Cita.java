package com.veterinaria.cita.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Table(name = "citas")
@Data
public class Cita {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;

    @Column(name = "mascota_id")
    private Long mascotaId;

    @Column(name = "nombre_mascota")
    private String nombreMascota;

    @Column(name = "nombre_duenio")
    private String nombreDuenio;

    private String motivo;

    @Column(name = "fecha_cita")
    private LocalDate fechaCita;

    private String estado;
}

