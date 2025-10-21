package crudpoo;

public abstract class Producto implements Vendible {
    private int id;
    private String nombre;
    private double precio;
    private int stock;

    private static int contador = 1;

    public Producto(String nombre, double precio, int stock) {
        this.id = contador++;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public int getId() {
        return id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    
    public abstract double calcularDescuento();
    
    public void reducirStock(int cantidad) {
        if (cantidad <= stock) {
            stock -= cantidad;

        } else {
            System.out.println("Stock insuficiente");
        }
    }

    @Override
    public String toString() {      // Representación legible
        return "id: " + id + ", nombre: '" + nombre + "', precio: " + precio + ", stock: " + stock + "";
    }


}
