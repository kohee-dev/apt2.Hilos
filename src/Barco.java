import java.util.ArrayList;
import java.util.List;
import java.util.*;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Semaphore;

public class Barco {

    private Semaphore semaphore;

    private final List<Pasajero> pasajeros = new ArrayList<>();

    public Barco(List<Pasajero> pasajeros) {
        this.pasajeros.addAll(pasajeros);
    }

    public boolean hayPasajeros() {
        return !pasajeros.isEmpty();
    }

    public synchronized List<Pasajero> rescatarPasajeros(int cantidad) {
        List<Pasajero> rescatados = new ArrayList<>();
        this.semaphore = new Semaphore(1);

        while (rescatados.size() < cantidad && !pasajeros.isEmpty()) {

            try {
                semaphore.acquire();

                int menorPrioridad = Integer.MAX_VALUE;
                for (int i = 0; i < pasajeros.size(); i++) {
                    Pasajero p = pasajeros.get(i);
                    if (p.getPrioridad() < menorPrioridad) {
                        menorPrioridad = p.getPrioridad();
                    }
                }

                for (int i = 0; i < pasajeros.size() && rescatados.size()
                        < cantidad; i++) {
                    Pasajero p = pasajeros.get(i);
                    if (p.getPrioridad() == menorPrioridad) {

                        // Lo añadimos a la balsa:
                        rescatados.add(p);

                        // Lo eliminamos del barco:
                        pasajeros.remove(i);
                        i--;
                    }
                }

            }catch (InterruptedException e) {
                throw new RuntimeException(e);
            } finally {
                semaphore.release();
            }


        }

        return rescatados;
    }
}
