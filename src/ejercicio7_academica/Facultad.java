package ejercicio7_academica;

import java.util.ArrayList;
import java.util.List;

/**
 * Facultad.
 *
 * RELACION: COMPOSICION con Carrera. Las carreras se crean dentro de la
 * facultad y dejan de dictarse si la facultad cierra.
 */
public class Facultad {

    private final String nombre;
    private final List<Carrera> carreras = new ArrayList<>();
    private boolean abierta = true;

    public Facultad(String nombre) {
        this.nombre = nombre;
    }

    /** Crea una carrera DENTRO de la facultad (composicion). */
    public Carrera crearCarrera(String nombre, String anioPlan) {
        if (!abierta) {
            throw new IllegalStateException("La facultad esta cerrada.");
        }
        Carrera carrera = new Carrera(nombre, anioPlan);
        carreras.add(carrera);
        return carrera;
    }

    /** Cierre de la facultad: las carreras dejan de dictarse (composicion). */
    public void cerrar() {
        carreras.clear();
        abierta = false;
    }

    public boolean estaAbierta() {
        return abierta;
    }

    public List<Carrera> getCarreras() {
        return new ArrayList<>(carreras);
    }

    public String getNombre() {
        return nombre;
    }
}
