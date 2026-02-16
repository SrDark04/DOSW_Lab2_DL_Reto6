package com.DuranLeon.Reto6;

public abstract class Tecnico {
    protected Tecnico siguiente;

    public void setSiguiente(Tecnico siguiente) {
        this.siguiente = siguiente;
    }

    public abstract void procesarTicket(Ticket ticket, int numero);
}
