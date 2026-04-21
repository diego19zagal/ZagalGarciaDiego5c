package com.ordinario.unidad.model.dto;

public class PartidaRequest {
    private Long jugadorId;
    private double apuesta;

    // Gets and stters para nuestros servic3
    public Long getJugadorId() { return jugadorId; }
    public void setJugadorId(Long jugadorId) { this.jugadorId = jugadorId; }
    public double getApuesta() { return apuesta; }
    public void setApuesta(double apuesta) { this.apuesta = apuesta; }
}