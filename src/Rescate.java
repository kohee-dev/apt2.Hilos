import java.util.List;

public class Rescate extends Thread {

    private int id;
    private int tiempo;       // tiempo de espera entre rescates
    private Barco barco;      // referencia al barco compartido

    // Constructor
    public Rescate(int id, int tiempo, Barco barco) {
        this.id = id;
        this.tiempo = tiempo;
        this.barco = barco;
    }

    Rescate(Barco barco, Balsa b) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    // Getters (opcionales)
    public int getIdBalsa() {
        return id;
    }

    public int getTiempo() {
        return tiempo;
    }

    @Override
    public void run() {

        System.out.println("Balsa " + id + " empezando rescate...");

        // Mientras queden pasajeros en el barco
        while (barco.hayPasajeros()) {

            // Rescatar siguiendo prioridades
            Pasajero p = barco.rescatarPasajero();

            if (p != null) {
                System.out.println("Balsa " + id + " rescata -> " + p.toString());
            }

            // Simula el tiempo de rescate
            try {
                Thread.sleep(tiempo);  // puedes usar getTiempo() si prefieres
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("Balsa " + id + " ha terminado su trabajo.");
    }
}
