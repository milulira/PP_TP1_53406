import java.time.LocalDate;

public class Inscripcion {
    private Actividad actividad;
    private Estudiante estudiante;
    private LocalDate fecha;
    private String estado;


    //Constructor
    public Inscripcion(Actividad actividad, Estudiante estudiante, LocalDate fecha, String estado) {
        this.actividad = actividad;
        this.estudiante = estudiante;
        this.fecha = fecha;
        this.estado = estado;
    }
    //Métodos gets
    public LocalDate getFecha() {
        return fecha;
    }
    public String getEstado() {
        return estado;
    }
    public Actividad getActividad() {
        return actividad;
    }
    public Estudiante getEstudiante() {
        return estudiante;
    }
    public void confirmar() {
        this.estado = "CONFIRMADA";
    }
}
