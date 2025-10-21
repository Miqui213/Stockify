package com.example.stockify.lote.infrastructure;

import com.example.stockify.lote.domain.Lote;
import org.springframework.data.repository.CrudRepository;

public interface LoteRepository extends CrudRepository<Lote, Integer> {
}
