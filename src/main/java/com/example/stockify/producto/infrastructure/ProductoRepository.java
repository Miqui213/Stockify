package com.example.stockify.producto.infrastructure;

import com.example.stockify.producto.domain.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}
