import ejemplo_biblioteca.Biblioteca;
import ejemplo_biblioteca.Libro;
import ejemplo_biblioteca.Usuario;
import ejercicio01_pedidos.Producto;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        /* ejercicioBiblioteca(); */
        ejercicioPedidos();
        ejercicioCursos();
    }

    public static void ejercicioBiblioteca(){
        // Pedir datos por pantalla con Scanner (titulo, autor, nombre de usuario, dni)
        var estadoLibro = "Ocupado";
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingrese el nombre del libro: ");
        String titulo = sc.nextLine();

        System.out.println("Ingrese el autor del libro: ");
        String autor = sc.nextLine();

        System.out.println("Ingrese nombre de usuario: ");
        String nombreUsuario = sc.nextLine();

        System.out.println("Ingrese el dni de usuario: ");
        String dniUsuario = sc.nextLine();

        System.out.println("\n--- Datos Ingresados---");
        System.out.println("Nombre: " + titulo);
        System.out.println("Dni: " + autor);
        System.out.println("Usuario: " + nombreUsuario);
        System.out.println("Dni Usuario: " + dniUsuario);

        sc.close(); /* Es el nombre que le ponemos a la variable cuando inicializamos */

        /* Crear objetos Libro y Usuario con esos datos */
        Libro libro = new Libro(titulo, autor);
        Usuario usuario = new Usuario (nombreUsuario, dniUsuario);

        /* Crear instancia de Biblioteca y agregar los objetos a sus listas*/
        Biblioteca biblioteca  = new Biblioteca();
        System.out.println("Biblioteca Iniciada");
        /* Invocar prestarLibro(), consultarDisponibilidad(), devolverLibro()*/
        biblioteca.prestarLibro(libro, usuario);
        System.out.println("Al usuario: " + usuario.nombre + " se le presta el libro: " + libro.titulo);

        if (libro.disponible == false) {
            estadoLibro = "Ocupado";
        }
        biblioteca.consultarDisponibles(libro);
        System.out.println("El libro " + libro.titulo + " está: " + estadoLibro);

        biblioteca.devolverLibro(libro, usuario);
        System.out.println("El usuario: " + usuario.nombre + " devuelve el libro: " + libro.titulo );
        estadoLibro = "Liberado";
        biblioteca.consultarDisponibles(libro);
        System.out.println("El libro " + libro.titulo + " está: " + estadoLibro);
    }

    static void ejercicioPedidos(){
        Scanner sc = new Scanner(System.in);
        Producto producto = null;
        var ingresaProducto = true;
        while (ingresaProducto) {
            System.out.println("Ingrese el nombre del producto: ");
            String nombreProducto = sc.nextLine();

            System.out.println("Ingrese el precio del producto");
            String precioProducto = String.parseInt(sc.nextInt());
            producto =  new Producto(nombreProducto, precioProducto);

            System.out.println("¿Ingresa otro producto? 1 - Sí // 2 - No");
            String opcion = sc.nextLine();

            if (opcion.equals("2")) {
                ingresaProducto = false;
            }
        }
        System.out.println(producto);

    }
    static void ejercicioCursos(){}
}
