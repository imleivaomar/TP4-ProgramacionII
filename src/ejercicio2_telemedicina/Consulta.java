package ejercicio2_telemedicina;

import java.time.LocalDate;

/**
 * Consulta remota: vincula temporalmente un Paciente con un Medico.
 *
 * RELACIONES (ASOCIACION): la consulta conoce al paciente y al medico, pero no
 * es duenia de su ciclo de vida. Al registrarse, agrega entradas al expediente
 * (que SI es composicion del paciente).
 */
public class Consulta {

    private final LocalDate fecha;
    private final Paciente paciente;
    private final Medico medico;

    public Consulta(LocalDate fecha, Paciente paciente, Medico medico) {
        this.fecha = fecha;
        this.paciente = paciente;
        this.medico = medico;
    }

    /** Registra una entrada en el expediente del paciente como resultado de la consulta. */
    public EntradaMedica registrarEntrada(EntradaMedica.Tipo tipo, String detalle) {
        return paciente.getExpediente()
                .agregarEntrada(fecha, tipo, detalle, medico.getNombre());
    }

    public Medico getMedico() {
        return medico;
    }

    public Paciente getPaciente() {
        return paciente;
    }

    public LocalDate getFecha() {
        return fecha;
    }
}
