
import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
List<Pasajero> pasajeros = new ArrayList<>();

int id = 1;

// Niños: prioridad 1
for (; id <= 100; id++) pasajeros.add(new Pasajero(id, 1));
// Adultos: prioridad 2
for (; id <= 200; id++) pasajeros.add(new Pasajero(id, 2));
// Ancianos: prioridad 3
for (; id <= 270; id++) pasajeros.add(new Pasajero(id, 3));
// Tripulación: prioridad 4
for (; id <= 352; id++) pasajeros.add(new Pasajero(id, 4));

        //Completar Codigo
        Barco barco = new Barco(pasajeros);
        List<Balsa> balsas = List.of(
    new Balsa(1, 500),   // Acasta (0.5s)
    new Balsa(2, 1000),  // Banff (1s)
    new Balsa(3, 2000),  // Cadiz (2s)
    new Balsa(4, 4000),  // Deimos (4s)
    new Balsa(5, 8000)   // Expedición (8s)
               
);

for (Balsa b : balsas) {
    Thread t = new Thread(new Rescate(barco, b));
    t.start();
}


    }
    
}