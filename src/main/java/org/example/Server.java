package org.example;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.SocketException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Server {
    static byte buffer[] = new byte[1024];

    public static void main(String[] args) throws IOException {

        DatagramSocket socket = new DatagramSocket(1234);
        System.out.println("Lancement du serveur");
        while (true) {
            //Le serveur attend un paquet UDP.
            DatagramPacket paquet = new DatagramPacket(buffer,buffer.length);
            socket.receive(paquet);
            int taille = paquet.getLength();
            String donnees = new String(paquet.getData(),0, taille);
            System.out.println("Donnees reçues = "+donnees+"\nAdresse= "+ paquet.getAddress()+"\nPort= "+ paquet.getPort());
        }
    }
}