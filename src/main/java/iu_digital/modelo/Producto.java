package iu_digital.modelo;

public abstract class Producto {
    private String nombre;
    private double precio;
    private ReglaDescuento reglaDescuento;

    public Producto(String nombre, double precio, ReglaDescuento reglaDescuento) {
        this.nombre = nombre;
        this.precio = precio;
        this.reglaDescuento = reglaDescuento;
    }
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public ReglaDescuento getReglaDescuento() {
        return reglaDescuento;
    }

    public void setReglaDescuento(ReglaDescuento reglaDescuento) {
        this.reglaDescuento = reglaDescuento;
    }

    public abstract double calcularPrecioFinal();
}
