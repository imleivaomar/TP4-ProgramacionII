package ejercicio1_neobanco;

/**
 * Tarjeta de credito asociada a una billetera.
 *
 * RELACION: AGREGACION respecto de BilleteraGlobal.
 * La tarjeta es una entidad independiente: se crea por fuera y puede MIGRAR a
 * otra billetera si el usuario lo solicita. No se destruye al cerrar la billetera.
 */
public class TarjetaCredito {

    private final String numeroEnmascarado;
    private final double limiteCredito;

    public TarjetaCredito(String numeroEnmascarado, double limiteCredito) {
        if (limiteCredito < 0) {
            throw new IllegalArgumentException("El limite de credito no puede ser negativo.");
        }
        this.numeroEnmascarado = numeroEnmascarado;
        this.limiteCredito = limiteCredito;
    }

    public String getNumeroEnmascarado() {
        return numeroEnmascarado;
    }

    public double getLimiteCredito() {
        return limiteCredito;
    }

    @Override
    public String toString() {
        return String.format("Tarjeta %s (limite $%.2f)", numeroEnmascarado, limiteCredito);
    }
}
