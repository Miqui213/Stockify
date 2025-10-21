package com.example.stockify.lote.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.time.ZonedDateTime;

@Entity
@Data
@Table(name = "lotes")
public class Lote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "codigo_lote", nullable = false, unique = true)
    private String codigoLote;

    @Column(name = "fecha_compra")
    private ZonedDateTime fechaCompra = ZonedDateTime.now();

    @Column(name = "costo_unitario")
    private Double costoUnitario;

    @Column(name = "costo_total")
    private Double costoTotal;

    @Column(name = "cantidad_inicial")
    private Integer cantidadInicial;

    @Column(name = "cantidad_disponible")
    private Integer cantidadDisponible;

    @Column(name = "fecha_vencimiento")
    private ZonedDateTime fechaVencimiento;
}
