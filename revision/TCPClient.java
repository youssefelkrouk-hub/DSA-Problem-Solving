package revision;

import java.net.Socket;
import java.io.*;
import java.util.Scanner;

public class TCPClient {

    public static void main(String[] args) {

        try {
            // 1. Connexion au serveur TCP
            Socket socket = new Socket("localhost", 5000);

            // 2. Flux de communication ...
            PrintWriter out = new PrintWriter(
                socket.getOutputStream(), true
            );

            BufferedReader in = new BufferedReader(
                new InputStreamReader(socket.getInputStream())
            );

            Scanner sc = new Scanner(System.in);

            // 3. Saisie de la requête
            System.out.print("Entrez votre opération : ");
            String request = sc.nextLine();

            // 4. Envoi au serveur
            out.println(request);

            // 5. Réception de la réponse
            String response = in.readLine();

            // 6. Affichage
            System.out.println("Réponse du serveur : " + response);

            // 7. Fermeture
            socket.close();
            sc.close();

        } catch (IOException e) {
            System.out.println("Erreur de connexion : " + e.getMessage());
        }
    }
}
