package TPTHREAD;

public class Maincomptebancaire {
    public static void main(String[] args) {
        Exo3_Comptebancaire compte = new Exo3_Comptebancaire(1000);
        partager robin = new partager(compte);
        partager Snaji = new partager(compte);
        Thread t1 = new Thread(robin);
        t1.setName("Robin");
        Thread t2 = new Thread(Snaji);
        t2.setName("Sanji");

        
        t1.start();
        t2.start();
    }
}
