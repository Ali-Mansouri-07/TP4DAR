package org.example;

import java.net.*;
import java.util.Scanner;

public class ClientE3 {
    private static final String SERVEUR = "localhost";
    private static final int PORT = 1234;

    public static void main(String[] args) throws Exception {
        Scanner scanner = new Scanner(System.in);

        // Demander le nom d'utilisateur
        System.out.print("Entrez votre nom d'utilisateur: ");
        String username = scanner.nextLine();

        // Création du socket client
        DatagramSocket socket = new DatagramSocket();

        // Thread pour la réception des messages
        Thread receptionThread = new Thread(new ReceptionMessages(socket));
        receptionThread.start();

        System.out.println("Client de chat démarré. Tapez vos messages:");

        // Envoi des messages
        while (true) {
            String message = scanner.nextLine();

            if (message.equalsIgnoreCase("quit")) {
                break;
            }

            String messageComplet = "[" + username + "] : " + message;
            byte[] data = messageComplet.getBytes();

            InetAddress adresseServeur = InetAddress.getByName(SERVEUR);
            DatagramPacket paquet = new DatagramPacket(
                    data,
                    data.length,
                    adresseServeur,
                    PORT
            );

            socket.send(paquet);
        }

        socket.close();
        System.exit(0);
    }

    static class ReceptionMessages implements Runnable {
        private DatagramSocket socket;
        private byte[] buffer = new byte[1024];

        public ReceptionMessages(DatagramSocket socket) {
            this.socket = socket;
        }

        @Override
        public void run() {
            try {
                while (true) {
                    DatagramPacket paquet = new DatagramPacket(buffer, buffer.length);
                    socket.receive(paquet);

                    String message = new String(paquet.getData(), 0, paquet.getLength());
                    System.out.println("\n" + message + "\nVous: ");
                }
            } catch (Exception e) {
                if (!socket.isClosed()) {
                    e.printStackTrace();
                }
            }
        }
    }
}