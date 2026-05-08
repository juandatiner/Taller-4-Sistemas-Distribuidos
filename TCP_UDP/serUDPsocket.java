/**
 * ============================================================
 *  PONTIFICIA UNIVERSIDAD JAVERIANA
 *  Introducción a los Sistemas Distribuidos - Taller 04
 * ============================================================
 *  Archivo    : serUDPsocket.java
 *  Descripción: Servidor UDP que escucha en el puerto 6000 y
 *               recibe datagramas enviados por un cliente.
 *               Sin conexión previa; cada paquete se recibe
 *               independientemente. Termina al recibir "fin".
 *  Autores    : Juan David Daza, Juan David Rincon, Juan Carlos Santamaria
 *  Fecha      : 8 de mayo de 2026
 * ============================================================
 */

import java.net.*;
import java.io.*;

/**
 * Servidor UDP: crea un DatagramSocket en el puerto 6000 y
 * espera paquetes en un búfer de 256 bytes. Imprime el
 * contenido de cada datagrama hasta recibir el texto "fin".
 */
public class serUDPsocket {

    public static void main(String argv[]) {

        System.out.println("Prueba de sockets UDP (servidor)");

        DatagramSocket socket;
        boolean fin = false;

        try {
            System.out.print("Creando socket... ");
            /* UDP no necesita ServerSocket; se escucha directamente */
            socket = new DatagramSocket(6000);
            System.out.println("ok");

            System.out.println("Recibiendo mensajes... ");

            /* Recibe datagramas hasta que el mensaje comience con "fin" */
            do {
                byte[] mensaje_bytes = new byte[256];

                /* El paquete actúa como contenedor de datos y metadatos */
                DatagramPacket paquete = new DatagramPacket(mensaje_bytes, 256);

                /* Bloqueante: espera hasta que llegue un datagrama */
                socket.receive(paquete);

                String mensaje = new String(mensaje_bytes);
                System.out.println(mensaje);

                if (mensaje.startsWith("fin")) fin = true;

            } while (!fin);

        } catch (Exception e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}
