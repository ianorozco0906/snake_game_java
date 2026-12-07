import java.util.Objects;

/**
 * Una posición en la cuadrícula del juego (columna x, fila y).
 * Es inmutable: una vez creado no cambia, así evitamos errores.
 */
public class Punto {
    private final int x;
    private final int y;

    public Punto(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    /** Devuelve un NUEVO punto desplazado en la dirección indicada. */
    public Punto mover(Direccion direccion) {
        return new Punto(x + direccion.getDx(), y + direccion.getDy());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Punto)) return false;
        Punto otro = (Punto) o;
        return x == otro.x && y == otro.y;
    }

    @Override
    public int hashCode() {
        return Objects.hash(x, y);
    }

    @Override
    public String toString() {
        return "(" + x + ", " + y + ")";
    }
}
