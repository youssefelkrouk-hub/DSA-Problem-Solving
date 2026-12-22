package revision;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIServer {

    public static void main(String[] args) {
        try {
            CalculatorImpl calculator = new CalculatorImpl();

            Registry registry = LocateRegistry.createRegistry(1099);

            registry.rebind("CalculatorService", calculator);

            System.out.println("Serveur RMI démarré !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}