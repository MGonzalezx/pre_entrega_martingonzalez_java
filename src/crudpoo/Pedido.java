package crudpoo;

import java.util.List;

public class Pedido {
    private int id;
    private List<Producto> pedido_productos;
    private double total;

    private static int contador = 1;
    public Pedido(List<Producto> productos) {
        this.id = contador++;
        this.pedido_productos = productos;
        this.total = calcularTotal();
    }

    public double calcularTotal() {
        double suma = 0;
        for (Producto producto : pedido_productos) {
            suma += producto.getPrecio();
            if (suma > 500) {
                suma -= producto.calcularDescuento();
            }
        }
        return suma;
    }


    @Override
    public String toString() {
        return "Pedido{id=" + id + ", productos=" + pedido_productos + ", total=" + total + "}";
    }
}
