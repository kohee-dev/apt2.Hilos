import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Barco {

    private final List<Pasajero> pasajeros = new ArrayList<>();

    public Barco(List<Pasajero> pasajeros) {
        this.pasajeros.addAll(pasajeros);
    }

    public boolean hayPasajeros(){
        return !pasajeros.isEmpty();
    }

    /**
     * Rescata hasta 'n' pasajeros según prioridad (1 primero).
     * Método sincronizado para uso por múltiples hilos.
     * Devuelve la lista de pasajeros rescatados (puede ser vacía si no hay).
     */
    public synchronized List<Pasajero> rescatar(int n) {
        List<Pasajero> resultado = new ArrayList<>();
        if (pasajeros.isEmpty() || n <= 0) {
            return resultado;
        }

        // Ordenamos por prioridad ascendente (1,2,3,4) y por id ascendente para determinismo
        List<Pasajero> ordenados = pasajeros.stream()
                .sorted(Comparator.comparingInt(Pasajero::getPrioridad)
                        .thenComparingInt(Pasajero::getId))
                .collect(Collectors.toList());

        int toTake = Math.min(n, ordenados.size());
        for (int i = 0; i < toTake; i++) {
            resultado.add(ordenados.get(i));
        }

        // Eliminamos los seleccionados de la lista original
        pasajeros.removeAll(resultado);
        return resultado;
    }
}
