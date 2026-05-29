package ejercicio4_coworking;

/**
 * Demo del Ejercicio 4 - Coworking.
 * Composicion Edificio>Oficinas; agregacion Oficina>Muebles que migran al
 * deposito general; listado de oficinas disponibles.
 */
public class MainCoworking {

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 4: COWORKING ===\n");

        Edificio torre = new Edificio("Torre Norte", "Buenos Aires");
        Oficina of101 = torre.crearOficina("101");
        Oficina of102 = torre.crearOficina("102");
        Oficina of103 = torre.crearOficina("103");

        of101.asignarMueble(new Mueble("ESC-1", "Escritorio en L"));
        of101.asignarMueble(new Mueble("SIL-1", "Silla ergonomica"));
        of102.asignarMueble(new Mueble("ESC-2", "Escritorio simple"));

        of102.ocupar(); // queda no disponible

        System.out.println("Edificio: " + torre.getNombre() + " (" + torre.getCiudad() + ")");
        System.out.println("Oficinas disponibles:");
        torre.oficinasDisponibles().forEach(o -> System.out.println("  " + o));
        System.out.println();

        // Remodelacion: los muebles de la 101 van al deposito general (sobreviven).
        DepositoGeneral deposito = new DepositoGeneral();
        System.out.println(">> Se remodela la oficina 101; sus muebles van al deposito...");
        of101.remodelar(deposito);
        System.out.println("Inventario 101: " + of101.getInventario());
        System.out.println("Deposito general: " + deposito.getMuebles());
        System.out.println();

        // Reutilizacion: un mueble del deposito se asigna a la oficina 103.
        Mueble reutilizado = deposito.retirar(deposito.getMuebles().get(0));
        of103.asignarMueble(reutilizado);
        System.out.println("Oficina 103 tras reutilizar mobiliario: " + of103);
        System.out.println();

        // Demolicion del edificio: las oficinas (composicion) desaparecen.
        System.out.println(">> Se demuele la Torre Norte...");
        torre.demoler();
        System.out.println("Oficinas restantes: " + torre.getOficinas().size());
        System.out.println("El mobiliario en deposito sigue intacto: " + deposito.getMuebles());
    }
}
