package ejercicio3_logistica;

import java.util.ArrayList;
import java.util.List;

/**
 * Tren Azucarero.
 *
 * RELACIONES:
 *  - COMPOSICION con Locomotora y HojaDeRuta (nacen y mueren con el viaje).
 *  - AGREGACION con VagonCanero (se enganchan/desenganchan y migran a otros trenes).
 */
public class TrenAzucarero {

    private final String identificador;
    private final Locomotora locomotora;       // composicion
    private final HojaDeRuta hojaDeRuta;        // composicion
    private final List<VagonCanero> vagones = new ArrayList<>(); // agregacion
    private boolean viajeCancelado = false;

    public TrenAzucarero(String identificador, Locomotora locomotora,
                         String origen, String destino) {
        this.identificador = identificador;
        this.locomotora = locomotora;
        this.hojaDeRuta = new HojaDeRuta(origen, destino);
    }

    public void engancharVagon(VagonCanero vagon) {
        if (viajeCancelado) {
            throw new IllegalStateException("El viaje fue cancelado.");
        }
        if (!vagones.contains(vagon)) {
            vagones.add(vagon);
        }
    }

    /** Desengancha un vagon para reasignarlo a otro tren (agregacion). */
    public VagonCanero desengancharVagon(VagonCanero vagon) {
        if (!vagones.remove(vagon)) {
            throw new IllegalArgumentException("El vagon no esta enganchado a este tren.");
        }
        return vagon;
    }

    /** Requerimiento: capacidad de carga total calculada dinamicamente. */
    public double capacidadTotalToneladas() {
        double total = 0;
        for (VagonCanero v : vagones) {
            total += v.getCapacidadToneladas();
        }
        return total;
    }

    /** Cancela el viaje: la hoja de ruta pierde validez (composicion). */
    public void cancelarViaje() {
        hojaDeRuta.invalidar();
        viajeCancelado = true;
    }

    public Locomotora getLocomotora() {
        return locomotora;
    }

    public HojaDeRuta getHojaDeRuta() {
        return hojaDeRuta;
    }

    public List<VagonCanero> getVagones() {
        return new ArrayList<>(vagones);
    }

    public String getIdentificador() {
        return identificador;
    }
}
