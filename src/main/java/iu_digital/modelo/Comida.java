package iu_digital.modelo;

public class Comida extends Producto {
    private boolean esVegetariana;

    public Comida(String nombre, double precio, boolean esVegetariana, ReglaDescuento reglaDescuento) {
        super(nombre, precio, reglaDescuento);
        this.esVegetariana = esVegetariana;
    }

    public boolean isEsVegetariana() {
        return esVegetariana;
    }

    public void setEsVegetariana(boolean esVegetariana) {
        this.esVegetariana = esVegetariana;
    }

    @Override
    public double calcularPrecioFinal() {
        return getReglaDescuento().aplicarDescuento(getPrecio());
    }
}
