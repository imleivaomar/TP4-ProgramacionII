package ejercicio5_esports;

/**
 * Trofeo ganado por el equipo.
 *
 * RELACION: COMPOSICION respecto del HistorialTrofeos (que a su vez es parte
 * del Equipo). Se crea dentro del historial.
 */
public class Trofeo {

    private final String torneo;
    private final int anio;
    private final double premioUsd;

    // Lo crea el HistorialTrofeos (mismo paquete).
    Trofeo(String torneo, int anio, double premioUsd) {
        this.torneo = torneo;
        this.anio = anio;
        this.premioUsd = premioUsd;
    }

    public double getPremioUsd() {
        return premioUsd;
    }

    public String getTorneo() {
        return torneo;
    }

    public int getAnio() {
        return anio;
    }

    @Override
    public String toString() {
        return String.format("%s %d ($%.0f)", torneo, anio, premioUsd);
    }
}
