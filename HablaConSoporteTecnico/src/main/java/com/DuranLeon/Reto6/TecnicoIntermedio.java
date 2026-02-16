package com.DuranLeon.Reto6;

public class TecnicoIntermedio extends Tecnico {
    
    @Override
    public void procesarTicket(Ticket ticket, int numero) {
        if (ticket.getNivel() == Nivel.INTERMEDIO && ticket.getPrioridad().getValor() <= Prioridad.ALTA.getValor()) {

            System.out.println("Ticket " + numero + ": Técnico Intermedio resolvió el problema.");
            ticket.setResuelto(true);
        } else if (siguiente != null) {
            System.out.println("Ticket " + numero + ": Técnico Intermedio no pudo resolver.");
            siguiente.procesarTicket(ticket, numero);
        }
    }

}
