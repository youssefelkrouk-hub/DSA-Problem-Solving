package RMIserver;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;
import java.sql.Date;
import java.util.List;
import java.util.ArrayList;


public class BanqueRmiService extends UnicastRemoteObject implements IBanqueRemote {
    public BanqueRmiService() throws RemoteException { 
        super();
    }

    @Override
    public double conversion(double mt) throws RemoteException {
        System.out.println("Appel de la methode conversion avec le parametre : " + mt);
        return mt * 11.3;
    }

    @Override
    public Compte consulterCompte(int code) throws RemoteException {
        System.out.println("Appel de la methode consulterCompte avec le parametre : " + code);
        return new Compte(code, Math.random() * 9000, new Date(System.currentTimeMillis()));
    }

    @Override
    public List<Compte> ListComptes() throws RemoteException {
        System.out.println("Appel de la methode ListComptes");
        List<Compte> comptes = new ArrayList<>();
        comptes.add(new Compte(1, Math.random() * 9000, new Date(System.currentTimeMillis())));
        comptes.add(new Compte(2, Math.random() * 9000, new Date(System.currentTimeMillis())));
        comptes.add(new Compte(3, Math.random() * 9000, new Date(System.currentTimeMillis())));
        return comptes;
    }
    
}