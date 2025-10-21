package com.example.stockify.movimiento.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.time.ZonedDateTime;

@Entity
@Data
@Table(name = "movimientos")
public class Movimiento {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tipo_movimiento")
    private TipoMovimiento tipoMovimiento;

    @Column(name = "cantidad")
    private Integer cantidad;

    @Column(name = "costo_unitario")
    private Double costoUnitario;

    @Column(name = "costo_total")
    private Double costoTotal;

    @Column(name = "fecha_movimiento")
    private ZonedDateTime fechaMovimiento = ZonedDateTime.now();

    @Column(name = "observacion")
    private String observacion;

    @Column(name = "origen")
    private String origen;

}
