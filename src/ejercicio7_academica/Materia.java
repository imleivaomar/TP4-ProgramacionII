package ejercicio7_academica;

/**
 * Materia con su carga horaria.
 *
 * RELACIONES:
 *  - COMPOSICION respecto del PlanDeEstudios (se crea dentro del plan).
 *  - ASOCIACION con Docente (un docente puede dictarla; el docente es externo).
 */
public class Materia {

    private final String nombre;
    private final int cargaHorariaSemanal;
    private Docente docente; // asociacion (puede no estar asignado todavia)

    // La crea el PlanDeEstudios (mismo paquete).
    Materia(String nombre, int cargaHorariaSemanal) {
        if (cargaHorariaSemanal <= 0) {
            throw new IllegalArgumentException("La carga horaria debe ser positiva.");
        }
        this.nombre = nombre;
        this.cargaHorariaSemanal = cargaHorariaSemanal;
    }

    /** Asigna un docente (asociacion bidireccional). */
    public void asignarDocente(Docente docente) {
        this.docente = docente;
        docente.dictarMateria(this);
    }

    public int getCargaHorariaSemanal() {
        return cargaHorariaSemanal;
    }

    public String getNombre() {
        return nombre;
    }

    public Docente getDocente() {
        return docente;
    }

    @Override
    public String toString() {
        return nombre + " (" + cargaHorariaSemanal + "h"
                + (docente != null ? ", " + docente.getNombre() : ", sin docente") + ")";
    }
}
