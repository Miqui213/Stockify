package com.example.stockify.recetaBase.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.time.ZonedDateTime;

@Entity
@Data
@Table(name = "recetas_base")
public class RecetaBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre_plato")
    private String nombrePlato;

    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "pociones_base")
    private Integer pocionesBase;

    @Column(name = "unidad_porcion")
    private String unidadPorcion;

    @Column(name = "fecha_creacion")
    private ZonedDateTime fechaCreacion;

    @Column(name = "activo")
    private Boolean activo;

}
