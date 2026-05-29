package ejercicio7_academica;

/**
 * Carrera de una facultad.
 *
 * RELACIONES:
 *  - COMPOSICION respecto de la Facultad (deja de dictarse si la facultad cierra).
 *  - COMPOSICION con PlanDeEstudios (cada carrera tiene su plan).
 */
public class Carrera {

    private final String nombre;
    private final PlanDeEstudios planDeEstudios;

    // La crea la Facultad (mismo paquete).
    Carrera(String nombre, String anioPlan) {
        this.nombre = nombre;
        this.planDeEstudios = new PlanDeEstudios(anioPlan);
    }

    public PlanDeEstudios getPlanDeEstudios() {
        return planDeEstudios;
    }

    /** Valida la estructura minima de la carrera. */
    public boolean estructuraValida(int minMaterias) {
        return planDeEstudios.getMaterias().size() >= minMaterias;
    }

    public String getNombre() {
        return nombre;
    }
}
