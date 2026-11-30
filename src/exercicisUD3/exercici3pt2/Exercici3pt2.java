
package exercicisUD3.exercici3pt2;

import java.net.*;
import java.util.*;

public class Exercici3pt2 {

    static void main(String[] args) {
        getNetworkInterfaces();
    }

    static void getNetworkInterfaces() {

        try {
            // Enumeration para todas las interfaces.
            Enumeration<NetworkInterface> interfaces =
                    NetworkInterface.getNetworkInterfaces();

            int total = 0;

            while (interfaces.hasMoreElements()) {

                NetworkInterface interfaz = interfaces.nextElement();

                total++;

                System.out.println("\n================================");
                System.out.println("INTERFAZ Nº " + total);
                System.out.println("================================");

                System.out.println("Nombre: " + interfaz.getName());
                System.out.println("Nombre descriptivo: " + interfaz.getDisplayName());
                System.out.println("Activa: " + interfaz.isUp());
                System.out.println("Loopback: " + interfaz.isLoopback());
                System.out.println("Virtual: " + interfaz.isVirtual());
                System.out.println("MTU: " + interfaz.getMTU());

                mostrarInformacion(interfaz);
            }

            System.out.println("\n================================");
            System.out.println("TOTAL DE INTERFACES: " + total);
            System.out.println("================================");

        } catch (SocketException se) {
            System.out.println("[ERROR]: " + se.getMessage());
        }
    }

    // Método para enseñar la información de la configuración IP
    static void mostrarInformacion(NetworkInterface interfaz) {

        String saltoLinea = "\n";

        for (InterfaceAddress info : interfaz.getInterfaceAddresses()) {

            InetAddress direccion = info.getAddress();

            System.out.println("IP: " + direccion.getHostAddress() + saltoLinea);

            System.out.println("Prefijo de red: /" +
                    info.getNetworkPrefixLength() + saltoLinea);

            if (direccion instanceof Inet4Address) {

                System.out.println("Tipo: IPv4" + saltoLinea);

                System.out.println("Mascara: " +
                        prefijoAMascara(info.getNetworkPrefixLength()) +
                        saltoLinea);

                System.out.println("Broadcast: " +
                        info.getBroadcast() + saltoLinea);

            } else if (direccion instanceof Inet6Address) {

                System.out.println("Tipo: IPv6" + saltoLinea);

                System.out.println("Broadcast: No existe en IPv6." +
                        saltoLinea);
            }
        }
    }

    static String prefijoAMascara(short prefijo) {

        int mascara = prefijo == 0 ? 0 : -1 << (32 - prefijo);

        return ((mascara >>> 24) & 255) + "." +
                ((mascara >>> 16) & 255) + "." +
                ((mascara >>> 8) & 255) + "." +
                (mascara & 255);
    }
}