import java.util.ArrayList;
import java.util.Scanner;
import java.util.List;

public class App {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // Se crean estudiantes
        List<Estudiante> estudiantes = new ArrayList<>();

        System.out.println("REGISTRO DE ESTUDIANTES: ");
        System.out.println("-----------------------");

        boolean continuarEstudiantes = true;
        while (continuarEstudiantes) {
            System.out.println("Ingrese legajo del estudiante: ");
            String legajo = scanner.nextLine();
            System.out.println("Ingrese nombre y apellido del estudiante: ");
            String apenomb = scanner.nextLine();

            estudiantes.add(new Estudiante(legajo, apenomb));

            System.out.println("¿Desea crear otro estudiante? S/N");
            String respuesta = scanner.nextLine().trim().toLowerCase();
            continuarEstudiantes = respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí");
        }

        // Se itera construyendo eventos
        System.out.println("\n\nREGISTRO DE EVENTOS: ");
        System.out.println("-------------------------");

        boolean continuarEventos = true;
        int idEvento = 1;

        while (continuarEventos) {
            /* Datos por consola para construir un evento */
            System.out.println("Ingrese un título para el evento: ");
            String titulo = scanner.nextLine();
            System.out.println("Ingrese el costo base: ");
            double costoBase = scanner.nextDouble();
            scanner.nextLine(); // Limpieza de búfer

            System.out.println("¿El evento es gratuito? S/N");
            String respuestaGratuito = scanner.nextLine().trim().toLowerCase();
            boolean esGratuito = respuestaGratuito.equals("s") || respuestaGratuito.equals("si") || respuestaGratuito.equals("sí");

            // Se construye el EventoUniversitario
            EventoUniversitario evento = new EventoUniversitario("EVENTO-" + idEvento, titulo, costoBase, esGratuito);

            // Se crea una sala y se asigna al evento
            System.out.println("Ingrese el nombre de la sala donde se realizará el evento: ");
            String nombreSala = scanner.nextLine();
            Sala sala = new Sala(idEvento, nombreSala);
            evento.AsignarSala(sala);

            // Se crean las actividades del evento
            System.out.println("\n\nREGISTRO DE ACTIVIDADES PARA EL EVENTO " + evento.getTitulo());
            System.out.println("-----------------------------------------------------");

            boolean continuarActividades = true;
            int idActividad = 1;

            while (continuarActividades) {
                System.out.println("Ingrese el título de la actividad: ");
                String tituloActividad = scanner.nextLine();

                System.out.println("Ingrese el cupo máximo de estudiantes admitidos: ");
                int cupo = scanner.nextInt();
                scanner.nextLine(); // Limpieza de búfer

                System.out.println("Ingrese el tipo de actividad (Charla / Taller): ");
                String tipoActividad = scanner.nextLine();

                // Invoca al método polimórfico de EventoUniversitario
                evento.crearActividad(idActividad, tituloActividad, cupo, tipoActividad);

                System.out.println("¿Desea crear otra actividad para el evento " + evento.getTitulo() + "? S/N");
                String respuesta = scanner.nextLine().trim().toLowerCase();
                continuarActividades = respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí");
                idActividad++;
            }

            // Se inscriben estudiantes en actividades
            System.out.println("\n\nINSCRIPCION DE ESTUDIANTES EN ACTIVIDADES DEL EVENTO " + evento.getTitulo());
            System.out.println("-------------------------------------------------------------------------------");

            boolean continuarInscripciones = true;

            while (continuarInscripciones) {
                System.out.println("Ingrese legajo del estudiante a inscribir: ");
                String legajo = scanner.nextLine();

                System.out.println("Ingrese ID numérico de la actividad (ej: 1, 2...): ");
                int idActBuscada = scanner.nextInt();
                scanner.nextLine(); // Limpieza de búfer

                // Buscar Estudiante
                Estudiante estudianteEncontrado = null;
                for (Estudiante est : estudiantes) {
                    if (est.getLegajo().equalsIgnoreCase(legajo)) {
                        estudianteEncontrado = est;
                        break;
                    }
                }

                // Buscar Actividad en el evento
                Actividad actividadEncontrada = null;
                for (Actividad act : evento.getActividades()) {
                    if (act.getId() == idActBuscada) {
                        actividadEncontrada = act;
                        break;
                    }
                }

                // Generar Inscripción
                if (estudianteEncontrado != null && actividadEncontrada != null) {
                    actividadEncontrada.inscribir(estudianteEncontrado);
                    System.out.println("--> Inscripción realizada con éxito.");
                } else {
                    System.out.println("--> Error: No se encontró el estudiante o la actividad ingresada.");
                }

                System.out.println("¿Desea generar otra inscripción? S/N");
                String respuesta = scanner.nextLine().trim().toLowerCase();
                continuarInscripciones = respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí");
            }

            // Se muestran los datos del evento actual de forma polimórfica
            System.out.println("\n\n DATOS DEL EVENTO");
            evento.mostrarDatos();

            // Se consulta si desea continuar creando eventos
            System.out.println("\n\n¿Desea crear otro evento? S/N");
            String respuesta = scanner.nextLine().trim().toLowerCase();
            continuarEventos = respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí");
            idEvento++;
        }

        // Se muestra la cantidad total de eventos creados acumulados
        System.out.println("\n--------------------------------------------------");
        System.out.println("TOTAL DE EVENTOS CREADOS: " + EventoUniversitario.getCantidadEventos());
        System.out.println("--------------------------------------------------");

        scanner.close();
    }
}

