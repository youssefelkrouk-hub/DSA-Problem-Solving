package TP2ReentrantLock;

import java.util.concurrent.locks.*;

public class Banque {
    private final double[] comptes;
    private final Lock bankLock = new ReentrantLock();
    private final Condition soldeSuffisant = bankLock.newCondition();

    public Banque(int n, double soldeInitial) {
        comptes = new double[n];
        java.util.Arrays.fill(comptes, soldeInitial);
    }

    public void transferer(int de, int vers, double m) throws InterruptedException {
        bankLock.lock();
        try {
            while (comptes[de] < m)          // while, pas if
                soldeSuffisant.await();
            comptes[de] -= m;
            comptes[vers] += m;
            soldeSuffisant.signalAll();
        } finally {
            bankLock.unlock();
        }
    }

    public double soldeTotal() {
        bankLock.lock();
        try {
            double somme = 0;
            for (double c : comptes) somme += c;
            return somme;
        } finally {
            bankLock.unlock();
        }
    }

    public int size() { return comptes.length; }
} 
