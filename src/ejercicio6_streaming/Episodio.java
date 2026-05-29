package ejercicio6_streaming;

import java.util.ArrayList;
import java.util.List;

/**
 * Episodio.
 *
 * RELACIONES:
 *  - COMPOSICION respecto de la Temporada (no tiene sentido fuera de ella).
 *  - ASOCIACION con Actor (un episodio referencia a varios actores).
 */
public class Episodio {

    private final String titulo;
    private final int duracionMinutos;
    private final List<Actor> actores = new ArrayList<>(); // asociacion

    // Lo crea la Temporada (mismo paquete).
    Episodio(String titulo, int duracionMinutos) {
        if (duracionMinutos <= 0) {
            throw new IllegalArgumentException("La duracion debe ser positiva.");
        }
        this.titulo = titulo;
        this.duracionMinutos = duracionMinutos;
    }

    public void agregarActor(Actor actor) {
        if (!actores.contains(actor)) {
            actores.add(actor);
        }
    }

    public int getDuracionMinutos() {
        return duracionMinutos;
    }

    public String getTitulo() {
        return titulo;
    }

    public List<Actor> getActores() {
        return new ArrayList<>(actores);
    }

    @Override
    public String toString() {
        return "\"" + titulo + "\" (" + duracionMinutos + " min)";
    }
}
