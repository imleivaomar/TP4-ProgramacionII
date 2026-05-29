package ejercicio1_neobanco;

/**
 * Cuenta de la billetera (en pesos, dolares o cripto).
 *
 * RELACION: COMPOSICION respecto de BilleteraGlobal.
 * La cuenta es creada por la billetera y no se expone su constructor fuera del
 * paquete: su ciclo de vida esta atado a la billetera (si la billetera se
 * cierra, las cuentas desaparecen).
 */
public class Cuenta {

    private final String alias;
    private final Moneda moneda;
    private double saldo;

    // Visibilidad de paquete: solo la billetera (mismo paquete) puede crear cuentas.
    Cuenta(String alias, Moneda moneda, double saldoInicial) {
        if (saldoInicial < 0) {
            throw new IllegalArgumentException("El saldo inicial no puede ser negativo.");
        }
        this.alias = alias;
        this.moneda = moneda;
        this.saldo = saldoInicial;
    }

    public void depositar(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a depositar debe ser positivo.");
        }
        saldo += monto;
    }

    public void extraer(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto a extraer debe ser positivo.");
        }
        if (monto > saldo) {
            throw new IllegalStateException("Saldo insuficiente en la cuenta " + alias + ".");
        }
        saldo -= monto;
    }

    /** Saldo convertido a pesos segun la cotizacion de la moneda. */
    public double getSaldoEnPesos() {
        return saldo * moneda.getCotizacionEnPesos();
    }

    public String getAlias() {
        return alias;
    }

    public Moneda getMoneda() {
        return moneda;
    }

    public double getSaldo() {
        return saldo;
    }

    @Override
    public String toString() {
        return String.format("Cuenta[%s] %s %.2f (= $%.2f)",
                alias, moneda, saldo, getSaldoEnPesos());
    }
}
