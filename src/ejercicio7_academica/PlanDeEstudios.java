package ejercicio7_academica;

import java.util.ArrayList;
import java.util.List;

/**
 * Plan de estudios de una carrera.
 *
 * RELACION: COMPOSICION respecto de la Carrera y con Materia. Las materias se
 * crean dentro del plan y mueren con la carrera.
 */
public class PlanDeEstudios {

    private final String anioVigencia;
    private final List<Materia> materias = new ArrayList<>();

    // Lo crea la Carrera (mismo paquete).
    PlanDeEstudios(String anioVigencia) {
        this.anioVigencia = anioVigencia;
    }

    /** Crea una materia DENTRO del plan (composicion). */
    public Materia agregarMateria(String nombre, int cargaHorariaSemanal) {
        Materia materia = new Materia(nombre, cargaHorariaSemanal);
        materias.add(materia);
        return materia;
    }

    public int cargaHorariaTotal() {
        int total = 0;
        for (Materia m : materias) {
            total += m.getCargaHorariaSemanal();
        }
        return total;
    }

    public List<Materia> getMaterias() {
        return new ArrayList<>(materias);
    }

    public String getAnioVigencia() {
        return anioVigencia;
    }
}
