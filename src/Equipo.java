public class Equipo extends Participante {

    private int cantidadIntegrantes;

    public Equipo(String nombre, int cantidadIntegrantes) {
        super(nombre);
        this.cantidadIntegrantes = cantidadIntegrantes;
    }

    @Override
    public String mostrarTipo() {
        return "Equipo - Integrantes: " + cantidadIntegrantes;
    }
}
