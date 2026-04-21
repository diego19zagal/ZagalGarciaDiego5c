package com.ordinario.unidad.repository;

import com.ordinario.unidad.model.ModelTiro;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryTiro extends JpaRepository<ModelTiro, Long> {
}