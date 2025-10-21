package com.example.stockify.almacen.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.time.ZonedDateTime;

@Entity
@Data
@Table(name = "almacenes")
public class Almacen {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "ubicacion")
    private String ubicacion;

    @Column(name = "responsable")
    private String responsable;

    @Column(name = "capacidad_maxima")
    private Integer capacidadMaxima;

    @Column(name = "fecha_creacion")
    private ZonedDateTime fechaCreacion = ZonedDateTime.now();

}
