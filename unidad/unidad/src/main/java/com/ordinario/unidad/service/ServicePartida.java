package com.ordinario.unidad.service;

import com.ordinario.unidad.model.EstadoPartida;
import com.ordinario.unidad.model.ModelJugador;
import com.ordinario.unidad.model.ModelPartida;
import com.ordinario.unidad.repository.RepositoryJugador;
import com.ordinario.unidad.repository.RepositoryPartida;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ServicePartida {

    @Autowired
    private RepositoryPartida repositoryPartida;
    @Autowired
    private RepositoryJugador repositoryJugador;
    @Transactional
    public ModelPartida iniciarPartida(Long jugadorId, double apuesta) {
        ModelJugador jugador = repositoryJugador.findById(jugadorId).orElseThrow(() -> new RuntimeException("no hay jugador"));


        if
        (!jugador.isActivo())
        {throw new RuntimeException("todav]ia no hay jugador");
        }


        if (jugador.getSaldo() < apuesta) {throw new RuntimeException("ya no hay saldo");
        }


        jugador.setSaldo(jugador.getSaldo() - apuesta);
        repositoryJugador.save(jugador);


        ModelPartida partida = new ModelPartida();partida.setJugador(jugador);partida.setApuesta(apuesta);
        partida.setFecha(LocalDateTime.now());partida.setEstado(EstadoPartida.EN_JUEGO);

        return repositoryPartida.save(partida);
    }


    public ModelPartida finalizarPartidaManual(Long partidaId) {ModelPartida partida = repositoryPartida.findById(partidaId)
                .orElseThrow(() -> new RuntimeException("todav]a no inicia la partida"));

        partida.setEstado(EstadoPartida.FINALIZADA);return repositoryPartida.save(partida);
    }


    public List<ModelPartida> obtenerHistorialPartidas(Long jugadorId) {return repositoryPartida.findByJugadorId(jugadorId);
    }
}