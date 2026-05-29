package ejercicio2_telemedicina;

/**
 * Paciente del hospital digital.
 *
 * RELACION: COMPOSICION con ExpedienteClinico (parte integral). El expediente
 * nace con el paciente y se elimina al darlo de baja.
 */
public class Paciente {

    private final String dni;
    private final String nombre;
    private ExpedienteClinico expediente;
    private boolean activo = true;

    public Paciente(String dni, String nombre) {
        this.dni = dni;
        this.nombre = nombre;
        this.expediente = new ExpedienteClinico("HC-" + dni);
    }

    public ExpedienteClinico getExpediente() {
        if (!activo) {
            throw new IllegalStateException("El paciente fue dado de baja; no tiene expediente.");
        }
        return expediente;
    }

    /** Baja por privacidad: se elimina el expediente y todas sus entradas. */
    public void darDeBaja() {
        this.expediente = null; // se libera la composicion completa
        this.activo = false;
    }

    public boolean estaActivo() {
        return activo;
    }

    public String getDni() {
        return dni;
    }

    public String getNombre() {
        return nombre;
    }
}
