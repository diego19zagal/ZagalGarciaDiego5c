package com.ordinario.unidad.service;

import com.ordinario.unidad.model.EstadoPartida;
import com.ordinario.unidad.model.ModelJugador;
import com.ordinario.unidad.model.ModelPartida;
import com.ordinario.unidad.model.ModelTiro;
import com.ordinario.unidad.repository.RepositoryJugador;
import com.ordinario.unidad.repository.RepositoryPartida;
import com.ordinario.unidad.repository.RepositoryTiro;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class ServiceTiro {

    @Autowired
    private RepositoryTiro repositoryTiro;

    @Autowired
    private RepositoryPartida repositoryPartida;

    @Autowired
    private RepositoryJugador repositoryJugador;


    @Transactional
    public ModelTiro realizarTiro(Long partidaId) {
        ModelPartida partida = repositoryPartida.findById(partidaId).orElseThrow(() -> new RuntimeException("todavia no hay partida"));

        if (partida.getEstado() != EstadoPartida.EN_JUEGO) {

            throw new RuntimeException
                    ("si no la partida todavia no esta en ply");
        }
        // dato random
        Random random = new Random();
        int valorDado1 = random.nextInt(6) + 1;
        int valorDado2 = random.nextInt(6) + 1;
        int suma = valorDado1 + valorDado2;

        ModelTiro tiro = new ModelTiro();
        tiro.setPartida(partida);
        tiro.setValorDado1(valorDado1);
        tiro.setValorDado2(valorDado2);
        tiro.setSuma(suma);
        // validacion para terminar partidaa
        if (suma == 7 || suma == 12) {tiro.setEsGanador(true);
            partida.setEstado(EstadoPartida.FINALIZADA); ModelJugador jugador = partida.getJugador();
            jugador.setSaldo(jugador.getSaldo() + (partida.getApuesta() * 2));

            repositoryJugador.save(jugador);repositoryPartida.save(partida);

        } else if
        (suma == 2 || suma == 3 || suma == 13) {tiro.setEsGanador(false);
            partida.setEstado
                    (EstadoPartida.FINALIZADA);
            repositoryPartida.save(partida);
        } else
        {tiro.setEsGanador
                (false);}

        return repositoryTiro.save(tiro);
    }
}