package ejercicio5_esports;

import java.util.ArrayList;
import java.util.List;

/**
 * Historial de trofeos (vitrina) del equipo.
 *
 * RELACION: COMPOSICION respecto del Equipo. Si el equipo desaparece como
 * personeria juridica, el historial deja de existir como entidad activa.
 */
public class HistorialTrofeos {

    private final List<Trofeo> trofeos = new ArrayList<>();

    // Lo crea el Equipo (mismo paquete).
    HistorialTrofeos() {
    }

    public Trofeo registrarTrofeo(String torneo, int anio, double premioUsd) {
        Trofeo trofeo = new Trofeo(torneo, anio, premioUsd);
        trofeos.add(trofeo);
        return trofeo;
    }

    /** Suma de premios obtenidos por el equipo. */
    public double totalPremiosUsd() {
        double total = 0;
        for (Trofeo t : trofeos) {
            total += t.getPremioUsd();
        }
        return total;
    }

    public List<Trofeo> getTrofeos() {
        return new ArrayList<>(trofeos);
    }

    public int cantidad() {
        return trofeos.size();
    }
}
