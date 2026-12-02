package iu_digital.modelo;

@FunctionalInterface
public interface ReglaDescuento {
    double aplicarDescuento(double precioBase);
}
