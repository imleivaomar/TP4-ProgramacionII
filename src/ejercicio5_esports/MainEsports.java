package ejercicio5_esports;

/**
 * Demo del Ejercicio 5 - E-Sports.
 * Agregacion Equipo>Jugadores (quedan libres al disolver) y composicion
 * Equipo>HistorialTrofeos; estadisticas de jugadores y premios del equipo.
 */
public class MainEsports {

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 5: E-SPORTS ===\n");

        Equipo equipo = new Equipo("Pampa Esports");

        Jugador j1 = new Jugador("ZeroCool", "Martin Rios");
        Jugador j2 = new Jugador("Lyra", "Paula Vega");
        equipo.ficharJugador(j1);
        equipo.ficharJugador(j2);

        // Estadisticas de jugadores.
        j1.registrarPartida(true);
        j1.registrarPartida(true);
        j1.registrarPartida(false);
        j2.registrarPartida(true);
        j2.registrarPartida(false);

        // Premios del equipo (historial = composicion).
        equipo.getHistorial().registrarTrofeo("Copa Sudamericana", 2025, 50_000);
        equipo.getHistorial().registrarTrofeo("Liga Nacional", 2026, 30_000);

        System.out.println("Equipo: " + equipo.getNombre());
        System.out.println("Jugadores:");
        equipo.getJugadores().forEach(j -> System.out.println("  " + j));
        System.out.println("Trofeos: " + equipo.getHistorial().getTrofeos());
        System.out.printf("Total en premios: $%.0f%n%n", equipo.getHistorial().totalPremiosUsd());

        // Disolucion: jugadores -> agentes libres; historial deja de existir.
        System.out.println(">> El equipo se disuelve...");
        equipo.disolver();
        System.out.println("Equipo disuelto: " + equipo.estaDisuelto());
        System.out.println("Estado de los jugadores (sobreviven como agentes libres):");
        System.out.println("  " + j1);
        System.out.println("  " + j2);
        try {
            equipo.getHistorial();
        } catch (IllegalStateException e) {
            System.out.println("Historial: " + e.getMessage());
        }
    }
}
