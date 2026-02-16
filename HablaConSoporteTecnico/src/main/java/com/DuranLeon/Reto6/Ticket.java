package com.DuranLeon.Reto6;

public class Ticket {
    private String descripcion;
    private Nivel nivel;
    private Prioridad prioridad;
    private boolean resuelto;

    public Ticket(String descripcion, Nivel nivel, Prioridad prioridad) {
        this.descripcion = descripcion;
        this.nivel = nivel;
        this.prioridad = prioridad;
        this.resuelto = false;
    }

    public String getDescripcion() { return descripcion; }
    public Nivel getNivel() { return nivel; }
    public Prioridad getPrioridad() { return prioridad; }
    public boolean isResuelto() { return resuelto; }
    public void setResuelto(boolean resuelto) { this.resuelto = resuelto; }
}
