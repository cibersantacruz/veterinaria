package interfaz;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                try {
                    UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
                } catch (Exception e) {
                    System.err.println("No se pudo aplicar el estilo del sistema: " + e.getMessage());
                }
                new VentanaPrincipal().setVisible(true);
            }
        });
    }
}
