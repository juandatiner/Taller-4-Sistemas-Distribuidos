/**
 * ============================================================
 *  PONTIFICIA UNIVERSIDAD JAVERIANA
 *  Introducción a los Sistemas Distribuidos - Taller 04
 * ============================================================
 *  Archivo    : CajeraThread.java
 *  Descripción: Cajera implementada como hilo mediante herencia
 *               de la clase Thread. Al llamar a start(), la JVM
 *               crea un hilo independiente que ejecuta run(),
 *               logrando que dos cajeras operen en PARALELO.
 *               Usada en MainThread.java.
 *  Autores    : Juan David Daza, Juan David Rincon, Juan Carlos Santamaria
 *  Fecha      : 8 de mayo de 2026
 * ============================================================
 */

package tallerThreads;

/**
 * Cajera-hilo: extiende Thread para encapsular su lógica de
 * procesamiento dentro de run(). Cada instancia lleva su propio
 * cliente y referencia temporal de inicio.
 */
public class CajeraThread extends Thread {

    private String nombre;
    private Cliente cliente;
    private long initialTime;

    /**
     * @param nombre      Nombre de la cajera.
     * @param cliente     Cliente asignado a esta cajera.
     * @param initialTime Marca de tiempo inicial del experimento (ms).
     */
    public CajeraThread(String nombre, Cliente cliente, long initialTime) {
        this.nombre = nombre;
        this.cliente = cliente;
        this.initialTime = initialTime;
    }

    /**
     * Lógica de procesamiento ejecutada en el hilo propio.
     * Equivale a Cajera.procesarCompra() pero corre concurrentemente
     * con otras instancias de CajeraThread.
     */
    @Override
    public void run() {
        System.out.println("La cajera " + this.nombre +
                " comienza a procesar la compra del cliente " + cliente.getNombre() +
                " en el tiempo: " + (System.currentTimeMillis() - this.initialTime) / 1000 + "seg");

        for (int i = 0; i < cliente.getCarroCompra().length; i++) {
            this.esperarXsegundos(cliente.getCarroCompra()[i]);
            System.out.println("Procesado el producto " + (i + 1) +
                    " del cliente " + cliente.getNombre() +
                    " ->Tiempo: " + (System.currentTimeMillis() - this.initialTime) / 1000 + "seg");
        }

        System.out.println("La cajera " + this.nombre +
                " ha terminado de procesar " + cliente.getNombre() +
                " en el tiempo: " + (System.currentTimeMillis() - this.initialTime) / 1000 + "seg");
    }

    /** Suspende este hilo durante {@code segundos} segundos. */
    private void esperarXsegundos(int segundos) {
        try {
            Thread.sleep(segundos * 1000);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}
