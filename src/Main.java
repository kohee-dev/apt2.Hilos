import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        // 1. Crear lista de 352 pasajeros
        List<Pasajero> listaPasajeros = new ArrayList<>();

        int id = 1;

        // Niños ? prioridad 1 (por ejemplo 100)
        for (int i = 0; i < 100; i++) {
            listaPasajeros.add(new Pasajero(id++, 1));
        }

        // Adultos ? prioridad 2 (150)
        for (int i = 0; i < 150; i++) {
            listaPasajeros.add(new Pasajero(id++, 2));
        }

        // Ancianos ? prioridad 3 (50)
        for (int i = 0; i < 50; i++) {
            listaPasajeros.add(new Pasajero(id++, 3));
        }

        // Tripulación ? prioridad 4 (52)
        for (int i = 0; i < 52; i++) {
            listaPasajeros.add(new Pasajero(id++, 4));
        }

        // 2. Crear el barco con todos los pasajeros
        Barco barco = new Barco(listaPasajeros);

        // 3. Crear las balsas (threads)
        Rescate acasta = new Rescate(1, 500, barco);
        Rescate banff = new Rescate(2, 1000, barco);
        Rescate cadiz = new Rescate(3, 2000, barco);
        Rescate deimos = new Rescate(4, 4000, barco);
        Rescate expedicion = new Rescate(5, 8000, barco);

        // 4. Iniciar las balsas
        acasta.start();
        banff.start();
        cadiz.start();
        deimos.start();
        expedicion.start();
    }
}
