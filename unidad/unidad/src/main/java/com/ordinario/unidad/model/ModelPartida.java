package com.ordinario.unidad.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class ModelPartida {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fecha;

    @Enumerated(EnumType.STRING)
    private EstadoPartida estado;

    private double apuesta; // Necesario para saber cuánto pagar si gana

    @ManyToOne
    @JoinColumn(name = "jugador_id")
    private ModelJugador jugador;

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public LocalDateTime getFecha() { return fecha; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }
    public EstadoPartida getEstado() { return estado; }
    public void setEstado(EstadoPartida estado) { this.estado = estado; }
    public double getApuesta() { return apuesta; }
    public void setApuesta(double apuesta) { this.apuesta = apuesta; }
    public ModelJugador getJugador() { return jugador; }
    public void setJugador(ModelJugador jugador) { this.jugador = jugador; }
}