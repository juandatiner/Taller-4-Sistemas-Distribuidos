/**
 * ============================================================
 *  PONTIFICIA UNIVERSIDAD JAVERIANA
 *  Introducción a los Sistemas Distribuidos - Taller 04
 * ============================================================
 *  Archivo    : cliUDPsocket.java
 *  Descripción: Cliente UDP que envía datagramas al servidor
 *               en el puerto 6000. No establece conexión previa;
 *               empaqueta cada mensaje en un DatagramPacket y lo
 *               despacha. Termina cuando el usuario escribe "fin".
 *               Uso: java cliUDPsocket <host_servidor>
 *  Autores    : Juan David Daza, Juan David Rincon, Juan Carlos Santamaria
 *  Fecha      : 8 de mayo de 2026
 * ============================================================
 */

import java.net.*;
import java.io.*;

/**
 * Cliente UDP: resuelve la dirección del servidor, crea un
 * DatagramSocket sin puerto fijo y envía paquetes de hasta
 * 256 bytes hasta que el usuario escriba "fin".
 */
public class cliUDPsocket {

    public static void main(String argv[]) {

        if (argv.length == 0) {
            System.err.println("Java socketudpcli servidor");
            System.exit(1);
        }

        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Prueba de sockets UDP (cliente)");

        DatagramSocket socket;
        InetAddress address;
        byte[] mensaje_bytes = new byte[256];
        String mensaje = "";
        DatagramPacket paquete;

        mensaje_bytes = mensaje.getBytes();

        try {
            System.out.print("Creando socket... ");
            /* Sin argumento de puerto: el SO asigna uno efímero */
            socket = new DatagramSocket();
            System.out.println("ok");

            System.out.print("Capturando direccion de host... ");
            address = InetAddress.getByName(argv[0]);
            System.out.println("ok");

            System.out.println("Introduce mensajes a enviar:");

            /* Cada iteración crea y envía un datagrama independiente */
            do {
                mensaje = in.readLine();
                mensaje_bytes = mensaje.getBytes();

                /* El paquete incluye datos, longitud, destino y puerto */
                paquete = new DatagramPacket(mensaje_bytes, mensaje.length(), address, 6000);

                socket.send(paquete);

            } while (!mensaje.startsWith("fin"));

        } catch (Exception e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}
