package TP2SUNCHRONIZED;

public class Banque {
    private final double[] comptes;

    public Banque(int n, double soldeInitial) {
        comptes = new double[n];
        java.util.Arrays.fill(comptes, soldeInitial);
    }

    public synchronized void transferer(int de, int vers, double m) throws InterruptedException {
        while (comptes[de] < m) {
            wait();                          // libère le verrou et attend
        }
        comptes[de] -= m;
        comptes[vers] += m;
        notifyAll();                         // réveille les threads en attente
    }

    public synchronized double soldeTotal() {
        double somme = 0;
        for (double c : comptes) somme += c;
        return somme;
    }

    public int size() { return comptes.length; }
}