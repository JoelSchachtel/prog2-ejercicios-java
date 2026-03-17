package ejemplo_biblioteca;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
    List<Libro> libros = new ArrayList<>();
    List<Usuario> usuarios = new ArrayList<>();

    public boolean prestarLibro(Libro libro, Usuario usuario) {
        if (libro.disponible) {
            libro.disponible = false;
            usuario.libroActual = libro;
            return true;
        }
        return false;
    }

    public Libro devolverLibro(Libro libro, Usuario usuario) {
        libro.disponible = true;
        usuario.libroActual = null;
        return libro;
    }

    public boolean consultarDisponibles(Libro libro) {
        return libro.disponible;
    }

}
