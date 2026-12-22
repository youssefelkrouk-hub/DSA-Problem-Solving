package UDP;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.Random;

public class Receiver {

    public static void main(String[] args) throws IOException {

        DatagramSocket socket = new DatagramSocket(7676);

        System.out.println("Receiver is waiting for messages...");

        while (true) {

            byte[] buffer = new byte[1024];

            DatagramPacket packet = new DatagramPacket(
                    buffer, buffer.length
            );

            socket.receive(packet);

            String proverbe = new String(
                    packet.getData(), 0, packet.getLength()
            );

            System.out.println("Proverbe reçu : " + proverbe);
        }
    }
}