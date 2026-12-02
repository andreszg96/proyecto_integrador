package iu_digital.vista;

import iu_digital.BD.ConexionBD;
import iu_digital.modelo.Descuentos;

import javax.swing.*;
import java.awt.*;

public class VentanaPedido extends JFrame {

    private JPanel mainPanel;
    private JTextField txtMontoTotal;
    private JButton btnCalcularDescuento;
    private JTextArea txtAreaResultado;

    public VentanaPedido() {
        inicializarVentana();
        registrarEventos();
        iniciarConexionBD();
    }

    private void inicializarVentana() {
        setTitle("Sistema de Pedido - IU Digital");
        setContentPane(mainPanel);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        pack();
        setSize(450, 350);
        setResizable(false);
        setLocationRelativeTo(null);
    }

    private void iniciarConexionBD() {
        String mensajeBD = ConexionBD.conectarYVerificar();
        if (mensajeBD.startsWith("✅")) {
            mostrarMensaje(mensajeBD, new Color(0, 128, 0));
        } else {
            mostrarMensaje(mensajeBD, Color.RED);
        }
    }

    private void registrarEventos() {
        btnCalcularDescuento.addActionListener(e -> calcularYMostrarDescuento());
    }

    private void calcularYMostrarDescuento() {
        try {
            double monto = Double.parseDouble(txtMontoTotal.getText().trim());

            if (monto < 0) {
                mostrarMensaje("⚠️ Por favor ingrese un monto mayor o igual a 0.", Color.RED);
                return;
            }

            double montoFinal = Descuentos.calcularTotalConLambda(monto);
            mostrarMensaje(
                    String.format("Monto base: $%.2f\nTotal con descuento: $%.2f", monto, montoFinal),
                    new Color(0, 102, 204)
            );

        } catch (NumberFormatException ex) {
            mostrarMensaje("⚠️ Error: Ingrese un valor numérico válido.", Color.RED);
        }
    }

    private void mostrarMensaje(String texto, Color color) {
        txtAreaResultado.setForeground(color);
        txtAreaResultado.setText(texto);
    }
}