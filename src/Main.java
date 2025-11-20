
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


    }
    
}