package TCP;
import java.io.*;
import java.net.*;
import java.util.ArrayList;

public class ServeurChat {

    static final int PORT = 1234;
    static ArrayList<Socket> clients = new ArrayList<>();

    public static void main(String[] args) throws IOException {

        ServerSocket serverSocket = new ServerSocket(PORT);

        try {
            while (true) {

                System.out.println("Waiting for a client ...");

                Socket socket = serverSocket.accept();
                clients.add(socket);

                System.out.println("Client connected: " + socket.getInetAddress());

                // Création du thread directement dans le main
                new Thread(() -> {
                    try {
                        BufferedReader in = new BufferedReader(
                            new InputStreamReader(socket.getInputStream())
                        );

                        String message;

                        while ((message = in.readLine()) != null) {
                            System.out.println("Client " + clients.indexOf(socket) + ": " + message);
                        }

                        socket.close();

                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }).start();
            }

        } finally {
            serverSocket.close();
        }
    }
}