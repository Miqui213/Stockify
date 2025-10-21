package com.example.stockify.valorizacionPerido.infrastructure;

import com.example.stockify.valorizacionPerido.domain.ValorizacionPeriodo;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ValorizacionPeriodoRepository extends JpaRepository<ValorizacionPeriodo, Integer> {
}
