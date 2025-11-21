import java.util.Collections;
import java.util.List;

public class Rescate implements Runnable {

    private final List<Pasajero> colaPrioridad;

    public Rescate(List<Pasajero> pasajerosOrdenadosPorPrioridad) {

        this.colaPrioridad = Collections.synchronizedList(pasajerosOrdenadosPorPrioridad);
    }

    @Override
    public void run() {
        Balsa acasta = new Balsa("Acasta", 1, 500, colaPrioridad);
        Balsa banff  = new Balsa("Banff", 2, 1000, colaPrioridad);
        Balsa cadiz  = new Balsa("Cadiz", 3, 2000, colaPrioridad);
        Balsa deimos = new Balsa("Deimos", 4, 4000, colaPrioridad);
        Balsa exped  = new Balsa("Expedición", 5, 8000, colaPrioridad);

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
