package RMIserver;
import java.rmi.*;
import java.util.List;
public class ClientRMI {
    public static void main(String[] args) throws Exception {
        // on va cree le stub de la part du client pour acceder a l'objet distant
        IBanqueRemote stub = (IBanqueRemote) (Naming.lookup("rmi://localhost:1099/BQ")); //casting de l'objet distant vers l'interface IBanqueRemote
        // maintenat on peut appeler les methodes de l'objet distant
        System.out.println(stub.conversion(1000));
        System.out.println("*****Consultation d'un Compte à distance : c'est de la programmation distribue*****"+"\n");
        Compte cp = stub.consulterCompte(1);
        System.out.println("Code: " + cp.getCode());
        System.out.println("Solde: " + cp.getSolde());
        System.out.println("Date de création: " + cp.getDateCreation());
        System.out.println("*****Liste des Comptes à distance : c'est de la programmation distribue*****"+"\n");
        List<Compte> cptes= stub.ListComptes();
        for (Compte compte : cptes) {
            System.out.println("Code: " + compte.getCode());
            System.out.println("Solde: " + compte.getSolde());
            System.out.println("Date de création: " + compte.getDateCreation());
            System.out.println("---------------------------");
        }
    }
}
