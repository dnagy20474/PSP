package exercicisUD3.exercici3pt5;

import java.io.*;
import java.net.*;
import java.util.regex.*;

public class Servidor {

    public static void main(String[] args) {

        // Variable de tipus enter per al port.
        int port = Integer.parseInt(args[0]);

        // Variable per al nom, que podría ser el d'usuari.
        String nom = args[1];

        // Declarem un socket
        try {
            DatagramSocket socket = new DatagramSocket(port);

            // Amb el while(true), el servidor rep peticions contínuament.
            while (true) {
                // Declarem un array de bytes per a emmagatzemar el missatge.
                byte[] buffer = new byte[1024]; // (1024) reserva de bytes per al missatge

                // Creem un packet i li pasem el buffer.
                DatagramPacket packet = new DatagramPacket(buffer, buffer.length);

                // El socket rep és paquet.
                socket.receive(packet);

                // Declarem la variable per al missatge que rebrá del packet.
                String missatge = new String(packet.getData(), 0, packet.getLength());

                // Creem un Pattern per a la salutació.
                Pattern patSalutacio = Pattern.compile("@hola#(.+)@");

                // Creem un Matcher i assosiem el missatge.
                Matcher m = patSalutacio.matcher(missatge);

                // Comprovem si troba una coincidencia en el text.
                if (m.matches()) {
                    // Extraiem el nom amb m.group(1) i el guardem en la variable nomClient.
                    String nomClient = m.group(1);

                    // Declarem dos variables, un per l'Ip i altre per al port.
                    InetAddress adress = packet.getAddress();
                    port = packet.getPort();
                }

            }
        } catch (IOException e) {
            System.out.printf("[ERROR]: %s%n", e);
        }

    }
}