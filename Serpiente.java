import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * La serpiente: un cuerpo (lista de puntos), una dirección y la lógica de movimiento.
 * El primer elemento de la lista es la cabeza.
 */
public class Serpiente {
    private final LinkedList<Punto> cuerpo = new LinkedList<>();
    private Direccion direccion;            // dirección con la que se movió por última vez
    private Direccion direccionSiguiente;   // dirección pedida por el jugador para el próximo movimiento

    public Serpiente(Punto inicio, Direccion direccionInicial, int longitudInicial) {
        this.direccion = direccionInicial;
        this.direccionSiguiente = direccionInicial;
        // Construimos el cuerpo hacia atrás de la dirección inicial
        Punto actual = inicio;
        for (int i = 0; i < longitudInicial; i++) {
            cuerpo.addLast(actual);
            actual = new Punto(actual.getX() - direccionInicial.getDx(),
                               actual.getY() - direccionInicial.getDy());
        }
    }

    /** Pide un cambio de dirección; se ignora si es dar media vuelta. */
    public void cambiarDireccion(Direccion nueva) {
        if (!nueva.esOpuesta(direccion)) {
            direccionSiguiente = nueva;
        }
    }

    /**
     * Avanza un paso. Si crece es true, no se quita la cola (la serpiente se alarga).
     */
    public void mover(boolean crece) {
        direccion = direccionSiguiente;
        cuerpo.addFirst(getCabeza().mover(direccion));
        if (!crece) {
            cuerpo.removeLast();
        }
    }

    public Punto getCabeza() {
        return cuerpo.getFirst();
    }

    /** Punto donde estaría la cabeza si avanzara ahora (para saber si va a comer). */
    public Punto proximaCabeza() {
        return getCabeza().mover(direccionSiguiente);
    }

    /** ¿La cabeza choca con alguna parte de su propio cuerpo? */
    public boolean chocaConsigoMisma() {
        Punto cabeza = getCabeza();
        // Empezamos en 1 para no comparar la cabeza consigo misma
        for (int i = 1; i < cuerpo.size(); i++) {
            if (cuerpo.get(i).equals(cabeza)) {
                return true;
            }
        }
        return false;
    }

    public boolean ocupa(Punto p) {
        return cuerpo.contains(p);
    }

    public int getLongitud() {
        return cuerpo.size();
    }

    /** Copia del cuerpo para dibujar sin poder modificar el original. */
    public List<Punto> getCuerpo() {
        return new ArrayList<>(cuerpo);
    }
}
