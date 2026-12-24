package RMIserver;

import java.rmi.*;
import java.rmi.registry.LocateRegistry;

public class ServeurRMI {
    public static void main(String[] args) throws Exception {
        LocateRegistry.createRegistry(1099); // Creation du registre RMI sur le port 1099
        BanqueRmiService banqueService = new BanqueRmiService(); // Creation de l'objet distant
        System.out.println("Serveur RMI demarre...");
        System.out.println("la reference de l'objet distant est : " + banqueService.toString());
        Naming.rebind("rmi://localhost:1099/BQ", banqueService); // Enregistrement de l'objet distant dans le registre RMI
        //le premier parametre est l'url du service, le deuxieme parametre est l'objet distant ,
        //  BQ est le nom du service 
        // banqueService est la reference de l'objet distant



    }
}