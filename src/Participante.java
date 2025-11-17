public abstract class Participante {
    protected String nombre;

    public Participante(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    // Método abstracto (polimorfismo)
    public abstract String mostrarTipo();
}
