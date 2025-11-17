import java.util.Scanner;

public class MainOlimpiadas {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Olimpiada olim = new Olimpiada("Olimpiadas Nacionales 2025");

        Evento atletismo = new Evento("Atletismo");
        Evento futbol = new Evento("Fútbol");

        olim.agregarEvento(atletismo);
        olim.agregarEvento(futbol);

        int opcion;

        do {
            System.out.println("===== MENÚ OLIMPIADAS =====");
            System.out.println("1. Registrar Atleta");
            System.out.println("2. Registrar Equipo");
            System.out.println("3. Ver Participantes por Evento");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nombre del atleta: ");
                    String nomA = sc.nextLine();

                    System.out.print("Disciplina: ");
                    String disc = sc.nextLine();

                    atletismo.agregarParticipante(new Atleta(nomA, disc));
                    System.out.println("Atleta agregado.");
                    break;

                case 2:
                    System.out.print("Nombre del equipo: ");
                    String nomE = sc.nextLine();

                    System.out.print("Cantidad de integrantes: ");
                    int cant = sc.nextInt();

                    futbol.agregarParticipante(new Equipo(nomE, cant));
                    System.out.println("Equipo agregado.");
                    break;

                case 3:
                    atletismo.mostrarParticipantes();
                    futbol.mostrarParticipantes();
                    break;

                case 4:
                    System.out.println("Saliendo...");
                    break;
            }

        } while (opcion != 4);
    }
}
