package ejercicio6_streaming;

import java.util.ArrayList;
import java.util.List;

/**
 * Temporada.
 *
 * RELACION: COMPOSICION respecto de la Serie y con Episodio. Los episodios se
 * crean dentro de la temporada y mueren con ella.
 */
public class Temporada {

    private final int numero;
    private final List<Episodio> episodios = new ArrayList<>();

    // La crea la Serie (mismo paquete).
    Temporada(int numero) {
        this.numero = numero;
    }

    /** Crea un episodio DENTRO de la temporada (composicion). */
    public Episodio agregarEpisodio(String titulo, int duracionMinutos) {
        Episodio episodio = new Episodio(titulo, duracionMinutos);
        episodios.add(episodio);
        return episodio;
    }

    public int duracionTotalMinutos() {
        int total = 0;
        for (Episodio e : episodios) {
            total += e.getDuracionMinutos();
        }
        return total;
    }

    public int getNumero() {
        return numero;
    }

    public List<Episodio> getEpisodios() {
        return new ArrayList<>(episodios);
    }
}
