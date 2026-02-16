package com.DuranLeon.Reto6;

public class TecnicoBasico extends Tecnico {

    public void procesarTicket(Ticket ticket, int numero) {
        if (ticket.getNivel() == Nivel.BASICO && ticket.getPrioridad().getValor() <= Prioridad.MEDIA.getValor()) {

            System.out.println("Ticket " + numero + ": Técnico Básico resolvió el problema.");
            ticket.setResuelto(true);
        } else if (siguiente != null) {
            System.out.println("Ticket " + numero + ": Técnico Básico no pudo resolver.");
            siguiente.procesarTicket(ticket, numero);
        }
    }
    
}
