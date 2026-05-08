/**
 * ============================================================
 *  PONTIFICIA UNIVERSIDAD JAVERIANA
 *  Introducción a los Sistemas Distribuidos - Taller 04
 * ============================================================
 *  Archivo    : Main.java
 *  Descripción: Punto de entrada para la versión SECUENCIAL.
 *               Cajera1 procesa a Cliente1 completamente antes
 *               de que Cajera2 comience con Cliente2. El tiempo
 *               total es la suma de ambos tiempos de atención.
 *               Compilar y ejecutar con el Makefile: make secuencial
 *  Autores    : Juan David Daza, Juan David Rincon, Juan Carlos Santamaria
 *  Fecha      : 8 de mayo de 2026
 * ============================================================
 */

package tallerThreads;

/**
 * Ejecución secuencial: sin hilos adicionales. Útil como
 * línea base para comparar con las versiones concurrentes.
 */
public class Main {

    public static void main(String[] args) {

        /* Cliente 1: 6 productos con tiempos {2,2,1,5,2,3} seg → 15 seg total */
        Cliente cliente1 = new Cliente("Cliente 1", new int[] { 2, 2, 1, 5, 2, 3 });

        /* Cliente 2: 5 productos con tiempos {1,3,5,1,1} seg → 11 seg total */
        Cliente cliente2 = new Cliente("Cliente 2", new int[] { 1, 3, 5, 1, 1 });

        Cajera cajera1 = new Cajera("Cajera 1");
        Cajera cajera2 = new Cajera("Cajera 2");

        long initialTime = System.currentTimeMillis();

        /* Secuencial: cajera1 bloquea al hilo principal hasta terminar */
        cajera1.procesarCompra(cliente1, initialTime);
        cajera2.procesarCompra(cliente2, initialTime);
    }
}
