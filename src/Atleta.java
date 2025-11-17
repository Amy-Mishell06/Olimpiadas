public class Atleta extends Participante {

    private String disciplina;

    public Atleta(String nombre, String disciplina) {
        super(nombre);
        this.disciplina = disciplina;
    }

    @Override
    public String mostrarTipo() {
        return "Atleta - Disciplina: " + disciplina;
    }
}
