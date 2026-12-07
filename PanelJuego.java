import javax.swing.JPanel;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.util.List;

/**
 * Panel principal: contiene el estado del juego, el ciclo (Timer) y el dibujo.
 */
public class PanelJuego extends JPanel implements ActionListener {
    private static final int TAMANO_CELDA = 25;
    private static final int COLUMNAS = 24;
    private static final int FILAS = 24;
    private static final int RETARDO_INICIAL_MS = 130;
    private static final int RETARDO_MINIMO_MS = 60;

    private Serpiente serpiente;
    private Comida comida;
    private int puntaje;
    private boolean juegoTerminado;
    private final Timer temporizador;

    public PanelJuego() {
        setPreferredSize(new Dimension(COLUMNAS * TAMANO_CELDA, FILAS * TAMANO_CELDA));
        setBackground(new Color(20, 24, 30));
        setFocusable(true);
        addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                manejarTecla(e.getKeyCode());
            }
        });

        temporizador = new Timer(RETARDO_INICIAL_MS, this);
        reiniciar();
    }

    private void reiniciar() {
        serpiente = new Serpiente(new Punto(COLUMNAS / 2, FILAS / 2), Direccion.DERECHA, 3);
        comida = new Comida(COLUMNAS, FILAS, serpiente);
        puntaje = 0;
        juegoTerminado = false;
        temporizador.setDelay(RETARDO_INICIAL_MS);
        temporizador.start();
    }

    private void manejarTecla(int tecla) {
        switch (tecla) {
            case KeyEvent.VK_UP, KeyEvent.VK_W -> serpiente.cambiarDireccion(Direccion.ARRIBA);
            case KeyEvent.VK_DOWN, KeyEvent.VK_S -> serpiente.cambiarDireccion(Direccion.ABAJO);
            case KeyEvent.VK_LEFT, KeyEvent.VK_A -> serpiente.cambiarDireccion(Direccion.IZQUIERDA);
            case KeyEvent.VK_RIGHT, KeyEvent.VK_D -> serpiente.cambiarDireccion(Direccion.DERECHA);
            case KeyEvent.VK_ENTER -> {
                if (juegoTerminado) {
                    reiniciar();
                }
            }
            default -> { }
        }
    }

    /** Se llama en cada "tick" del Timer: aquí vive la lógica del juego. */
    @Override
    public void actionPerformed(ActionEvent e) {
        if (!juegoTerminado) {
            actualizar();
        }
        repaint();
    }

    private void actualizar() {
        boolean come = serpiente.proximaCabeza().equals(comida.getPosicion());
        serpiente.mover(come);

        if (come) {
            puntaje += 10;
            comida.reaparecer(serpiente);
            // Cada vez más rápido, hasta un límite
            int nuevoRetardo = Math.max(RETARDO_MINIMO_MS, temporizador.getDelay() - 3);
            temporizador.setDelay(nuevoRetardo);
        }

        if (chocaConPared() || serpiente.chocaConsigoMisma()) {
            juegoTerminado = true;
            temporizador.stop();
        }
    }

    private boolean chocaConPared() {
        Punto cabeza = serpiente.getCabeza();
        return cabeza.getX() < 0 || cabeza.getX() >= COLUMNAS
            || cabeza.getY() < 0 || cabeza.getY() >= FILAS;
    }

    // ---------------------------- DIBUJO ----------------------------

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        dibujarComida(g2);
        dibujarSerpiente(g2);
        dibujarPuntaje(g2);
        if (juegoTerminado) {
            dibujarGameOver(g2);
        }
    }

    private void dibujarComida(Graphics2D g2) {
        Punto p = comida.getPosicion();
        g2.setColor(new Color(235, 77, 75));
        g2.fillOval(p.getX() * TAMANO_CELDA + 2, p.getY() * TAMANO_CELDA + 2,
                    TAMANO_CELDA - 4, TAMANO_CELDA - 4);
    }

    private void dibujarSerpiente(Graphics2D g2) {
        List<Punto> cuerpo = serpiente.getCuerpo();
        for (int i = 0; i < cuerpo.size(); i++) {
            Punto p = cuerpo.get(i);
            g2.setColor(i == 0 ? new Color(120, 224, 143) : new Color(46, 204, 113));
            g2.fillRoundRect(p.getX() * TAMANO_CELDA + 1, p.getY() * TAMANO_CELDA + 1,
                             TAMANO_CELDA - 2, TAMANO_CELDA - 2, 8, 8);
        }
    }

    private void dibujarPuntaje(Graphics2D g2) {
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 16));
        g2.drawString("Puntaje: " + puntaje, 10, 22);
    }

    private void dibujarGameOver(Graphics2D g2) {
        g2.setColor(new Color(0, 0, 0, 170));
        g2.fillRect(0, 0, getWidth(), getHeight());

        g2.setColor(Color.WHITE);
        g2.setFont(new Font("SansSerif", Font.BOLD, 40));
        centrarTexto(g2, "Game Over", getHeight() / 2 - 10);

        g2.setFont(new Font("SansSerif", Font.PLAIN, 18));
        centrarTexto(g2, "Puntaje final: " + puntaje, getHeight() / 2 + 25);
        centrarTexto(g2, "Presiona ENTER para jugar de nuevo", getHeight() / 2 + 55);
    }

    private void centrarTexto(Graphics2D g2, String texto, int y) {
        FontMetrics fm = g2.getFontMetrics();
        g2.drawString(texto, (getWidth() - fm.stringWidth(texto)) / 2, y);
    }
}
