package TCP;

import java.io.*;
import java.net.*;
import java.util.Scanner;

public class ClientChat {

    static final int PORT = 1234;
    static final String HOST = "localhost";
    static int clientCount = 0;


    public static void main(String[] args) throws IOException {

        Socket socket = new Socket(HOST, PORT);

        System.out.println("Connected to server!");

        BufferedReader in = new BufferedReader(
            new InputStreamReader(socket.getInputStream())
        );

        PrintWriter out = new PrintWriter(
            socket.getOutputStream(), true
        );

        Scanner sc = new Scanner(System.in);

        // Thread de réception
        new Thread(() -> {
            try {
                String msg;
                while ((msg = in.readLine()) != null) {
                    System.out.println("Client " + clientCount + ": " + msg);
                }
            } catch (IOException e) {
                System.out.println("Connexion fermée.");
            }
        }).start();

        // Envoi des messages
        while (true) {
            String msg = sc.nextLine();

            if (msg.equalsIgnoreCase("exit")) {
                break;
            }

            out.println(msg);
        }

        socket.close();
        sc.close();
    }
}