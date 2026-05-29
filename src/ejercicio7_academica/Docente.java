package ejercicio7_academica;

import java.util.ArrayList;
import java.util.List;

/**
 * Docente: entidad INDEPENDIENTE.
 *
 * RELACION: ASOCIACION con Materia (muchas a muchas). Puede dictar materias en
 * distintas carreras y facultades; no depende de ninguna.
 */
public class Docente {

    private final String legajo;
    private final String nombre;
    private final int cargaHorariaMaxima;
    private final List<Materia> materiasDictadas = new ArrayList<>();

    public Docente(String legajo, String nombre, int cargaHorariaMaxima) {
        this.legajo = legajo;
        this.nombre = nombre;
        this.cargaHorariaMaxima = cargaHorariaMaxima;
    }

    // Llamado desde Materia.asignarDocente (mismo paquete) para mantener la relacion bidireccional.
    void dictarMateria(Materia materia) {
        if (!materiasDictadas.contains(materia)) {
            materiasDictadas.add(materia);
        }
    }

    public int cargaHorariaAsignada() {
        int total = 0;
        for (Materia m : materiasDictadas) {
            total += m.getCargaHorariaSemanal();
        }
        return total;
    }

    /** Requerimiento: validar que el docente no supere su carga horaria maxima. */
    public boolean cargaHorariaValida() {
        return cargaHorariaAsignada() <= cargaHorariaMaxima;
    }

    public String getNombre() {
        return nombre;
    }

    public String getLegajo() {
        return legajo;
    }

    public int getCargaHorariaMaxima() {
        return cargaHorariaMaxima;
    }

    public List<Materia> getMateriasDictadas() {
        return new ArrayList<>(materiasDictadas);
    }

    @Override
    public String toString() {
        return String.format("%s (legajo %s) - %d/%dh %s",
                nombre, legajo, cargaHorariaAsignada(), cargaHorariaMaxima,
                cargaHorariaValida() ? "OK" : "EXCEDIDO");
    }
}
