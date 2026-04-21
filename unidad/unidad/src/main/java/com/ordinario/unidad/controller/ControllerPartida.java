package com.ordinario.unidad.controller;

import com.ordinario.unidad.model.ModelPartida;
import com.ordinario.unidad.model.dto.PartidaRequest;
import com.ordinario.unidad.service.ServicePartida;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/partidas")
public class ControllerPartida {

    @Autowired
    private ServicePartida servicePartida;

    @PostMapping("/iniciar")
    public ResponseEntity<ModelPartida>
    iniciarPartida
            (@RequestBody PartidaRequest request) {
        return ResponseEntity.ok(servicePartida.iniciarPartida(request.getJugadorId(), request.getApuesta()));
    }

    @PutMapping("/{id}/finalizar")
    public ResponseEntity<ModelPartida>
    finalizarPartida
            (@PathVariable Long id) {
        return ResponseEntity.ok(servicePartida.finalizarPartidaManual(id));
    }

    @GetMapping("/historial/{jugadorId}")
    public ResponseEntity<List<ModelPartida>>
    historialPartidas
            (@PathVariable Long jugadorId) {
        return ResponseEntity.ok
                (servicePartida.obtenerHistorialPartidas(jugadorId));
    }
}