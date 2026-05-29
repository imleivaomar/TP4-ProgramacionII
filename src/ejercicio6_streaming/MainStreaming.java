package ejercicio6_streaming;

/**
 * Demo del Ejercicio 6 - Streaming.
 * Composicion anidada Serie>Temporada>Episodio; asociacion Episodio<->Actor;
 * calculo de la duracion total de la serie.
 */
public class MainStreaming {

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 6: STREAMING ===\n");

        Serie serie = new Serie("Cronicas del Norte");

        Temporada t1 = serie.agregarTemporada(1);
        Episodio e1 = t1.agregarEpisodio("El comienzo", 48);
        Episodio e2 = t1.agregarEpisodio("La travesia", 52);

        Temporada t2 = serie.agregarTemporada(2);
        Episodio e3 = t2.agregarEpisodio("Regreso", 45);

        // Actores asociados a episodios (un actor puede estar en varios y en otras series).
        Actor actor1 = new Actor("Lucia Fernandez");
        Actor actor2 = new Actor("Diego Morales");
        e1.agregarActor(actor1);
        e1.agregarActor(actor2);
        e2.agregarActor(actor1);
        e3.agregarActor(actor2);

        System.out.println("Serie: " + serie.getTitulo());
        for (Temporada t : serie.getTemporadas()) {
            System.out.println("  Temporada " + t.getNumero()
                    + " (" + t.duracionTotalMinutos() + " min):");
            for (Episodio e : t.getEpisodios()) {
                System.out.println("    " + e + " - actores: " + e.getActores());
            }
        }

        // Requerimiento: duracion total de la serie.
        System.out.println("\nDuracion total de la serie: "
                + serie.duracionTotalMinutos() + " min = " + serie.duracionTotalFormateada());
    }
}
