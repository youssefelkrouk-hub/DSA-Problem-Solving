package ProblemTickets;

public class Simulationvente {
    public static void main(String[] args) {
        SystemVente systemVente = new SystemVente(50);
        for (int i = 1; i <= 100; i++)
            new Thread(new ClientVente(systemVente, "Client-" + i)).start();
    }
}
