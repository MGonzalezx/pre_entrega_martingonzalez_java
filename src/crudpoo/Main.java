package crudpoo;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        final ArrayList<Producto> productos = new ArrayList<>();
        final ArrayList<Pedido> pedidos = new ArrayList<>();

        int opcion;


        final CrudProductos crudProd = new CrudProductos(productos);
        final CrudPedidos cruPedidos = new CrudPedidos(pedidos,productos);


         productos.add(new Bebida("Agua Mineral", 50.0, 100, 1.5));
         productos.add(new Chocolate("Chocolate Amargo", 120.0, 50, 70));


        System.out.println("---------------------------------------\n");
		System.out.println("***SISTEMA DE GESTIÓN - TECHLAB ***\n");
        System.out.println("---------------------------------------\n");
		   
        
        do {
            System.out.println("\n=== Menú Principal ===");
            System.out.println("1) Menú Productos");
            System.out.println("2) Menú Pedido");
            System.out.println("3) Listar Pedidos");
            System.out.println("4) Salir");
            System.out.print("Opción: ");
            String linea = crudProd.scanner.nextLine();

             try {
                opcion = Integer.parseInt(linea.trim());
            } catch (NumberFormatException e) {
                opcion = -1;
            }
            switch (opcion) {
                case 1 -> {
                    int op;
                    do {
                        crudProd.mostrarOpciones("Productos");
                        op = crudProd.leerEntero("");
                        switch (op) {
                            case 1 -> crudProd.crear();
                            case 2 -> crudProd.listar();
                            case 0 -> System.out.println("Volviendo al menú principal...");
                            default -> System.out.println("Opción inválida");
                        }
                    } while (op != 0);
                }
                case 2 -> {
                    int op;
                    do {
                    cruPedidos.mostrarOpciones("Pedidos");
                        op = cruPedidos.leerEntero("");
                        switch (op) {
                            case 1 -> cruPedidos.crear();
                            case 2 -> cruPedidos.listar();
                            case 3 -> cruPedidos.actualizar();
                            case 4 -> cruPedidos.eliminar();
                            case 0 -> System.out.println("Volviendo al menú principal...");
                            default -> System.out.println("Opción inválida");
                        }
                    } while (op != 0);
                }
                case 3 -> {
                    System.out.println("Funcionalidad de listar pedidos no implementada aún.");
                }
                case 4 -> System.out.println("\" ---------------------------\\" + //
                                        "\"\r\n" + //
                                        "\"***TENGA UN BUEN DIA***\\" + //
                                        "\"\r\n" + //
                                        "\"---------------------------\\" + //
                                        "\"");
                default -> System.out.println("Opción inválida");
                    
                
                   
            
                
            }
        } while (opcion != 4);
    }
}