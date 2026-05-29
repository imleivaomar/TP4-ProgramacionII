package ejercicio3_logistica;

/**
 * Demo del Ejercicio 3 - Logistica de azucar.
 * Composicion (Locomotora, HojaDeRuta), agregacion (Vagones que migran) y
 * calculo dinamico de capacidad total.
 */
public class MainLogistica {

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 3: LOGISTICA DE AZUCAR ===\n");

        Locomotora loco = new Locomotora("LOC-77", 4000);
        TrenAzucarero tren1 = new TrenAzucarero("TREN-A", loco, "Ingenio La Trinidad", "Puerto Rosario");

        VagonCanero v1 = new VagonCanero("VG-01", 50);
        VagonCanero v2 = new VagonCanero("VG-02", 60);
        VagonCanero v3 = new VagonCanero("VG-03", 55);
        tren1.engancharVagon(v1);
        tren1.engancharVagon(v2);
        tren1.engancharVagon(v3);

        System.out.println(tren1.getLocomotora());
        System.out.println(tren1.getHojaDeRuta());
        System.out.println("Vagones: " + tren1.getVagones());
        System.out.printf("Capacidad total: %.1f t%n%n", tren1.capacidadTotalToneladas());

        // Un vagon se desengancha y migra a otro tren (agregacion).
        System.out.println(">> Se desengancha VG-03 y se reasigna a TREN-B...");
        VagonCanero migrado = tren1.desengancharVagon(v3);
        TrenAzucarero tren2 = new TrenAzucarero("TREN-B",
                new Locomotora("LOC-90", 3500), "Ingenio Concepcion", "Puerto Rosario");
        tren2.engancharVagon(migrado);

        System.out.printf("Capacidad TREN-A: %.1f t%n", tren1.capacidadTotalToneladas());
        System.out.printf("Capacidad TREN-B: %.1f t%n%n", tren2.capacidadTotalToneladas());

        // Cancelacion del viaje: la hoja de ruta (composicion) se invalida.
        System.out.println(">> Se cancela el viaje de TREN-A...");
        tren1.cancelarViaje();
        System.out.println(tren1.getHojaDeRuta());
        System.out.println("El vagon migrado sigue valido en TREN-B: " + tren2.getVagones());
    }
}
