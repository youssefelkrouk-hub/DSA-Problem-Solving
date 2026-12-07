package TPTHREAD;

public class partager implements Runnable {
    private Exo3_Comptebancaire compte;

    public partager(Exo3_Comptebancaire compte) {
        this.compte = compte;
    }

    @Override
    public void run() {
        while (true) {
            if (!demanderRetrait(200)) {
                System.out.println("Solde insuffisant pour " + Thread.currentThread().getName());
                break;
            }
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private synchronized boolean demanderRetrait(double montant) {
        //synchronized (compte) {   // le verrou est le compte partage
            if (compte.getSolde() >= montant) {
                System.out.println(Thread.currentThread().getName() + " a retire " + montant);
                compte.retirer(montant);
                System.out.println("Montant restant : " + compte.getSolde());
                return true;
            }
            return false;
        }
    }
