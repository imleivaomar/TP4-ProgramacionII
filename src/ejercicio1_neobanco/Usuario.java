package ejercicio1_neobanco;

/**
 * Usuario titular de una billetera.
 *
 * RELACION: COMPOSICION con BilleteraGlobal.
 * La billetera pertenece a un unico usuario y no puede existir sin el: se crea
 * dentro del usuario y se cierra cuando el usuario se da de baja.
 */
public class Usuario {

    private final String dni;
    private final String nombre;
    private final BilleteraGlobal billetera;

    public Usuario(String dni, String nombre) {
        this.dni = dni;
        this.nombre = nombre;
        // La billetera nace junto con el usuario (dependencia existencial).
        this.billetera = new BilleteraGlobal("BW-" + dni);
    }

    public BilleteraGlobal getBilletera() {
        return billetera;
    }

    /** Baja del usuario: arrastra el cierre de su billetera. */
    public void darDeBaja() {
        billetera.cerrar();
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }
}
