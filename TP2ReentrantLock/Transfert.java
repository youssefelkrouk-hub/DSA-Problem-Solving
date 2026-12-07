package TP2ReentrantLock;

public class Transfert implements Runnable {
    private final Banque banque;
    private final int de;
    private final double max;

    public Transfert(Banque banque, int de, double max) {
        this.banque = banque; this.de = de; this.max = max;
    }

    @Override
    public void run() {
        try {
            while (true) {
                int vers = (int) (banque.size() * Math.random());
                if (vers == de) continue;
                double montant = max * Math.random();
                banque.transferer(de, vers, montant);
                System.out.printf("Total = %.2f%n", banque.soldeTotal());
                Thread.sleep((int) (10 * Math.random()));
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
    

