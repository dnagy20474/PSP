
package exercicisUD3.exercici3pt3;

import java.io.*;
import java.net.*;
import java.util.*;

public class Exercici3pt3 {

    static void main(String[] args) {
        comprovarDireccion();
    }

    static void comprovarDireccion() {

        try {
            Enumeration<NetworkInterface> interfaces =
                    NetworkInterface.getNetworkInterfaces();

            boolean encontrada = false;

            while (interfaces.hasMoreElements()) {

                NetworkInterface interfaz = interfaces.nextElement();

                System.out.println("\nInterfaz: " + interfaz.getName());
                System.out.println("Activa: " + interfaz.isUp());
                System.out.println("Loopback: " + interfaz.isLoopback());

                if (!interfaz.isUp() || interfaz.isLoopback()) {
                    continue;
                }

                for (InterfaceAddress info : interfaz.getInterfaceAddresses()) {

                    InetAddress direccion = info.getAddress();

                    System.out.println("IP: " + direccion.getHostAddress());
                    System.out.println("Prefijo: " +
                            info.getNetworkPrefixLength());

                    if (direccion instanceof Inet4Address
                            && info.getNetworkPrefixLength() == 24) {

                        encontrada = true;

                        System.out.println("\nRed encontrada: " +
                                direccion.getHostAddress());

                        byte[] bytes = direccion.getAddress();

                        System.out.println("Comprobando direcciones...");

                        for (int i = 1; i < 255; i++) {

                            byte[] nuevaDireccion = {
                                    bytes[0],
                                    bytes[1],
                                    bytes[2],
                                    (byte) i
                            };

                            InetAddress candidato =
                                    InetAddress.getByAddress(nuevaDireccion);

                            if (candidato.isReachable(500)) {
                                System.out.println("Accesible: " +
                                        candidato.getHostAddress());
                            }
                        }
                    }
                }
            }

            if (!encontrada) {
                System.out.println("\nNo se ha encontrado ninguna interfaz " +
                        "activa con IPv4 y prefijo /24.");
            }

        } catch (IOException e) {
            System.out.println("[ERROR]: " + e.getMessage());
        }
    }
}