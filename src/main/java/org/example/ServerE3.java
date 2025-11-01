package org.example;

import java.net.*;
import java.util.*;
import java.util.concurrent.*;

public class ServerE3 {
    private static final int PORT = 1234;
    private static final int BUFFER_SIZE = 1024;
    private static Set<InetSocketAddress> clients = ConcurrentHashMap.newKeySet();
    private static byte[] buffer = new byte[BUFFER_SIZE];

    public static void main(String[] args) throws Exception {
        DatagramSocket socket = new DatagramSocket(PORT);
        System.out.println("Serveur de chat UDP démarré sur le port " + PORT);

        while (true) {
            // Réception d'un message
            DatagramPacket paquet = new DatagramPacket(buffer, BUFFER_SIZE);
            socket.receive(paquet);

            // Enregistrement du client
            InetSocketAddress clientAddress = new InetSocketAddress(
                    paquet.getAddress(),
                    paquet.getPort()
            );

            if (!clients.contains(clientAddress)) {
                clients.add(clientAddress);
                System.out.println("Nouveau client connecté: " + clientAddress);
            }

            // Traitement du message dans un thread séparé
            new Thread(new ClientHandler(socket, paquet, clientAddress)).start();
        }
    }

    static class ClientHandler implements Runnable {
        private DatagramSocket socket;
        private DatagramPacket paquet;
        private InetSocketAddress expediteur;

        public ClientHandler(DatagramSocket socket, DatagramPacket paquet, InetSocketAddress expediteur) {
            this.socket = socket;
            this.paquet = paquet;
            this.expediteur = expediteur;
        }

        @Override
        public void run() {
            try {
                String message = new String(paquet.getData(), 0, paquet.getLength());
                System.out.println("Message de " + expediteur + ": " + message);

                // Diffusion à tous les autres clients
                diffuserMessage(message, expediteur);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        private void diffuserMessage(String message, InetSocketAddress expediteur) throws Exception {
            byte[] data = message.getBytes();

            for (InetSocketAddress client : clients) {
                if (!client.equals(expediteur)) {
                    DatagramPacket paquetDiffusion = new DatagramPacket(
                            data,
                            data.length,
                            client.getAddress(),
                            client.getPort()
                    );
                    socket.send(paquetDiffusion);
                }
            }
        }
    }
}