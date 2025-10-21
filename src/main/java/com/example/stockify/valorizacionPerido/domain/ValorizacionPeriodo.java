package com.example.stockify.valorizacionPerido.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.time.ZonedDateTime;

@Entity
@Data
@Table(name = "valorizacion_pedidos")
public class ValorizacionPeriodo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "perido")
    private ZonedDateTime perido;

    @Column(name = "metodo_valorizacion")
    private MetodoValorizacion metodoValorizacion;

    @Column(name = "valor_inventario")
    private Double valorInventario;

    @Column(name = "costo_ventas")
    private Double costoVentas;

    @Column(name = "fecha_cierre")
    private ZonedDateTime fechaCierre;

    @Column(name = "observaciones")
    private String observaciones; //Podria ser un List
}
