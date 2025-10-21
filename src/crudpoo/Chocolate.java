package crudpoo;

public class Chocolate extends Producto {
    private double porcentajeCacao; // en porcentaje

    public Chocolate(String nombre, double precio, int stock, double porcentajeCacao) {
        super(nombre, precio, stock);
        this.porcentajeCacao = porcentajeCacao;
    }

    public double getPorcentajeCacao() {
        return porcentajeCacao;
    }

    public void setPorcentajeCacao(double porcentajeCacao) {
        this.porcentajeCacao = porcentajeCacao;
    }

    @Override
    public double calcularDescuento() {
        return getPrecio() * 0.15; // 15% de descuento
    }

    @Override
    public String toString() {
        return "Chocolate: " + super.toString() + ", porcentajeCacao: " + porcentajeCacao;
    }
}
