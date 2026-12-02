package iu_digital.modelo;

public class Bebida extends Producto {
    private int volumen;

    public Bebida(String nombre, double precio, int volumen, ReglaDescuento reglaDescuento) {
        super(nombre, precio, reglaDescuento);
        this.volumen = volumen;
    }

    public int getVolumen() {
        return volumen;
    }

    public void setVolumen(int volumen) {
        this.volumen = volumen;
    }

    @Override
    public double calcularPrecioFinal() {
        return getReglaDescuento().aplicarDescuento(getPrecio());
    }
}