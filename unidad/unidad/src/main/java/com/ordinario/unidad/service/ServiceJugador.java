package com.ordinario.unidad.service;

import com.ordinario.unidad.model.ModelJugador;
import com.ordinario.unidad.repository.RepositoryJugador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ServiceJugador {

    @Autowired
    private RepositoryJugador repositoryJugador;


    public ModelJugador recargarSaldo(Long jugadorId, double monto) {
        ModelJugador jugador = repositoryJugador.findById(jugadorId)
                .orElseThrow(() -> new RuntimeException("todav[ia no hay jugadpr"));
        jugador.setSaldo(jugador.getSaldo() + monto);
        return repositoryJugador.save(jugador);
    }
}