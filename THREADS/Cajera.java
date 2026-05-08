/**
 * ============================================================
 *  PONTIFICIA UNIVERSIDAD JAVERIANA
 *  Introducción a los Sistemas Distribuidos - Taller 04
 * ============================================================
 *  Archivo    : Cajera.java
 *  Descripción: Cajera de supermercado que procesa la compra de
 *               un cliente de forma SECUENCIAL (sin hilos).
 *               Simula el tiempo de escaneo de cada producto
 *               usando Thread.sleep(). Usada en Main.java y
 *               como delegada en MainRunnable.java.
 *  Autores    : Juan David Daza, Juan David Rincon, Juan Carlos Santamaria
 *  Fecha      : 8 de mayo de 2026
 * ============================================================
 */

package tallerThreads;

/**
 * Cajera sin hilo propio: procesa el carro de un cliente en el
 * hilo del llamador. Si se invoca desde el hilo principal de
 * forma consecutiva, la ejecución es estrictamente secuencial.
 */
public class Cajera {

    private String nombre;

    /** @param nombre Nombre de la cajera. */
    public Cajera(String nombre) {
        this.nombre = nombre;
    }

    /**
     * Procesa producto por producto del carro del cliente,
     * durmiendo el hilo actual según el tiempo de cada artículo.
     *
     * @param cliente   Cliente cuya compra se procesará.
     * @param timeStamp Tiempo de inicio del experimento (ms).
     */
    public void procesarCompra(Cliente cliente, long timeStamp) {
        System.out.println("La cajera " + this.nombre +
                " comienza a procesar la compra del cliente " + cliente.getNombre() +
                " en el tiempo: " + (System.currentTimeMillis() - timeStamp) / 1000 + "seg");

        for (int i = 0; i < cliente.getCarroCompra().length; i++) {
            this.esperarXsegundos(cliente.getCarroCompra()[i]);
            System.out.println("Procesado el producto " + (i + 1) +
                    " del cliente " + cliente.getNombre() +
                    " ->Tiempo: " + (System.currentTimeMillis() - timeStamp) / 1000 + "seg");
        }

        System.out.println("La cajera " + this.nombre +
                " ha terminado de procesar " + cliente.getNombre() +
                " en el tiempo: " + (System.currentTimeMillis() - timeStamp) / 1000 + "seg");
    }

    /** Suspende el hilo actual durante {@code segundos} segundos. */
    private void esperarXsegundos(int segundos) {
        try {
            Thread.sleep(segundos * 1000);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }
}
