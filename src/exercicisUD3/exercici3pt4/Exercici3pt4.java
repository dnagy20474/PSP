package exercicisUD3.exercici3pt4;

import java.io.IOException;
import java.net.*;

public class Exercici3pt4 {

    static void main(String[] args) {

        try {
            // Declaramos la variable host para sacar el nombre e IP, gracias al Objeto InetAddress.
            InetAddress host = InetAddress.getLocalHost();

            // Mostramos el nombre del host y la IP.
            System.out.println("Nombre del host: " + host.getHostName());
            System.out.println("Direccion IP: " + host.getHostAddress());
        } catch (IOException e) {
            System.out.printf("[ERROR]: %s", e);
        }
    }
}