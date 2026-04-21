package com.ordinario.unidad.controller;

import com.ordinario.unidad.model.ModelJugador;
import com.ordinario.unidad.service.ServiceJugador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/jugadores")
public class ControllerJugador {

    @Autowired
    private ServiceJugador serviceJugador;

    @PostMapping("/{id}/recargar")
    public ResponseEntity<ModelJugador>
    recargarSaldo
            (@PathVariable Long id,
                  @RequestParam double monto) {
        return ResponseEntity.ok
                (serviceJugador.recargarSaldo(id, monto));
    }
}