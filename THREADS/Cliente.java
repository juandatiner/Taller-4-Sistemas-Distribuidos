/**
 * ============================================================
 *  PONTIFICIA UNIVERSIDAD JAVERIANA
 *  Introducción a los Sistemas Distribuidos - Taller 04
 * ============================================================
 *  Archivo    : Cliente.java
 *  Descripción: Representa un cliente de supermercado con un
 *               nombre identificador y un carro de compras.
 *               El carro es un arreglo de enteros donde cada
 *               elemento indica los segundos que tarda en
 *               procesarse ese producto en caja.
 *  Autores    : Juan David Daza, Juan David Rincon, Juan Carlos Santamaria
 *  Fecha      : 8 de mayo de 2026
 * ============================================================
 */

package tallerThreads;

/**
 * Modelo de cliente: contiene su nombre y la lista de productos
 * (tiempos de procesamiento en segundos) que lleva al carro.
 */
public class Cliente {

    private String nombre;
    private int[] carroCompra;

    /**
     * @param nombre      Nombre del cliente.
     * @param carroCompra Arreglo con el tiempo (seg) de cada producto.
     */
    public Cliente(String nombre, int[] carroCompra) {
        this.nombre = nombre;
        this.carroCompra = carroCompra;
    }

    /** @return Nombre del cliente. */
    public String getNombre() {
        return nombre;
    }

    /** @return Arreglo de tiempos de procesamiento por producto. */
    public int[] getCarroCompra() {
        return carroCompra;
    }
}
