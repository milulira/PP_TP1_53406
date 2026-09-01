public class Sala { //Esta clase existe de manera independiente (agregación)
    public int Id;
    public String nombre;

    public Sala(int Id, String nombre) {
        this.Id = Id;
        this.nombre = nombre;
    }
    //Métodos gets y sets
    public int getId() {
        return Id;
    }
    public void setId(int Id) {
        this.Id = Id;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            return;
        }
        this.nombre = nombre;
    }
}
