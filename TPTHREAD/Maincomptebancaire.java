package TPTHREAD;

public class Maincomptebancaire {
    public static void main(String[] args) {
        Exo3_Comptebancaire compte = new Exo3_Comptebancaire(200);
        partager robin = new partager(compte);
        partager Snaji = new partager(compte);
        Thread t1 = new Thread(robin);
        Thread t2 = new Thread(Snaji);
        t1.start();
        t2.start();
    }
}
