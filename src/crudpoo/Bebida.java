package crudpoo;

public class Bebida extends Producto {
    private double volumen; // en litros

    public Bebida(String nombre, double precio, int stock, double volumen) {
        super(nombre, precio, stock);
        this.volumen = volumen;
    }

    public double getVolumen() {
        return volumen;
    }

    public void setVolumen(double volumen) {
        this.volumen = volumen;
    }

    @Override
    public double calcularDescuento() {
        return getPrecio() * 0.10; // 10% de descuento
    }

    @Override
    public String toString() {
        return "Bebida: " + super.toString() + ", volumen: " + volumen;
    }

   
}
