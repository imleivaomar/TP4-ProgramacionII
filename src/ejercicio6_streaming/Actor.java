package ejercicio6_streaming;

/**
 * Actor del catalogo.
 *
 * RELACION: ASOCIACION con Episodio (muchos a muchos). Un actor participa en
 * multiples episodios de diferentes series y existe independientemente de ellas.
 */
public class Actor {

    private final String nombre;

    public Actor(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
