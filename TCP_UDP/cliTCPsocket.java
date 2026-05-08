/**
 * ============================================================
 *  PONTIFICIA UNIVERSIDAD JAVERIANA
 *  Introducción a los Sistemas Distribuidos - Taller 04
 * ============================================================
 *  Archivo    : cliTCPsocket.java
 *  Descripción: Cliente TCP que se conecta al servidor en el
 *               puerto 6001 y envía mensajes de texto. La sesión
 *               termina cuando el usuario escribe "fin".
 *               Uso: java cliTCPsocket <host_servidor>
 *  Autores    : Juan David Daza, Juan David Rincon, Juan Carlos Santamaria
 *  Fecha      : 8 de mayo de 2026
 * ============================================================
 */

import java.net.*;
import java.io.*;

/**
 * Cliente TCP: resuelve la dirección del servidor, establece
 * una conexión TCP y envía líneas leídas desde consola hasta
 * que el mensaje comience con "fin".
 */
public class cliTCPsocket {

    public static void main(String argv[]) {

        if (argv.length == 0) {
            System.err.println("JAVA cliTCPsocket <<SERVIDOR>>");
            System.exit(1);
        }

        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));

        System.out.println("Prueba de sockets TCP (CLIENTE)");

        Socket socket;
        InetAddress address;
        byte[] mensaje_bytes = new byte[256];
        String mensaje = "";

        try {
            System.out.print("Capturando direccion de host... ");
            address = InetAddress.getByName(argv[0]);
            System.out.println("ok");

            System.out.print("Creando socket... ");
            /* Establece la conexión TCP con el servidor en el puerto 6001 */
            socket = new Socket(address, 6001);
            System.out.println("ok");

            /* Flujo de salida para enviar strings en formato UTF */
            DataOutputStream out =
                new DataOutputStream(socket.getOutputStream());

            System.out.println("Introduce mensajes a enviar:");

            /* Lee de consola y envía al servidor hasta recibir "fin" */
            do {
                mensaje = in.readLine();
                out.writeUTF(mensaje);
            } while (!mensaje.startsWith("fin"));

        } catch (Exception e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }
    }
}
