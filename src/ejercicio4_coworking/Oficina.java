package ejercicio4_coworking;

import java.util.ArrayList;
import java.util.List;

/**
 * Oficina dentro de un edificio.
 *
 * RELACIONES:
 *  - COMPOSICION respecto del Edificio (no puede existir sin el).
 *  - AGREGACION con Mueble: el inventario de mobiliario puede vaciarse hacia
 *    el deposito general durante una remodelacion.
 */
public class Oficina {

    private final String numero;
    private boolean disponible = true;
    private final List<Mueble> inventario = new ArrayList<>(); // agregacion

    // La crea el Edificio (mismo paquete).
    Oficina(String numero) {
        this.numero = numero;
    }

    public void asignarMueble(Mueble mueble) {
        inventario.add(mueble);
    }

    /** Remodelacion: se quitan todos los muebles y se mandan al deposito (no se destruyen). */
    public void remodelar(DepositoGeneral deposito) {
        for (Mueble m : inventario) {
            deposito.guardar(m);
        }
        inventario.clear();
    }

    public void ocupar() {
        this.disponible = false;
    }

    public void liberar() {
        this.disponible = true;
    }

    public boolean estaDisponible() {
        return disponible;
    }

    public String getNumero() {
        return numero;
    }

    public List<Mueble> getInventario() {
        return new ArrayList<>(inventario);
    }

    @Override
    public String toString() {
        return "Oficina " + numero + (disponible ? " [DISPONIBLE]" : " [OCUPADA]")
                + " - mobiliario: " + inventario;
    }
}
