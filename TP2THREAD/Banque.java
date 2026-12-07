package TP2THREAD;

public class Banque {
    private final double[] comptes;

    public Banque(int n, double soldeInitial) {
        comptes = new double[n];
        java.util.Arrays.fill(comptes, soldeInitial);
    }

    public void transferer(int de, int vers, double m) throws InterruptedException {
        if (comptes[de] < m) return;
        comptes[de] -= m;
        Thread.sleep(1);          // élargit la fenêtre de la race condition
        comptes[vers] += m;
    }

    public double soldeTotal() {
        double somme = 0;
        for (double c : comptes) somme += c;
        return somme;
    }

    public int size() { return comptes.length; }
}