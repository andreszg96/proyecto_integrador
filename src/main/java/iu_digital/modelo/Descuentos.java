package iu_digital.modelo;

public class Descuentos {

    // Expresión lambda usando la interfaz funcional ReglaDescuento
    public static final ReglaDescuento DESCUENTO_MAYOR_A_10 = (precioBase) -> {
        if (precioBase > 10.0) {
            return precioBase * 0.85; // Aplica 15% de descuento
        }
        return precioBase; // Aplica 0% de descuento
    };

    public static double calcularTotalConLambda(double monto) {
        return DESCUENTO_MAYOR_A_10.aplicarDescuento(monto);
    }
}