package es.cesur.Supermercado;

import java.time.Instant; // Importar Instant que sirve para medir tiempos
import java.time.Duration; // Importar Duration para calcular diferencias de tiempo

class CajeraExecutor implements Runnable { // Implementar Runnable para usar con ExecutorService
    private final String nombre;
    private final Cliente[] clientes;
    
    CajeraExecutor(String nombre, Cliente[] clientes) { //clase nueva cajeraexecutor
        this.nombre = nombre;
        this.clientes = clientes;
    }
    
    @Override
    public void run() {
        System.out.printf("\nLa cajera %s comienza a atender a %d clientes.\n", this.nombre, this.clientes.length);
        Instant inicioTurno = Instant.now(); // Registrar el inicio del turno de la cajera , funcion Instant.now() devuelve el instante actual perfecto para medir tiempos
        float tiempoTotal = 0;
        int productosTotal = 0;
        
        for (Cliente clienteActual : this.clientes) { // bucle for mejorado para recorrer clientes 
            Instant inicioProceso = Instant.now();
            int numProductos = clienteActual.getProductos();
            productosTotal += numProductos;
            
            System.out.printf("\nCajera %s comienza a procesar al cliente %s con %d productos\n", 
                            this.nombre, clienteActual.getNombre(), numProductos);
            
            try {
                for (int j = numProductos; j > 0; j--) {
                    System.out.printf("Cajera %s - Cliente %s: quedan %d productos.\n", 
                                    this.nombre, clienteActual.getNombre(), j);
                    int tiempoProcesamiento = (int)((Math.random() * 3000) + 1000); // 1-4 segundos por producto
                    Thread.sleep(tiempoProcesamiento);
                    
                    // Mostrar tiempo acumulado para este cliente
                    double tiempoAcumulado = Duration.between(inicioProceso, Instant.now()).toMillis() / 1000.0; //calcular tiempo acumulado comparado con el del inicioProceso
                    System.out.printf("Tiempo acumulado para %s: %.2f segundos\n", 
                                    clienteActual.getNombre(), tiempoAcumulado);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                System.out.printf("La cajera %s fue interrumpida mientras atendía a %s\n", 
                                this.nombre, clienteActual.getNombre());
                return;
            }
            
            double tiempoCliente = Duration.between(inicioProceso, Instant.now()).toMillis() / 1000.0;
            System.out.printf("\nCliente %s completado - Tiempo total: %.2f segundos\n", 
                            clienteActual.getNombre(), tiempoCliente);
            tiempoTotal += tiempoCliente;
        }
        
        double tiempoTurnoTotal = Duration.between(inicioTurno, Instant.now()).toMillis() / 1000.0;
        System.out.printf("\n=== Resumen Cajera %s ===\n", this.nombre);
        System.out.printf("Tiempo total del turno: %.2f segundos\n", tiempoTurnoTotal);
        System.out.printf("Total productos procesados: %d\n", productosTotal);
        System.out.printf("Promedio por producto: %.2f segundos\n", tiempoTurnoTotal / productosTotal);
        System.out.printf("============================\n");
    }
}