import java.util.Random;

/**
 * La comida que aparece en una posición aleatoria libre del tablero.
 */
public class Comida {
    private Punto posicion;
    private final int columnas;
    private final int filas;
    private final Random azar = new Random();

    public Comida(int columnas, int filas, Serpiente serpiente) {
        this.columnas = columnas;
        this.filas = filas;
        reaparecer(serpiente);
    }

    /** Coloca la comida en una celda al azar que no esté ocupada por la serpiente. */
    public void reaparecer(Serpiente serpiente) {
        Punto candidato;
        do {
            candidato = new Punto(azar.nextInt(columnas), azar.nextInt(filas));
        } while (serpiente.ocupa(candidato));
        posicion = candidato;
    }

    public Punto getPosicion() {
        return posicion;
    }
}
