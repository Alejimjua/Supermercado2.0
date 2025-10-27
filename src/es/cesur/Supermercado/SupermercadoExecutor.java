package es.cesur.Supermercado;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.time.Instant;
import java.time.Duration;

public class SupermercadoExecutor {
    public static void main(String[] args) {
        // Crear clientes
        Cliente c1 = new Cliente("Alberto", 3);
        Cliente c2 = new Cliente("Gregorio", 5);
        Cliente c3 = new Cliente("Mario", 9);
        Cliente c4 = new Cliente("Moises", 7);
        
        Cliente clientes[] = {c1, c2};
        Cliente clientes2[] = {c3, c4};
        
        // Crear un ExecutorService con un pool de 2 hilos
        ExecutorService executor = Executors.newFixedThreadPool(2);
        
        // Registrar tiempo de inicio
        Instant inicio = Instant.now();
        
        // Enviar las tareas al executor
        executor.execute(new CajeraExecutor("Paqui", clientes));
        executor.execute(new CajeraExecutor("Loli", clientes2));
        
        // Apagar el executor
        executor.shutdown();
        
        try {
            // Esperar a que todas las tareas terminen (máximo 2 minutos)
            if (!executor.awaitTermination(2, TimeUnit.MINUTES)) {
                System.out.println("No todas las cajeras terminaron en el tiempo esperado");
            }
        } catch (InterruptedException e) {
            System.out.println("La ejecución fue interrumpida");
        }
        
        // Calcular tiempo total de ejecución
        Instant fin = Instant.now();
        double tiempoTotalSegundos = Duration.between(inicio, fin).toMillis() / 1000.0;
        System.out.printf("\nTiempo total de ejecución del supermercado: %.2f segundos\n", tiempoTotalSegundos);
        System.out.println("Todas las cajeras han terminado su trabajo");
    }
}