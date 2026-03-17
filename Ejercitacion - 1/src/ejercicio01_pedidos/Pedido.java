package ejercicio01_pedidos;
import java.util.ArrayList;

public class Pedido {
    public ArrayList productos;
    public int total;

    public Pedido (){
        this.productos = new ArrayList<>();
        this.total = 0;
    }
}
