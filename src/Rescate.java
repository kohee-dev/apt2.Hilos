import java.util.List;
import java.util.concurrent.Semaphore;

public class Rescate implements Runnable {

    private final List<Pasajero> colaPrioridad;
    private final Semaphore semaforo;

    public Rescate(List<Pasajero> pasajerosOrdenadosPorPrioridad) {
        this.colaPrioridad = pasajerosOrdenadosPorPrioridad;
        this.semaforo = new Semaphore(1);
    }

    @Override
    public void run() {

        Balsa acasta = new Balsa("Acasta", 1, 500, colaPrioridad, semaforo);
        Balsa banff  = new Balsa("Banff", 2, 1000, colaPrioridad, semaforo);
        Balsa cadiz  = new Balsa("Cadiz", 3, 2000, colaPrioridad, semaforo);
        Balsa deimos = new Balsa("Deimos", 4, 4000, colaPrioridad, semaforo);
        Balsa exped  = new Balsa("Expedición", 5, 8000, colaPrioridad, semaforo);

        acasta.start();
        banff.start();
        cadiz.start();
        deimos.start();
        exped.start();

        try {
            acasta.join();
            banff.join();
            cadiz.join();
            deimos.join();
            exped.join();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("El rescate fue interrumpido.");
        }

        System.out.println("=== OPERACIÓN DE RESCATE FINALIZADA ===");
    }
}
