package exercicisUD3.exercici3pt6;

import java.io.*;
import java.net.*;
import java.util.regex.*;

public class Servidor {

    public static void main(String[] args) {

        // Comprovem que s'introdueixin bé els arguments.
        if (args.length < 2) {
            System.out.println("Uso: java Servidor <puerto> <nombre>");
            return;
        }

        // Variable de tipus enter per al port.
        int port = Integer.parseInt(args[0]);

        // Variable per al nom del servidor.
        String nom = args[1];

        // Declarem un socket.
        try {
            DatagramSocket socket = new DatagramSocket(port);

            System.out.println("Servidor " + nom + " escoltant en el port " + port);

            // Creem un Pattern per a la salutació.
            Pattern patSalutacio = Pattern.compile("@hola#(.+)@");

            // Amb el while(true), el servidor rep peticions contínuament.
            while (true) {

                // Declarem un array de bytes per a emmagatzemar el missatge.
                byte[] buffer = new byte[1024];

                // Creem un paquet i li passem el buffer.
                DatagramPacket packet =
                        new DatagramPacket(buffer, buffer.length);

                // El socket rep el paquet.
                socket.receive(packet);

                // Declarem la variable per al missatge que rebrà del paquet.
                String missatge = new String(
                        packet.getData(),
                        0,
                        packet.getLength(),
                        java.nio.charset.StandardCharsets.UTF_8
                );

                // Creem un Matcher i associem el missatge.
                Matcher m = patSalutacio.matcher(missatge);

                // Comprovem si troba una coincidència en el text.
                if (m.matches()) {

                    // Extraiem el nom del client.
                    String nomClient = m.group(1);

                    // Mostrem per consola el nom del client.
                    System.out.println("Client rebut: " + nomClient);

                    // Declarem variables per a la IP i el port del client.
                    InetAddress adress = packet.getAddress();
                    int portClient = packet.getPort();

                    // Guardem la resposta en una variable de tipus String.
                    String resposta = "@hola#" + nom + "@";

                    // Creem un array de dades de resposta.
                    byte[] dadesResposta = resposta.getBytes(
                            java.nio.charset.StandardCharsets.UTF_8
                    );

                    // Creem el paquet de resposta.
                    DatagramPacket paquetResposta = new DatagramPacket(
                            dadesResposta,
                            dadesResposta.length,
                            adress,
                            portClient
                    );

                    // Enviem el paquet amb send().
                    socket.send(paquetResposta);
                }
            }

        } catch (IOException e) {
            System.out.printf("[ERROR]: %s%n", e);
        }
    }
}