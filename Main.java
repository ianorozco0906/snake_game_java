import javax.swing.JFrame;
import javax.swing.SwingUtilities;

/**
 * Punto de entrada: crea la ventana y le agrega el panel del juego.
 */
public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame ventana = new JFrame("Snake - Proyecto POO");
            ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            ventana.setResizable(false);
            ventana.add(new PanelJuego());
            ventana.pack();
            ventana.setLocationRelativeTo(null);
            ventana.setVisible(true);
        });
    }
}
