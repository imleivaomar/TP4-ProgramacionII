package ejercicio1_neobanco;

/**
 * Tipos de moneda soportados por el neobanco.
 * Cada moneda guarda su cotizacion de referencia en pesos para poder
 * consolidar saldos y realizar transferencias entre cuentas de distinta divisa.
 */
public enum Moneda {
    PESOS(1.0),
    DOLARES(1000.0),
    CRIPTO(65_000_000.0);

    private final double cotizacionEnPesos;

    Moneda(double cotizacionEnPesos) {
        this.cotizacionEnPesos = cotizacionEnPesos;
    }

    public double getCotizacionEnPesos() {
        return cotizacionEnPesos;
    }
}
