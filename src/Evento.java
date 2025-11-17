import java.util.ArrayList;

public class Evento {
    private String nombreEvento;
    private ArrayList<Participante> participantes = new ArrayList<>();

    public Evento(String nombreEvento) {
        this.nombreEvento = nombreEvento;
    }

    public void agregarParticipante(Participante p) {
        participantes.add(p);
    }

    public void mostrarParticipantes() {
        System.out.println("Participantes del evento: " + nombreEvento);
        for (Participante p : participantes) {
            System.out.println(p.getNombre() + " - " + p.mostrarTipo());
        }
    }
}
