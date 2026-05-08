# Taller 04 — Sockets TCP/UDP e Hilos en Java

**Curso:** Introducción a los Sistemas Distribuidos  
**Universidad:** Pontificia Universidad Javeriana  
**Autores:** Juan David Daza, Juan David Rincon, Juan Carlos Santamaria  
**Fecha:** 8 de mayo de 2026

---

## Estructura del repositorio

```
Taller04/
├── TCP_UDP/
│   ├── serTCPsocket.java   # Servidor TCP (puerto 6001)
│   ├── cliTCPsocket.java   # Cliente TCP
│   ├── serUDPsocket.java   # Servidor UDP (puerto 6000)
│   └── cliUDPsocket.java   # Cliente UDP
└── THREADS/
    ├── Cliente.java         # Modelo de cliente con carro de compras
    ├── Cajera.java          # Cajera secuencial (sin hilo propio)
    ├── CajeraThread.java    # Cajera como hilo (extiende Thread)
    ├── Main.java            # Demo ejecución secuencial
    ├── MainThread.java      # Demo concurrencia con herencia de Thread
    ├── MainRunnable.java    # Demo concurrencia con interfaz Runnable
    └── Makefile             # Automatización de compilación y ejecución
```

---

## Compilación y ejecución

### TCP_UDP

```bash
cd TCP_UDP
javac serTCPsocket.java && javac cliTCPsocket.java
javac serUDPsocket.java && javac cliUDPsocket.java
```

**TCP** — abrir dos terminales:
```bash
# Terminal 1
java serTCPsocket

# Terminal 2
java cliTCPsocket localhost
```

**UDP** — abrir dos terminales:
```bash
# Terminal 1
java serUDPsocket

# Terminal 2
java cliUDPsocket localhost
```

Escribe mensajes en el cliente. Escribe `fin` para terminar.

### THREADS

```bash
cd THREADS
make                                        # Compila
make secuencial                             # Versión secuencial
java -cp bin tallerThreads.MainThread       # Versión con Thread
java -cp bin tallerThreads.MainRunnable     # Versión con Runnable
make clean                                  # Elimina .class
```

---

---

# Capítulo 1 — Diferencias entre TCP y UDP en el Proyecto

## Objetivo

Comparar el uso de los protocolos TCP y UDP en Java mediante una aplicación de mensajería cliente-servidor, identificando las diferencias en código y comportamiento de cada protocolo.

## Descripción general

El directorio `TCP_UDP/` contiene cuatro archivos: un servidor y un cliente para TCP (`serTCPsocket.java`, `cliTCPsocket.java`) y otro par para UDP (`serUDPsocket.java`, `cliUDPsocket.java`). En ambos casos el cliente envía mensajes de texto y el servidor los imprime en consola. La sesión termina cuando el usuario escribe `fin`.

## Diferencias en el código

La diferencia principal está en cómo se establece (o no) la conexión y en cómo se transmiten los datos.

**TCP** usa `ServerSocket` y requiere llamar a `accept()` para esperar al cliente antes de poder comunicarse:

```java
// Servidor TCP
socket = new ServerSocket(6001);
Socket socket_cli = socket.accept();  // Espera la conexión

DataInputStream in = new DataInputStream(socket_cli.getInputStream());
String mensaje = in.readUTF();
```

**UDP** usa directamente `DatagramSocket` y trabaja con paquetes individuales sin ninguna fase de conexión previa:

```java
// Servidor UDP
socket = new DatagramSocket(6000);

byte[] buf = new byte[256];
DatagramPacket paquete = new DatagramPacket(buf, 256);
socket.receive(paquete);  // Recibe sin haber aceptado a nadie

String mensaje = new String(buf);
```

En el lado del cliente, TCP envía datos como un flujo continuo, mientras que UDP construye un paquete por cada mensaje:

```java
// Cliente TCP — flujo continuo
out.writeUTF(mensaje);

// Cliente UDP — paquete independiente por mensaje
paquete = new DatagramPacket(mensaje.getBytes(), mensaje.length(), address, 6000);
socket.send(paquete);
```

## Tabla comparativa

| Aspecto | TCP | UDP |
|---|---|---|
| Socket servidor | `ServerSocket` + `accept()` | `DatagramSocket` |
| Conexión previa | Obligatoria | No existe |
| Transmisión | Flujo (`DataInputStream/Out`) | Paquetes (`DatagramPacket`) |
| Envío | `writeUTF(mensaje)` | `send(paquete)` |
| Recepción | `readUTF()` | `receive(paquete)` |
| Puerto usado | 6001 | 6000 |
| Fin de sesión | Solo el cliente detecta `"fin"` | Ambos detectan `"fin"` |
| Fiabilidad | Garantizada | No garantizada |

## Experimento

Se ejecutaron servidor y cliente en `localhost` enviando varios mensajes.

**Salida — TCP:**
```
        =**SOCKETS TCP <<SERVIDOR>>
Hola servidor
Mensaje con TCP
fin
```

**Salida — UDP:**
```
Prueba de sockets UDP (servidor)
Creando socket... ok
Recibiendo mensajes...
Hola servidor UDP
fin
```

Una diferencia notable al ejecutar: si se lanza el cliente TCP sin que el servidor esté activo, se obtiene inmediatamente `Connection refused`. Con UDP el cliente envía sin error porque no verifica si alguien recibe.

## Conclusiones del capítulo

TCP es más verboso en código porque el protocolo exige establecer y cerrar la conexión explícitamente, pero a cambio garantiza que los mensajes lleguen y en orden. UDP es más simple de implementar y más rápido, pero la aplicación debe tolerar pérdidas. Para mensajería de texto —como en este taller— TCP es la elección natural.

---

# Capítulo 2 — Uso de Hilos en el Directorio THREADS

## Objetivo

Comparar la ejecución secuencial de tareas con dos enfoques de concurrencia en Java: herencia de `Thread` e implementación de `Runnable`.

## Descripción del problema

El programa simula una caja de supermercado. Dos cajeras atienden a dos clientes; cada producto del carro tarda un número de segundos en escanearse (simulado con `Thread.sleep()`). Los datos usados son:

| Cliente | Productos (seg) | Total |
|---|---|---|
| Cliente 1 | {2, 2, 1, 5, 2, 3} | 15 seg |
| Cliente 2 | {1, 3, 5, 1, 1} | 11 seg |

## Versión secuencial — `Main.java`

Sin hilos, `Cajera 1` termina antes de que empiece `Cajera 2`. El tiempo total es la suma: 15 + 11 = **26 segundos**.

```java
cajera1.procesarCompra(cliente1, initialTime);  // Bloquea 15 seg
cajera2.procesarCompra(cliente2, initialTime);  // Empieza en seg 15
```

**Salida:**
```
La cajera Cajera 1 comienza a procesar... en el tiempo: 0seg
...
La cajera Cajera 1 ha terminado de procesar Cliente 1 en: 15seg
La cajera Cajera 2 comienza a procesar... en el tiempo: 15seg
...
La cajera Cajera 2 ha terminado de procesar Cliente 2 en: 26seg
```

## Versión con herencia de Thread — `MainThread.java`

`CajeraThread` extiende `Thread` y sobreescribe `run()`. Llamar a `start()` lanza cada cajera en su propio hilo; ambas trabajan al mismo tiempo.

```java
public class CajeraThread extends Thread {
    @Override
    public void run() {
        for (int i = 0; i < cliente.getCarroCompra().length; i++) {
            esperarXsegundos(cliente.getCarroCompra()[i]);
            System.out.println("Procesado producto " + (i+1) + ...);
        }
    }
}

// En MainThread.java:
cajera1.start();  // Hilo 1 arranca
cajera2.start();  // Hilo 2 arranca inmediatamente después
```

**Salida (los mensajes se mezclan porque corren en paralelo):**
```
La cajera Cajera 1 comienza a procesar... en el tiempo: 0seg
La cajera Cajera 2 comienza a procesar... en el tiempo: 0seg
Procesado el producto 1 del cliente Cliente 2 ->Tiempo: 1seg
Procesado el producto 1 del cliente Cliente 1 ->Tiempo: 2seg
...
La cajera Cajera 2 ha terminado de procesar Cliente 2 en: 11seg
...
La cajera Cajera 1 ha terminado de procesar Cliente 1 en: 15seg
```

Tiempo total: **15 segundos** — 42% menos que la versión secuencial.

## Versión con Runnable — `MainRunnable.java`

En lugar de extender `Thread`, `MainRunnable` implementa `Runnable` y delega el trabajo en la clase `Cajera` original. El hilo se crea externamente con `new Thread(runnable)`.

```java
public class MainRunnable implements Runnable {

    @Override
    public void run() {
        cajera.procesarCompra(cliente, initialTime);
    }

    public static void main(String[] args) {
        Runnable p1 = new MainRunnable(cliente1, cajera1, t0);
        Runnable p2 = new MainRunnable(cliente2, cajera2, t0);

        new Thread(p1).start();
        new Thread(p2).start();
    }
}
```

El resultado en tiempo es idéntico a `MainThread` (15 seg). La diferencia es de diseño: `Cajera` no necesita conocer nada sobre hilos, y `MainRunnable` podría reutilizarse fácilmente con un `ExecutorService`.

## Comparativa de los tres enfoques

| Versión | Clase principal | Tiempo total | Mecanismo |
|---|---|---|---|
| Secuencial | `Main` | 26 seg | Sin hilos |
| Herencia Thread | `MainThread` | 15 seg | `extends Thread` |
| Runnable | `MainRunnable` | 15 seg | `implements Runnable` |

## Conclusiones del capítulo

Los hilos reducen el tiempo total de 26 a 15 segundos al procesar las dos cajas en paralelo. Entre los dos enfoques concurrentes, `Runnable` es preferible porque separa la lógica de negocio del mecanismo de ejecución, mientras que extender `Thread` acopla ambas responsabilidades en una misma clase. El orden de los mensajes en la salida concurrente no es determinista, lo cual es el comportamiento esperado cuando varios hilos comparten la consola.

---

## Conclusiones generales

- TCP garantiza entrega y orden a costa de mayor código y latencia; UDP es más simple pero sin fiabilidad. La elección depende de los requisitos de la aplicación.
- Los hilos permiten ejecutar tareas en paralelo, reduciendo significativamente el tiempo total cuando las tareas son independientes entre sí.
- `Runnable` es el patrón recomendado frente a extender `Thread` porque mantiene las clases de negocio desacopladas de la concurrencia.
