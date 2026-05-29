package ejercicio7_academica;

/**
 * Demo del Ejercicio 7 - Planificacion academica.
 * Composicion Facultad>Carrera>PlanDeEstudios>Materia; asociacion Docente<->Materia
 * (un docente dicta en varias carreras/facultades); validacion de carga horaria.
 */
public class MainAcademica {

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 7: PLANIFICACION ACADEMICA ===\n");

        Facultad ingenieria = new Facultad("Facultad de Ingenieria");
        Carrera informatica = ingenieria.crearCarrera("Ingenieria Informatica", "2026");
        Carrera civil = ingenieria.crearCarrera("Ingenieria Civil", "2026");

        Materia prog2 = informatica.getPlanDeEstudios().agregarMateria("Programacion II", 6);
        Materia bd = informatica.getPlanDeEstudios().agregarMateria("Bases de Datos", 4);
        Materia mate = civil.getPlanDeEstudios().agregarMateria("Analisis Matematico", 8);

        // Un docente dicta en distintas carreras (asociacion muchas-a-muchas).
        Docente docente = new Docente("D-500", "Ing. Tulio Ruesjas", 12);
        prog2.asignarDocente(docente);
        bd.asignarDocente(docente);

        Docente docente2 = new Docente("D-700", "Ing. Marta Lopez", 6);
        mate.asignarDocente(docente2); // 8h > 6h -> excede

        System.out.println("Facultad: " + ingenieria.getNombre());
        for (Carrera c : ingenieria.getCarreras()) {
            System.out.println("  Carrera: " + c.getNombre()
                    + " (plan " + c.getPlanDeEstudios().getAnioVigencia()
                    + ", " + c.getPlanDeEstudios().cargaHorariaTotal() + "h totales)");
            c.getPlanDeEstudios().getMaterias().forEach(m -> System.out.println("    " + m));
            System.out.println("    Estructura valida (>=1 materia): " + c.estructuraValida(1));
        }

        // Requerimiento: validar carga horaria de los docentes.
        System.out.println("\nValidacion de carga horaria docente:");
        System.out.println("  " + docente);
        System.out.println("  " + docente2 + "  <- supera su maximo");

        // Cierre de la facultad: las carreras (composicion) dejan de dictarse.
        System.out.println("\n>> Cierra la facultad...");
        ingenieria.cerrar();
        System.out.println("Facultad abierta: " + ingenieria.estaAbierta());
        System.out.println("Carreras vigentes: " + ingenieria.getCarreras().size());
        System.out.println("Los docentes siguen existiendo: " + docente.getNombre()
                + " / " + docente2.getNombre());
    }
}
