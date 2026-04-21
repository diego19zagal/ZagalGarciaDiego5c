package com.ordinario.unidad.controller;

import com.ordinario.unidad.model.ModelTiro;
import com.ordinario.unidad.service.ServiceTiro;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/tiros")
public class ControllerTiro {

    @Autowired
    private ServiceTiro serviceTiro;

    @PostMapping("/realizar/{partidaId}")
    public ResponseEntity<ModelTiro>
    realizarTiro
            (@PathVariable Long partidaId)
    {
        // probar segundo commit
        return ResponseEntity.ok
                (serviceTiro.realizarTiro(partidaId));
    }
}