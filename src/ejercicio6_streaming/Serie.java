package ejercicio6_streaming;

import java.util.ArrayList;
import java.util.List;

/**
 * Serie del catalogo.
 *
 * RELACION: COMPOSICION con Temporada (y, transitivamente, con Episodio).
 * Toda la jerarquia se crea dentro de la serie y muere con ella.
 */
public class Serie {

    private final String titulo;
    private final List<Temporada> temporadas = new ArrayList<>();

    public Serie(String titulo) {
        this.titulo = titulo;
    }

    /** Crea una temporada DENTRO de la serie (composicion). */
    public Temporada agregarTemporada(int numero) {
        Temporada temporada = new Temporada(numero);
        temporadas.add(temporada);
        return temporada;
    }

    /** Requerimiento: duracion total de la serie sumando todos sus episodios. */
    public int duracionTotalMinutos() {
        int total = 0;
        for (Temporada t : temporadas) {
            total += t.duracionTotalMinutos();
        }
        return total;
    }

    public String duracionTotalFormateada() {
        int min = duracionTotalMinutos();
        return (min / 60) + "h " + (min % 60) + "m";
    }

    public String getTitulo() {
        return titulo;
    }

    public List<Temporada> getTemporadas() {
        return new ArrayList<>(temporadas);
    }
}
