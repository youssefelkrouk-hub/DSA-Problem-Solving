package TPTHREAD;

public class Mainexo3 {
    public static void main(String[] args) {
        int maxDistance = 8; // Set the maximum distance for the race

        Lievre lievre = new Lievre(maxDistance);
        Tortue tortue = new Tortue(maxDistance);

        lievre.start();
        tortue.start();
    }
}
