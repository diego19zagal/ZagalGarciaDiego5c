package com.ordinario.unidad.repository;

import com.ordinario.unidad.model.ModelJugador;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryJugador extends JpaRepository<ModelJugador, Long> {
}