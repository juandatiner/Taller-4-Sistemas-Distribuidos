/**
 * ============================================================
 *  PONTIFICIA UNIVERSIDAD JAVERIANA
 *  Introducción a los Sistemas Distribuidos - Taller 04
 * ============================================================
 *  Archivo    : MainThread.java
 *  Descripción: Punto de entrada para la versión CONCURRENTE
 *               usando herencia de Thread (enfoque 1 de 2).
 *               Cada CajeraThread es un hilo independiente;
 *               ambas cajeras atienden a sus clientes al mismo
 *               tiempo. El tiempo total ≈ max(t_cajera1, t_cajera2).
 *  Autores    : Juan David Daza, Juan David Rincon, Juan Carlos Santamaria
 *  Fecha      : 8 de mayo de 2026
 * ============================================================
 */

package tallerThreads;

/**
 * Concurrencia con herencia de Thread: se crean dos objetos
 * CajeraThread y se lanzan con start() para ejecución paralela.
 */
public class MainThread {

    public static void main(String[] args) {

        /* Mismos datos que Main.java para comparativa directa */
        Cliente cliente1 = new Cliente("Cliente 1", new int[] { 2, 2, 1, 5, 2, 3 });
        Cliente cliente2 = new Cliente("Cliente 2", new int[] { 1, 3, 5, 1, 1 });

        long initialTime = System.currentTimeMillis();

        /* start() delega a la JVM la creación y arranque del hilo del SO */
        CajeraThread cajera1 = new CajeraThread("Cajera 1", cliente1, initialTime);
        CajeraThread cajera2 = new CajeraThread("Cajera 2", cliente2, initialTime);

        cajera1.start();
        cajera2.start();
    }
}
