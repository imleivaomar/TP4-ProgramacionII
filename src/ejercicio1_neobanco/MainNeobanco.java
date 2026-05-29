package ejercicio1_neobanco;

/**
 * Demo del Ejercicio 1 - Neobanco (Fintech).
 * Muestra composicion (Usuario>Billetera>Cuentas), agregacion (Tarjetas que
 * migran), saldo consolidado y transferencias entre cuentas.
 */
public class MainNeobanco {

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 1: NEOBANCO ===\n");

        Usuario ana = new Usuario("30111222", "Ana Pereyra");
        BilleteraGlobal billetera = ana.getBilletera();

        Cuenta cuentaPesos = billetera.abrirCuenta("ARS-Sueldo", Moneda.PESOS, 500_000);
        Cuenta cuentaDolares = billetera.abrirCuenta("USD-Ahorro", Moneda.DOLARES, 300);
        Cuenta cuentaCripto = billetera.abrirCuenta("BTC", Moneda.CRIPTO, 0.005);

        System.out.println("Cuentas de " + ana.getNombre() + ":");
        billetera.getCuentas().forEach(c -> System.out.println("  " + c));
        System.out.printf("Saldo consolidado: $%.2f%n%n", billetera.saldoConsolidadoEnPesos());

        // Transferencia entre cuentas de distinta moneda (con conversion).
        System.out.println(">> Transfiero 100.000 ARS de Sueldo a Ahorro (USD)...");
        billetera.transferir(cuentaPesos, cuentaDolares, 100_000);
        System.out.println("  " + cuentaPesos);
        System.out.println("  " + cuentaDolares);
        System.out.printf("Saldo consolidado: $%.2f%n%n", billetera.saldoConsolidadoEnPesos());

        // Tarjeta que migra a otra billetera (agregacion).
        TarjetaCredito tarjeta = new TarjetaCredito("**** 4321", 2_000_000);
        billetera.vincularTarjeta(tarjeta);
        System.out.println("Tarjetas en billetera de Ana: " + billetera.getTarjetas());

        Usuario luis = new Usuario("28999000", "Luis Gomez");
        System.out.println(">> Ana migra su tarjeta a la billetera de Luis...");
        billetera.migrarTarjeta(tarjeta, luis.getBilletera());
        System.out.println("Tarjetas de Ana: " + billetera.getTarjetas());
        System.out.println("Tarjetas de Luis: " + luis.getBilletera().getTarjetas() + "\n");

        // Baja del usuario: las cuentas (composicion) desaparecen; la tarjeta sobrevive.
        System.out.println(">> Se da de baja a Ana...");
        ana.darDeBaja();
        System.out.println("Billetera de Ana cerrada: " + billetera.estaCerrada());
        System.out.println("Cuentas restantes de Ana: " + billetera.getCuentas().size());
        System.out.println("La tarjeta sigue viva en Luis: " + luis.getBilletera().getTarjetas());
    }
}
