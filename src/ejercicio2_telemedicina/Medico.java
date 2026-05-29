package ejercicio2_telemedicina;

/**
 * Medico: entidad INDEPENDIENTE.
 *
 * RELACION: ASOCIACION (temporal) con la Consulta. El medico existe por si
 * mismo y solo se vincula a una consulta puntual; no depende del paciente.
 */
public class Medico {

    private final String matricula;
    private final String nombre;
    private final String especialidad;

    public Medico(String matricula, String nombre, String especialidad) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.especialidad = especialidad;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    @Override
    public String toString() {
        return nombre + " (" + especialidad + ")";
    }
}
