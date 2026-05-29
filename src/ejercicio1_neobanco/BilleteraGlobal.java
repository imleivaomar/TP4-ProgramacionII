package ejercicio1_neobanco;

import java.util.ArrayList;
import java.util.List;

/**
 * Billetera Global del neobanco.
 *
 * RELACIONES:
 *  - COMPOSICION con Cuenta: las cuentas se crean dentro de la billetera y
 *    mueren con ella (al cerrar() se vacian).
 *  - AGREGACION con TarjetaCredito: las tarjetas se vinculan/desvinculan y
 *    pueden migrar a otra billetera; sobreviven al cierre.
 *
 * La billetera, a su vez, es parte (COMPOSICION) de un Usuario.
 */
public class BilleteraGlobal {

    private final String id;
    private final List<Cuenta> cuentas = new ArrayList<>();
    private final List<TarjetaCredito> tarjetas = new ArrayList<>();
    private boolean cerrada = false;

    public BilleteraGlobal(String id) {
        this.id = id;
    }

    private void verificarActiva() {
        if (cerrada) {
            throw new IllegalStateException("La billetera " + id + " esta cerrada.");
        }
    }

    /** Crea una cuenta DENTRO de la billetera (composicion). */
    public Cuenta abrirCuenta(String alias, Moneda moneda, double saldoInicial) {
        verificarActiva();
        Cuenta cuenta = new Cuenta(alias, moneda, saldoInicial);
        cuentas.add(cuenta);
        return cuenta;
    }

    /** Vincula una tarjeta existente (agregacion). */
    public void vincularTarjeta(TarjetaCredito tarjeta) {
        verificarActiva();
        if (!tarjetas.contains(tarjeta)) {
            tarjetas.add(tarjeta);
        }
    }

    /** Migra una tarjeta de esta billetera a otra, sin destruirla. */
    public void migrarTarjeta(TarjetaCredito tarjeta, BilleteraGlobal destino) {
        verificarActiva();
        if (!tarjetas.remove(tarjeta)) {
            throw new IllegalArgumentException("La tarjeta no pertenece a esta billetera.");
        }
        destino.vincularTarjeta(tarjeta);
    }

    /** Transferencia entre cuentas de la billetera, con conversion por cotizacion. */
    public void transferir(Cuenta origen, Cuenta destino, double monto) {
        verificarActiva();
        if (!cuentas.contains(origen) || !cuentas.contains(destino)) {
            throw new IllegalArgumentException("Ambas cuentas deben pertenecer a la billetera.");
        }
        origen.extraer(monto);
        double montoEnPesos = monto * origen.getMoneda().getCotizacionEnPesos();
        double montoDestino = montoEnPesos / destino.getMoneda().getCotizacionEnPesos();
        destino.depositar(montoDestino);
    }

    /** Saldo consolidado de todas las cuentas, expresado en pesos. */
    public double saldoConsolidadoEnPesos() {
        double total = 0;
        for (Cuenta c : cuentas) {
            total += c.getSaldoEnPesos();
        }
        return total;
    }

    /** Cierra la billetera: destruye las cuentas (composicion). Las tarjetas quedan libres. */
    public void cerrar() {
        cuentas.clear();
        tarjetas.clear();
        cerrada = true;
    }

    public String getId() {
        return id;
    }

    public boolean estaCerrada() {
        return cerrada;
    }

    public List<Cuenta> getCuentas() {
        return new ArrayList<>(cuentas);
    }

    public List<TarjetaCredito> getTarjetas() {
        return new ArrayList<>(tarjetas);
    }
}
