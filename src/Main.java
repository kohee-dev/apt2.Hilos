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
        Balsa acasta = new Balsa("Acasta", 1, 500);
Balsa banff = new Balsa("Banff", 2, 1000);
Balsa cadiz = new Balsa("Cadiz", 3, 2000);
Balsa deimos = new Balsa("Deimos", 4, 4000);
Balsa expedicion = new Balsa("Expedicion", 5, 8000);

        // 3. Crear las balsas (threads)
      Rescate r1 = new Rescate(acasta, barco);
Rescate r2 = new Rescate(banff, barco);
Rescate r3 = new Rescate(cadiz, barco);
Rescate r4 = new Rescate(deimos, barco);
Rescate r5 = new Rescate(expedicion, barco);

        // 4. Iniciar las balsas
       r1.start();
r2.start();
r3.start();
r4.start();
r5.start();
    }
}
