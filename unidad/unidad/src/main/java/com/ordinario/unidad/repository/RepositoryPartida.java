package com.ordinario.unidad.repository;

import com.ordinario.unidad.model.ModelPartida;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RepositoryPartida extends JpaRepository<ModelPartida, Long> {
    List<ModelPartida> findByJugadorId(Long jugadorId);
}