package ejercicio5_esports;

/**
 * Jugador de e-sports.
 *
 * RELACION: AGREGACION respecto del Equipo. El jugador existe de forma
 * independiente: si el equipo se disuelve, pasa a ser agente libre.
 */
public class Jugador {

    private final String nick;
    private final String nombreReal;
    private int partidasJugadas;
    private int victorias;
    private boolean agenteLibre = true;

    public Jugador(String nick, String nombreReal) {
        this.nick = nick;
        this.nombreReal = nombreReal;
    }

    public void registrarPartida(boolean gano) {
        partidasJugadas++;
        if (gano) {
            victorias++;
        }
    }

    public double winRate() {
        return partidasJugadas == 0 ? 0.0 : (victorias * 100.0) / partidasJugadas;
    }

    void setAgenteLibre(boolean agenteLibre) {
        this.agenteLibre = agenteLibre;
    }

    public boolean esAgenteLibre() {
        return agenteLibre;
    }

    public String getNick() {
        return nick;
    }

    public String getNombreReal() {
        return nombreReal;
    }

    @Override
    public String toString() {
        return String.format("%s (%s) - %d PJ, %d V, %.1f%% WR%s",
                nick, nombreReal, partidasJugadas, victorias, winRate(),
                agenteLibre ? " [AGENTE LIBRE]" : "");
    }
}
