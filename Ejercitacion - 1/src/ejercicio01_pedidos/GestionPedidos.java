package ejercicio01_pedidos;
import java.util.ArrayList;
import java.util.List;

public class GestionPedidos {
    List<Pedido> pedidos = new ArrayList<>();
    List<Producto> productos = new ArrayList<>();

    public Producto agregarProducto(Pedido pedido, Producto producto) {
        productos.add(producto);
        pedido.total += producto.precioProducto;
        return producto;
    }

    public Producto quitarProducto(Pedido pedido, Producto producto) {
        productos.remove(producto);
        pedido.total -= producto.precioProducto;
        return producto;
    }

    public Pedido calcularTotal(Pedido pedido) {
        for (Producto producto: productos) {
            pedido.total += producto.precioProducto;
        }
        return pedido;
    }

}
