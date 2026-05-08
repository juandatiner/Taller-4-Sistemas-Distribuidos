/**
 * ============================================================
 *  PONTIFICIA UNIVERSIDAD JAVERIANA
 *  Introducción a los Sistemas Distribuidos - Taller 04
 * ============================================================
 *  Archivo    : serTCPsocket.java
 *  Descripción: Servidor TCP que escucha en el puerto 6001 y
 *               recibe mensajes de texto enviados por un cliente.
 *               Usa ServerSocket para aceptar una conexión y
 *               DataInputStream para leer cadenas codificadas UTF.
 *  Autores    : Juan David Daza, Juan David Rincon, Juan Carlos Santamaria
 *  Fecha      : 8 de mayo de 2026
 * ============================================================
 */

import java.net.*;
import java.io.*;

/**
 * Servidor TCP: espera una conexión entrante, la acepta y
 * muestra en consola cada mensaje recibido hasta que la
 * conexión sea cerrada por el cliente.
 */
public class serTCPsocket {

    public static void main(String argv[]) {

        System.out.println("\n\n\t=**SOCKETS TCP <<SERVIDOR>>");

        ServerSocket socket;
        boolean fin = false;

        try {
            /* Crea el socket servidor escuchando en el puerto 6001 */
            socket = new ServerSocket(6001);

            /* Bloquea la ejecución hasta que un cliente se conecte */
            Socket socket_cli = socket.accept();

            /* Flujo de entrada para leer strings en formato UTF */
            DataInputStream in =
                new DataInputStream(socket_cli.getInputStream());

            /* Lee e imprime mensajes indefinidamente hasta que
               el cliente cierre la conexión */
            do {
                String mensaje = "";
                mensaje = in.readUTF();
                System.out.println(mensaje);
            } while (1 > 0);

        } catch (Exception e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}
