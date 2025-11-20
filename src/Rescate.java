import java.util.ArrayList;
import java.util.List;

public class Rescate extends Thread {

    private Balsa balsa;
    private Barco barco;

    public Rescate(Balsa balsa, Barco barco) {
        this.balsa = balsa;
        this.barco = barco;
    }

    @Override
    public void run() {

        System.out.println("Balsa " + balsa.getNombre() + " empieza a rescatar...");

        // Mientras queden pasajeros
        while (barco.hayPasajeros()) {

            List<Pasajero> recogidos = new ArrayList<>();

            // Llenar la balsa según su capacidad
            for (int i = 0; i < balsa.getCapacidad(); i++) {

                Pasajero p = barco.rescatarPasajero();

                if (p != null) {
                    recogidos.add(p);
                } else {
                    break; // si ya no quedan
                }
            }

            // Si recogió alguno, imprime
            if (!recogidos.isEmpty()) {

                System.out.println("\n--- Balsa " + balsa.getNombre() + " COMPLETÓ UN VIAJE ---");
                System.out.println("Pasajeros recogidos:");

                for (Pasajero p : recogidos) {
                    System.out.println("ID: " + p.getId() + " | Prioridad: " + p.getPrioridad());
                }
                System.out.println("---------------------------------------------\n");
            }

            // Espera su tiempo antes de volver al barco
            try {
                Thread.sleep(balsa.getTiempo());
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Balsa " + balsa.getNombre() + " ha terminado.");
    }
}
