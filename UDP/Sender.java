package UDP;

import java.io.*;
import java.net.*;
import java.util.Random;

public class Sender {

    public static void main(String[] args) throws IOException {

        String[] proverbes = {
            "Petit à petit, l'oiseau fait son nid.",
            "Qui ne risque rien n'a rien.",
            "Mieux vaut tard que jamais.",
            "L'habit ne fait pas le moine.",
            "Après la pluie, le beau temps."
        };

        // Choix aléatoire du proverbe
        Random random = new Random();

        int index = random.nextInt(proverbes.length);

        String message = proverbes[index];

        // Adresse du Receiver
        InetAddress adresse = InetAddress.getByName("localhost");

        // Transformation en tableau d'octets
        byte[] data = message.getBytes();

        // Création du socket UDP
        DatagramSocket socket = new DatagramSocket();

        // Création du paquet
        DatagramPacket packet = new DatagramPacket(
                data, data.length, adresse, 7676
        );

        // Envoi du paquet
        socket.send(packet);

        System.out.println("Proverbe envoyé : " + message);

        socket.close();
    }
}