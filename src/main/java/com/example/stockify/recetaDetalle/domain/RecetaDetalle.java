package com.example.stockify.recetaDetalle.domain;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "receta_detalles")
public class RecetaDetalle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "cantidad_necesaria")
    private Integer cantidadNecesaria;

    @Column(name = "unidad_medida")
    private String unidadMedida;

    @Column(name = "producto_id")
    private Long productoId;

}
