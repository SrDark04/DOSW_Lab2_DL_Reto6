package com.DuranLeon.Reto6;

public class TecnicoAvanzado extends Tecnico {
    
    @Override
    public void procesarTicket(Ticket ticket, int numero) {
        if (ticket.getNivel() == Nivel.AVANZADO || ticket.getPrioridad() == Prioridad.ALTA) {

            System.out.println("Ticket " + numero + ": Técnico Avanzado resolvió el problema.");
            ticket.setResuelto(true);
        } else {
            System.out.println("Ticket " + numero + ": Ningún técnico disponible. Ticket pendiente de escalamiento.");
        }
    }

}
