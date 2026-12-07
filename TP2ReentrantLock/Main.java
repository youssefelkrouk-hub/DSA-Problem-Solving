package TP2ReentrantLock;

public class Main {
    public static void main(String[] args) {
        Banque banque = new Banque(100, 1000);
        for (int de = 0; de < 100; de++) {
            new Thread(new Transfert(banque, de, 1000)).start();
        }
    }
}
