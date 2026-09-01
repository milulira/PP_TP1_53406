import java.util.ArrayList;
import java.util.List;

public class AppAlternativo {

        public static void main(String[] args) {

            List<Estudiante> estudiantes = new ArrayList<>();

            estudiantes.add(new Estudiante("11111", "María Hemmerling"));
            estudiantes.add(new Estudiante("22222", "Arturo De la Barrera"));
            estudiantes.add(new Estudiante("33333", "Teresa Chavez"));

            EventoUniversitario evento = new EventoUniversitario("001", "Teatro Avanzado",22000,false);

            Sala sala = new Sala(1, "Aula Televisión");

            evento.AsignarSala(sala);

            evento.crearActividad(1, "Taller de Actuación III",50,"taller" );
            evento.crearActividad(2, "Charla de Carteleras",30,"charla" );

            evento.getActividades().get(0).inscribir(estudiantes.get(0));
            evento.getActividades().get(0).inscribir(estudiantes.get(1));

            evento.getActividades().get(1).inscribir(estudiantes.get(1));
            evento.getActividades().get(1).inscribir(estudiantes.get(2));

            evento.mostrarDatos();

        }
}
