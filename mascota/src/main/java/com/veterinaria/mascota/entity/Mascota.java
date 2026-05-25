package com.veterinaria.mascota.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name= "mascotas")
@Data
public class Mascota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private  String nombre;
    private  String especie;
    private  String raza;
    private  Integer edad;

    @Column(name = "nombre_duenio")
    private String nombreDuenio;
}
