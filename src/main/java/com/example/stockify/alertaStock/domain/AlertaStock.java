package com.example.stockify.alertaStock.domain;

import jakarta.persistence.*;
import lombok.Data;

import java.time.ZonedDateTime;

@Entity
@Data
@Table(name = "alertas_stock")
public class AlertaStock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "mensaje")
    private String mensaje;

    @Column(name = "fecha_alerta")
    private ZonedDateTime fechaAlerta;

    @Column(name = "atendido")
    private Boolean atendido;

    @Column(name = "prioridad")
    private Prioridad prioridad;
}
