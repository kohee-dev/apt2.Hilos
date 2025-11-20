public class Balsa {

    private String nombre;
    private int capacidad;
    private int tiempo;

    public Balsa(String nombre, int capacidad, int tiempo) {
        this.nombre = nombre;
        this.capacidad = capacidad;
        this.tiempo = tiempo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public int getTiempo() {
        return tiempo;
    }
}
