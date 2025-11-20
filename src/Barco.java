import java.util.List;
import java.util.PriorityQueue;
import java.util.Comparator;

public class Barco {

    private final PriorityQueue<Pasajero> colaPasajeros;

    public Barco(List<Pasajero> pasajeros) {

        // Comparador: PRIORIDAD MÁS BAJA = más urgente
        this.colaPasajeros = new PriorityQueue<>(Comparator.comparingInt(Pasajero::getPrioridad));

        // Añadimos todos
        this.colaPasajeros.addAll(pasajeros);
    }

    public boolean hayPasajeros() {
        return !colaPasajeros.isEmpty();
    }

    // Método que usa la balsa para rescatar
    public synchronized Pasajero rescatarPasajero() {
        return colaPasajeros.poll(); // saca el siguiente con mayor prioridad
    }
}
