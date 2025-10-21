package crudpoo;

import java.util.ArrayList;

public class CrudPedidos extends CrudConsola<Pedido> {

    private final ArrayList<Pedido> pedidos;
    private ArrayList<Producto> productos;

    public CrudPedidos(ArrayList<Pedido> pedidos, ArrayList<Producto> productos) {
        this.pedidos = pedidos;
        this.productos = productos;
    }


    @Override
    public void mostrarOpciones(String titulo) {
        System.out.println("\n=== Menú "+ titulo +" ===");
        System.out.println("1) Crear");
        System.out.println("2) Listar");
        System.out.println("0) Volver/Salir");
        System.out.print("Opción: ");
    }

    @Override
    public void crear() {

        if (this.productos.isEmpty()) {
            System.out.println("No hay productos disponibles en el sistema.");
            return;
        }

        int cantidadProductos = leerEntero("¿Cuántos productos va a agregar al pedido?: ");
        if (cantidadProductos <= 0) {
            System.out.println("No se puede crear un pedido vacío.");
            return;
        }

        ArrayList<Producto> productosPedido = new ArrayList<>();
        for (Producto p : productos) {
            System.out.println(p);
        }
        for (int i = 0; i < cantidadProductos; i++) {
            int id = leerEntero("Id del producto: ");
            int cantidad = leerEntero("Cantidad: ");
            for (Producto p : productos) {
                if (p.getId() == id) {
                    
                    if (cantidad <= 0) {
                        System.out.println("Cantidad inválida.");
                        return;
                    }
                    if (p.getStock() < cantidad) {
                        System.out.println("Stock insuficiente para el producto: " + p.getNombre());
                        return;
                    }else{
                        // Descontar stock
                        p.reducirStock(cantidad);

                        
                        productosPedido.add(p);
                        
                    }
                }
            }
        }


        Pedido nuevoPedido = new Pedido(productosPedido);
        pedidos.add(nuevoPedido);
        System.out.println("Pedido creado exitosamente: " + nuevoPedido);
    }

    @Override
    public void listar() {
        if (pedidos.isEmpty()) {
            System.out.println("(sin pedidos)");
        } else {
            for (Pedido p : pedidos) {
                System.out.println(p);
            }
        }
    }

    @Override
    public void actualizar() {
        System.out.println("Funcionalidad de actualizar pedido aún no implementada.");
    }

    @Override
    public void eliminar() {
        System.out.println("Funcionalidad de eliminar pedido aún no implementada.");
    }

}
