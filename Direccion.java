/**
 * Enum que representa las 4 direcciones posibles de la serpiente.
 * Cada dirección sabe cuánto cambia la posición (dx, dy) y cuál es su opuesta.
 */
public enum Direccion {
    ARRIBA(0, -1),
    ABAJO(0, 1),
    IZQUIERDA(-1, 0),
    DERECHA(1, 0);

    private final int dx;
    private final int dy;

    Direccion(int dx, int dy) {
        this.dx = dx;
        this.dy = dy;
    }

    public int getDx() {
        return dx;
    }

    public int getDy() {
        return dy;
    }

    /** Devuelve true si la otra dirección es justo la contraria a esta. */
    public boolean esOpuesta(Direccion otra) {
        return this.dx + otra.dx == 0 && this.dy + otra.dy == 0;
    }
}
