package ejercicio4_coworking;

/**
 * Mueble del inventario (escritorio, silla ergonomica, etc.).
 *
 * RELACION: AGREGACION respecto de la Oficina. El mueble existe de forma
 * independiente: al remodelar se quita de la oficina y pasa al deposito general
 * para reutilizarse en otra parte.
 */
public class Mueble {

    private final String codigo;
    private final String descripcion;

    public Mueble(String codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    @Override
    public String toString() {
        return codigo + " - " + descripcion;
    }
}
