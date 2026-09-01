import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public abstract class Actividad { //Esta clase es una clase Abstracta
    private int id;
    private String titulo;
    private int cupoMaximo;

    public List<Inscripcion> inscripciones;
    //Variable de clase
    public static final int CUPO_MINIMO;

    //Inicializador estático
    static {
        CUPO_MINIMO = 3;
        System.out.println("Inicializador estático: se cargó la clase Actividad.");
    }
    //Constructor de la clase Actividad
    public Actividad(int id, String titulo, int cupo) {
        this.id = id;
        this.titulo = titulo;
        this.cupoMaximo = (cupo > CUPO_MINIMO) ? cupo : CUPO_MINIMO;
        this.inscripciones = new ArrayList<>();
    }

    //Métodos gets y sets
    public int getId() {return id;}
    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        if (titulo == null || titulo.isBlank()) {
            return;
        }
        this.titulo = titulo;
    }

    public int getCupoMaximo() {
        return cupoMaximo;
    }
    public void setCupoMaximo(int cupo) {
        this.cupoMaximo =(cupo > CUPO_MINIMO) ? cupo : CUPO_MINIMO;
    }

    //Métodos
    public Inscripcion inscribir(Estudiante estudiante) {
        Inscripcion inscripcion = new Inscripcion(this, estudiante, LocalDate.now(), "REGISTRADA");
        inscripciones.add(inscripcion);
        return inscripcion;
    }

    public List<Inscripcion> getInscripciones() {
        return inscripciones;
    }

    public void mostrarInscripciones() {
        if (inscripciones.isEmpty()) {
            System.out.println("  Sin inscripciones registradas.");
            return;
        }
        System.out.println(" Inscripciones registradas:");
        for (Inscripcion inscripcion : inscripciones) {
            System.out.println(" " + inscripcion.getFecha() + " - "+ inscripcion.getEstado() + " - " + inscripcion.getEstudiante().getNombre() + "(Legajo: " + inscripcion.getEstudiante().getLegajo() + ")");
        }
    }

    public final void mostrarIdentificacion() { //Polimorfismo: las subclases implementan su version de getTipo().
        System.out.println("- " + getTipo() + ": " + titulo + " (id=" + id + ")" + " - Cupo máximo: " + cupoMaximo);
    }

    //Método abstracto: cada tipo de actividad calcula su costo de materiales de manera diferente
    public abstract double calcularCostoMateriales();
    public abstract String getTipo();//Método abstracto usado para evidenciar polimorfismo en la salida del programa
}