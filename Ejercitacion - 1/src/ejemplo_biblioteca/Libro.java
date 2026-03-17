package ejemplo_biblioteca;

public class Libro {
    public String titulo;
    String autor;
    public boolean disponible;

    public Libro(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
        this.disponible = true;
    }
}
