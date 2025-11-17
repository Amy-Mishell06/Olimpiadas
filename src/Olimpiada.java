import java.util.ArrayList;

public class Olimpiada {

    private String nombre;
    private ArrayList<Evento> eventos = new ArrayList<>();

    public Olimpiada(String nombre) {
        this.nombre = nombre;
    }

    public void agregarEvento(Evento e) {
        eventos.add(e);
    }

    public void mostrarEventos() {
        System.out.println("Eventos registrados en: " + nombre);
        for (Evento e : eventos) {
            System.out.println("- " + e);
        }
    }
}
