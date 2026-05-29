package ejercicio3_logistica;

/**
 * Locomotora del tren azucarero.
 *
 * RELACION: COMPOSICION respecto del TrenAzucarero. El tren se compone de una
 * locomotora; se crea junto con el tren.
 */
public class Locomotora {

    private final String patente;
    private final int potenciaHp;

    public Locomotora(String patente, int potenciaHp) {
        this.patente = patente;
        this.potenciaHp = potenciaHp;
    }

    public String getPatente() {
        return patente;
    }

    public int getPotenciaHp() {
        return potenciaHp;
    }

    @Override
    public String toString() {
        return "Locomotora " + patente + " (" + potenciaHp + " HP)";
    }
}
