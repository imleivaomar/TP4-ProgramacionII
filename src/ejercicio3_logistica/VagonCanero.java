package ejercicio3_logistica;

/**
 * Vagon canero.
 *
 * RELACION: AGREGACION respecto del TrenAzucarero. Los vagones existen de forma
 * independiente: pueden desengancharse y asignarse a otros trenes.
 */
public class VagonCanero {

    private final String codigo;
    private final double capacidadToneladas;

    public VagonCanero(String codigo, double capacidadToneladas) {
        if (capacidadToneladas <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser positiva.");
        }
        this.codigo = codigo;
        this.capacidadToneladas = capacidadToneladas;
    }

    public String getCodigo() {
        return codigo;
    }

    public double getCapacidadToneladas() {
        return capacidadToneladas;
    }

    @Override
    public String toString() {
        return "Vagon " + codigo + " (" + capacidadToneladas + " t)";
    }
}
