package ejercicio5_esports;

import java.util.ArrayList;
import java.util.List;

/**
 * Equipo de e-sports.
 *
 * RELACIONES:
 *  - AGREGACION con Jugador: si el equipo se disuelve, los jugadores quedan
 *    como agentes libres (sobreviven).
 *  - COMPOSICION con HistorialTrofeos: la vitrina nace y muere con el equipo.
 */
public class Equipo {

    private final String nombre;
    private final List<Jugador> jugadores = new ArrayList<>(); // agregacion
    private final HistorialTrofeos historial;                  // composicion
    private boolean disuelto = false;

    public Equipo(String nombre) {
        this.nombre = nombre;
        this.historial = new HistorialTrofeos();
    }

    public void ficharJugador(Jugador jugador) {
        if (disuelto) {
            throw new IllegalStateException("El equipo esta disuelto.");
        }
        if (!jugadores.contains(jugador)) {
            jugadores.add(jugador);
            jugador.setAgenteLibre(false);
        }
    }

    public HistorialTrofeos getHistorial() {
        if (disuelto) {
            throw new IllegalStateException("El historial dejo de existir al disolverse el equipo.");
        }
        return historial;
    }

    /** Disolucion: los jugadores quedan libres (agregacion); el historial se invalida (composicion). */
    public void disolver() {
        for (Jugador j : jugadores) {
            j.setAgenteLibre(true);
        }
        jugadores.clear();
        disuelto = true;
    }

    public boolean estaDisuelto() {
        return disuelto;
    }

    public List<Jugador> getJugadores() {
        return new ArrayList<>(jugadores);
    }

    public String getNombre() {
        return nombre;
    }
}
