package exercicisUD3.exercici3pt6;

import java.io.*;
import java.net.*;
import java.util.regex.*;

public class Client {

    public static void main(String[] args) {

        try {
            // Comprovem que s'introdueixin bé els arguments.
            if (args.length < 3) {
                System.out.println("Uso: java Client <puerto> <nombre>");
                return;
            }

            // Transforma per exemple el localhost a una ip.
            InetAddress dirreccioServidor = InetAddress.getByName(args[0]);

            // Port del servidor.
            int portServidor = Integer.parseInt(args[1]);

            // Nom del client.
            String nomClient = args[2];

            // Creem el Socket.
            DatagramSocket socket = new DatagramSocket();

            // Declarem un String per a la salutació.
            String salutacio = "@hola#" + nomClient + "@";

            // Creem un array de bytes, per poder transportar el missatge per UDP.
            byte[] dades = salutacio.getBytes(java.nio.charset.StandardCharsets.UTF_8);

            // Creem el paquet d'UDP.
            DatagramPacket paquet = new DatagramPacket(
                    dades,
                    dades.length,
                    dirreccioServidor,
                    portServidor
            );

            // Creem un buffer per emmagatzemar les dades rebudes.
            byte[] bufferResposta = new byte[1024];

            // Creem un paquet per rebre la resposta.
            DatagramPacket paquetResposta = new DatagramPacket(
                    bufferResposta,
                    bufferResposta.length
            );

            // Permetem l'enví del broadcast.
            socket.setBroadcast(true);

            // Enviem el packet amb el mètode .send().
            socket.send(paquet);

            // Posem un temps máxim d'un segon.
            socket.setSoTimeout(1000);

            while (true) {
                try {
                    // Veiem la longitud del paquet.
                    paquetResposta.setLength(bufferResposta.length);

                    // Rebem el paquet de resposta.
                    socket.receive(paquetResposta);

                    if (paquetResposta.getPort() == portServidor) {

                        // Passem les dades rebudes a text.
                        String resposta = new String(
                                paquetResposta.getData(),
                                0,
                                paquetResposta.getLength(),
                                java.nio.charset.StandardCharsets.UTF_8
                        );

                        // Definim el format que esperem rebre.
                        Pattern patSalutacio = Pattern.compile("@hola#(.+)@");
                        Matcher m = patSalutacio.matcher(resposta);

                        // Comprovem que el que hem rebut compleix el format.
                        if (m.matches()) {
                            // Extraíem el nom del servidor.
                            String nomServidor = m.group(1);
                            System.out.println("Nom del servidor: " + nomServidor);

                        } else {
                            System.out.println("La resposta del servidor no té un format vàlid.");
                        }
                    }

                } catch (SocketTimeoutException e) {
                    // Ha passat un segon sense rebre cap resposta.
                    break;
                }
            }

            // Tanquem el socket.
            socket.close();

        } catch (IOException e) {
            System.out.printf("[Error]: %s\n", e);
        }
    }
}