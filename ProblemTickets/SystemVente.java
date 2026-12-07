package ProblemTickets;

import java.util.ArrayList;
import java.util.List;

public class SystemVente {
    private final List<Integer> ticketsDisponibles= new ArrayList<>();

    public SystemVente(int nombreTickets) {
        for (int i = 1; i <= nombreTickets; i++) {
            ticketsDisponibles.add(i);
        }
    }
    public synchronized void vendreTicket(String clientName){
        if (ticketsDisponibles.isEmpty()) {
            System.out.println("Désolé " + clientName + ", tous les tickets ont été vendus.");
        } else {
            int ticketVendu = ticketsDisponibles.remove(0);
            System.out.println("Ticket " + ticketVendu + " vendu à " + clientName);
        }
        
    }


}
