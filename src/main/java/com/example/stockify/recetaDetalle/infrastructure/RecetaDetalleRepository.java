package com.example.stockify.recetaDetalle.infrastructure;

import com.example.stockify.recetaDetalle.domain.RecetaDetalle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RecetaDetalleRepository extends JpaRepository<RecetaDetalle, Long> {
}
