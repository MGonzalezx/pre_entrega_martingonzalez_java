package crudpoo;

import java.util.ArrayList;

public class CrudProductos extends CrudConsola<Producto> {
    
    private ArrayList<Producto> productos;

    public CrudProductos(ArrayList<Producto> productos) {
        this.productos = productos;

    }

    @Override
    public void crear() {
        System.out.println("1) Agregar Bebida");
        System.out.println("2) Agregar Chocolate");
        int op = leerEntero("Elegí una opción: ");

        if (op == 1) {
            String nombre = leerTexto("Nombre: ");
            double precio = leerDouble("Precio: ");
            int stock = leerEntero("Stock: ");
            double volumen = leerDouble("Volumen (litros): ");

            productos.add(new Bebida(nombre, precio, stock, volumen));
            System.out.println("Artículo creado.");

        } else if (op == 2) {
            String nombre = leerTexto("Nombre: ");
            double precio = leerDouble("Precio: ");
            int stock = leerEntero("Stock: ");
            int cacao = leerEntero("Porcentaje de cacao: ");

            productos.add(new Chocolate(nombre, precio, stock, cacao));
            System.out.println("Chocolate creado.");
        } else {
            System.out.println("Opción inválida.");
        }
    }

    @Override
    public void listar() {
        if (productos.isEmpty()) {
            System.out.println("(sin productos)");
        } else {
            for (Producto p : productos) {
                System.out.println(p);
            }
        }
    }

    @Override
    public void actualizar() {
        if (productos.isEmpty()) {
            System.out.println("(sin productos)");
        } else {
            this.listar();
            int id = leerEntero("Id del producto: ");
            for (Producto p : productos) {
                if (p.getId() == id) {

                    System.out.println("¿Qué quiere modificar del producto?");
                    System.out.println("1) Nombre");
                    System.out.println("2) Precio");
                    System.out.println("3) Ambos");
                    int op = leerEntero("Elegí una opción: ");
                    if (op == 1) {
                        String nuevoNombre = leerTexto("Nuevo nombre: ");
                        p.setNombre(nuevoNombre);
                    } else if (op == 2) {
                        double nuevoPrecio = leerDouble("Nuevo precio: ");
                        p.setPrecio(nuevoPrecio);
                    } else if (op == 3) {
                        String nuevoNombre = leerTexto("Nuevo nombre: ");
                        double nuevoPrecio = leerDouble("Nuevo precio: ");
                        p.setNombre(nuevoNombre);
                        p.setPrecio(nuevoPrecio);
                    }else{
                        System.out.println("Opción inválida.");
                        return;
                    }

                    
                    if (p instanceof Bebida) {
                        System.out.println("¿Cambiar volumen (litros)? 1=Sí / 0=No");
                        int cam = leerEntero("Opción: ");
                        if (cam == 1) {
                            int vol = leerEntero("Nuevo Volumen (litros): ");
                            ((Bebida) p).setVolumen(vol);
                        }
                    }

                    if (p instanceof Chocolate) {
                        System.out.println("¿Cambiar el porcentaje de cacao? 1=Sí / 0=No");
                        int cam = leerEntero("Opción: ");
                        if (cam == 1) {
                            double cacao = leerDouble("Nuevo porcentaje: ");
                            ((Chocolate) p).setPorcentajeCacao(cacao);
                        }
                    }

                    System.out.println("Actualizado: " + p);
                    return;
                }
            }
            System.out.println("No se encontró producto con id " + id);
        }

    }

    @Override
    public void eliminar() {
        if (productos.isEmpty()) {
            System.out.println("(sin productos)");
        } else {
            this.listar();
            int id = leerEntero("Id del producto a eliminar: ");
            System.out.println("¿Estás seguro? 1=Sí / 0=No");
            int op = leerEntero("Opción: ");
            if (op != 1) {
                System.out.println("Operación cancelada.");
                return;
            }
            System.out.println("Eliminando producto con id " + id + "...");
            boolean eliminado = productos.removeIf(p -> p.getId() == id);
            System.out.println(eliminado ? "Producto eliminado." : "No existía ese id.");
        }

    }
}
