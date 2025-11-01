package org.example;

import java.io.IOException;
import java.net.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) throws IOException {
        Scanner s = new Scanner(System.in);
        DatagramSocket socket = new DatagramSocket();
        //Prépare un paquet UDP contenant le message, l’adresse du serveur et le port.
        System.out.println("Entrez un message :");
        String ch=s.nextLine();
        int length = ch.length();
        byte buffer[] = ch.getBytes();
        DatagramPacket donneesEmises = new DatagramPacket(buffer,length, InetAddress.getByName("localhost"), 1234);
        socket.send(donneesEmises);
    }
}
