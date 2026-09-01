import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Scanner;

public class EventoUniversitario {
    //Declaro atributos
    private final String Id; //final quiere decir que es una constante y que su valor no puede ser modificado
    private String titulo;
    private double costoBase;
    private boolean gratuito;

    //Variable de clase
    private static int cantidadEventos;

    //Clases relacionadas
    public Sala sala;
    public List<Actividad> actividades;

    //Inicializador estático
    static {
        cantidadEventos = 0;
        System.out.println("Inicializador estático: se cargó la clase EventoUniversitario.");
    }

    //Constructor principal: se inicializan los atributos
    public EventoUniversitario(String Id, String titulo, double costo, boolean gratuito) {
        this.Id = Id;
        this.titulo = titulo;
        this.costoBase = gratuito ? 0 : costo;
        this.gratuito = gratuito;
        this.actividades = new ArrayList<>(); //Implementación de composición
        cantidadEventos++;
    }

    //Constructor de copia: se copian los atributos de EventoUniversitario
    public EventoUniversitario(EventoUniversitario otro) {
        this.Id = otro.Id;
        this.titulo = otro.titulo;
        this.costoBase = otro.costoBase;
        this.gratuito = otro.gratuito;
        this.actividades = new ArrayList<>();
        cantidadEventos++;
    }

    //Métodos sets y gets
    public String getId(){
        return Id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        if (titulo != null && !titulo.isBlank())
            this.titulo = titulo;
    }

    //Métodos
    public double calcularCostoEstimado() {
        if (gratuito) {
            return 0.0;
        }
        double sumaMateriales = 0.0;
        for (Actividad actividad : actividades) {
            sumaMateriales += actividad.calcularCostoMateriales(); // Polimorfismo
        }
        return (costoBase + sumaMateriales) * 1.21;
    }

    public Sala getSala() {
        return sala;
    }
    public void AsignarSala(Sala sala) {
        this.sala = sala;
    }

    //Representacion de composicion
    public void crearActividad(int Id, String titulo, int cupo, String tipoActividad) {

        Scanner scanner = new Scanner(System.in);

        switch (tipoActividad) {
            case "charla":
                System.out.print("Ingrese el nombre del disertante para la charla " + titulo + ": ");
                String disertante = scanner.nextLine();
                Actividad charla = new Charla(Id, titulo, cupo, disertante);
                this.actividades.add(charla);
                break;
            case "taller":
                System.out.print("¿El taller " + titulo + " requiere el uso de Notebook? : S/N  ");
                String respuesta = scanner.nextLine().trim().toLowerCase();
                boolean requiereNotebook = false;
                if (respuesta.equals("s") || respuesta.equals("si") || respuesta.equals("sí")) {
                    requiereNotebook = true;
                }
                Actividad Taller = new Taller(Id, titulo,requiereNotebook, cupo);
                this.actividades.add(Taller);
                break;
            default:
                System.out.println("Error: Tipo de actividad no reconocido.");
        }
    }
    public List<Actividad> getActividades() {
        return Collections.unmodifiableList(actividades);
    }

    public void mostrarDatos() {
        System.out.println("______________________________________________________________________________________________");
        System.out.println("Evento=" + Id);
        System.out.println("TÍtulo=" + titulo);
        System.out.println("Costo=" + this.calcularCostoEstimado());
        System.out.println("Sala asignada: " +(sala != null ? sala.getNombre() : "Sin sala")+"\n");
        System.out.println("Actividades: ");
        System.out.println("____________");
        for (Actividad actividad : actividades) {
            actividad.mostrarIdentificacion();
            actividad.mostrarInscripciones();
        }
        System.out.println("______________________________________________________________________________________________");
    }

    public static int getCantidadEventos() {
        return cantidadEventos;
    }

}