package iu_digital;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import iu_digital.vista.VentanaPedido;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            VentanaPedido ventana = new VentanaPedido();
            ventana.setVisible(true);
        });
    }
}