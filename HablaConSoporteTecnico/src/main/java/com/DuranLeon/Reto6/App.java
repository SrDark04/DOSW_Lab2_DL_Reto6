package com.DuranLeon.Reto6;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * Hello world!
 *
 */
public class App {
    
    public static void main( String[] args ){
        List<Ticket> tickets = List.of(
            new Ticket("Problema con login", Nivel.BASICO, Prioridad.BAJA),
            new Ticket("Error crítico en instalación", Nivel.INTERMEDIO, Prioridad.ALTA),
            new Ticket("Caída del servidor", Nivel.AVANZADO, Prioridad.MEDIA),
            new Ticket("Problema de facturación", Nivel.BASICO, Prioridad.ALTA)
        );

        Tecnico basico = new TecnicoBasico();
        Tecnico intermedio = new TecnicoIntermedio();
        Tecnico avanzado = new TecnicoAvanzado();

        basico.setSiguiente(intermedio);
        intermedio.setSiguiente(avanzado);

        int i = 1;
        for (Ticket t : tickets) {
            basico.procesarTicket(t, i++);
        }

        System.out.println("\n--- Estadísticas ---");

        Map<Nivel, Long> resueltosPorNivel =
            tickets.stream()
                   .filter(Ticket::isResuelto)
                   .collect(Collectors.groupingBy(
                       Ticket::getNivel,
                       Collectors.counting()
                   ));

        long pendientes =
            tickets.stream()
                   .filter(t -> !t.isResuelto())
                   .count();

        double promedioPrioridad =
            tickets.stream()
                   .filter(Ticket::isResuelto)
                   .mapToInt(t -> t.getPrioridad().getValor())
                   .average()
                   .orElse(0);

        System.out.println("Tickets resueltos:");
        System.out.println("Básico: " + resueltosPorNivel.getOrDefault(Nivel.BASICO, 0L));
        System.out.println("Intermedio: " + resueltosPorNivel.getOrDefault(Nivel.INTERMEDIO, 0L));
        System.out.println("Avanzado: " + resueltosPorNivel.getOrDefault(Nivel.AVANZADO, 0L));
        System.out.println("Tickets pendientes: " + pendientes);
        System.out.println("Promedio de prioridad de tickets resueltos: " + promedioPrioridad);
    }
}
