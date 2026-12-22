
package revision;

import java.net.*;
import java.io.*;

public class TCPserver {

    public static void main(String[] args) {

        ServerSocket serverSocket = null;

        try {
            // 1. Création du serveur TCP
            serverSocket = new ServerSocket(5000);

            System.out.println("Serveur TCP démarré !");

            // 2. Accepter plusieurs clients
            while (true) {

                Socket socket = serverSocket.accept();

                System.out.println("Nouveau client connecté !");

                // 3. Créer un thread pour chaque client
                new ClientHandler(socket).start();
            }

        } catch (IOException e) {
            System.out.println("Erreur serveur : " + e.getMessage());
        }
        finally {
            // 4. Fermeture du serveur
            try {
                serverSocket.close();
            } catch (IOException e) {
                System.out.println("Erreur lors de la fermeture du serveur.");
            }
        }
    }
}


class ClientHandler extends Thread {

    private Socket clientSocket;

    public ClientHandler(Socket socket) {
        this.clientSocket = socket;
    }

    @Override
    public void run() {

        try {
            // 1. Réception des données
            BufferedReader in = new BufferedReader(
                new InputStreamReader(clientSocket.getInputStream())
            );

            // 2. Envoi des données
            PrintWriter out = new PrintWriter(
                clientSocket.getOutputStream(), true
            );

            // 3. Lire la requête du client
            String request = in.readLine();

            System.out.println("Requête reçue : " + request);

            // 4. Vérifier que la requête n'est pas vide
            if (request == null || request.trim().isEmpty()) {
                out.println("Erreur : requête vide !");
                return;
            }

            // 5. Découper la requête
            String[] parts = request.trim().split("\\s+");

            // 6. Vérifier le format
            if (parts.length != 3) {
                out.println("Erreur : format attendu : add 10 15");
                return;
            }

            // 7. Identifier l'opération
            String operation = parts[0];

            // 8. Convertir les paramètres en entiers
            int a = Integer.parseInt(parts[1]);
            int b = Integer.parseInt(parts[2]);

            int result;

            // 9. Effectuer le calcul
            if (operation.equals("add")) {

                result = a + b;

            } else if (operation.equals("multiply")) {

                result = a * b;

            } else {

                out.println("Erreur : opération inconnue !");
                return;
            }

            // 10. Envoyer le résultat au client
            out.println("Résultat : " + result);

            System.out.println("Résultat envoyé : " + result);

        } catch (NumberFormatException e) {

            System.out.println("Erreur : paramètres non numériques !");
            
        } catch (IOException e) {

            System.out.println("Erreur de communication : " + e.getMessage());

        } finally {

            // 11. Fermer la connexion
            try {
                clientSocket.close();
            } catch (IOException e) {
                System.out.println("Erreur lors de la fermeture du socket.");
            }
        }
    }
}
