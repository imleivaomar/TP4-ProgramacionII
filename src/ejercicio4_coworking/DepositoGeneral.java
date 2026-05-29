package ejercicio4_coworking;

import java.util.ArrayList;
import java.util.List;

/**
 * Deposito general donde se guardan los muebles retirados de las oficinas.
 *
 * RELACION: AGREGACION con Mueble. Almacena muebles que sobreviven a la
 * remodelacion de las oficinas para ser reutilizados.
 */
public class DepositoGeneral {

    private final List<Mueble> muebles = new ArrayList<>();

    public void guardar(Mueble mueble) {
        muebles.add(mueble);
    }

    public Mueble retirar(Mueble mueble) {
        if (!muebles.remove(mueble)) {
            throw new IllegalArgumentException("El mueble no esta en el deposito.");
        }
        return mueble;
    }

    public List<Mueble> getMuebles() {
        return new ArrayList<>(muebles);
    }
}
