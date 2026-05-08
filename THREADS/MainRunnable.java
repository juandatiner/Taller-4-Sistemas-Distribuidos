/**
 * ============================================================
 *  PONTIFICIA UNIVERSIDAD JAVERIANA
 *  Introducción a los Sistemas Distribuidos - Taller 04
 * ============================================================
 *  Archivo    : MainRunnable.java
 *  Descripción: Punto de entrada para la versión CONCURRENTE
 *               usando la interfaz Runnable (enfoque 2 de 2).
 *               Separa la tarea (Runnable) del mecanismo de
 *               ejecución (Thread), permitiendo mayor flexibilidad
 *               (p.ej. uso de ExecutorService en el futuro).
 *               El tiempo total ≈ max(t_cajera1, t_cajera2).
 *  Autores    : Juan David Daza, Juan David Rincon, Juan Carlos Santamaria
 *  Fecha      : 8 de mayo de 2026
 * ============================================================
 */

package tallerThreads;

/**
 * Wrapper Runnable: encapsula un par (Cajera, Cliente) como
 * tarea ejecutable. new Thread(runnable).start() la corre
 * en un hilo nuevo sin que Cajera ni Cliente conozcan nada
 * sobre hilos.
 */
public class MainRunnable implements Runnable {

    private Cliente cliente;
    private Cajera cajera;
    private long initialTime;

    /**
     * @param cliente     Cliente que será atendido.
     * @param cajera      Cajera que procesará la compra.
     * @param initialTime Marca de tiempo inicial del experimento (ms).
     */
    public MainRunnable(Cliente cliente, Cajera cajera, long initialTime) {
        this.cajera = cajera;
        this.cliente = cliente;
        this.initialTime = initialTime;
    }

    public static void main(String[] args) {

        /* Mismos datos para comparativa directa con las otras versiones */
        Cliente cliente1 = new Cliente("Cliente 1", new int[] { 2, 2, 1, 5, 2, 3 });
        Cliente cliente2 = new Cliente("Cliente 2", new int[] { 1, 3, 5, 1, 1 });

        Cajera cajera1 = new Cajera("Cajera 1");
        Cajera cajera2 = new Cajera("Cajera 2");

        long initialTime = System.currentTimeMillis();

        /* Runnable encapsula la tarea; Thread es el vehículo de ejecución */
        Runnable proceso1 = new MainRunnable(cliente1, cajera1, initialTime);
        Runnable proceso2 = new MainRunnable(cliente2, cajera2, initialTime);

        new Thread(proceso1).start();
        new Thread(proceso2).start();
    }

    /** Delega la atención al cliente en el hilo actual. */
    @Override
    public void run() {
        this.cajera.procesarCompra(this.cliente, this.initialTime);
    }
}
