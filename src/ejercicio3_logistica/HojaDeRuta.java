package ejercicio3_logistica;

/**
 * Hoja de Ruta del viaje.
 *
 * RELACION: COMPOSICION respecto del TrenAzucarero. Es unica para cada viaje;
 * si el viaje se cancela, pierde validez tecnica (se invalida con el tren).
 */
public class HojaDeRuta {

    private final String origen;
    private final String destino;
    private boolean valida = true;

    // La crea el tren (mismo paquete).
    HojaDeRuta(String origen, String destino) {
        this.origen = origen;
        this.destino = destino;
    }

    void invalidar() {
        this.valida = false;
    }

    public boolean esValida() {
        return valida;
    }

    public String getOrigen() {
        return origen;
    }

    public String getDestino() {
        return destino;
    }

    @Override
    public String toString() {
        return "HojaDeRuta " + origen + " -> " + destino + (valida ? " [VALIDA]" : " [INVALIDA]");
    }
}
