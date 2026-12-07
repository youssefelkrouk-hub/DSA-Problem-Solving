package ProblemTickets;

public class ClientVente  implements Runnable{
    private final SystemVente systemVente;
    private final String clientName;

    public ClientVente(SystemVente systemVente, String clientName) {
        this.systemVente = systemVente;
        this.clientName = clientName;
    }

    @Override
    public void run() {
        systemVente.vendreTicket(clientName);
    }
    
}
