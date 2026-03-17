package ejemplo_biblioteca;

public class Usuario {
    public String nombre;
    String dni;
    Libro libroActual;

    public Usuario (String nombre, String dni) {
        this.nombre = nombre;
        this.dni = dni;
    }
}
