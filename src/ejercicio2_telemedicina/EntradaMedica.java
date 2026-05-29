package ejercicio2_telemedicina;

import java.time.LocalDate;

/**
 * Entrada del expediente clinico (diagnostico, receta, etc.).
 *
 * RELACION: COMPOSICION respecto de ExpedienteClinico.
 * Se crea dentro del expediente y desaparece con el (privacidad).
 */
public class EntradaMedica {

    public enum Tipo { DIAGNOSTICO, RECETA, ESTUDIO }

    private final LocalDate fecha;
    private final Tipo tipo;
    private final String detalle;
    private final String medicoResponsable;

    // Visibilidad de paquete: la crea el ExpedienteClinico.
    EntradaMedica(LocalDate fecha, Tipo tipo, String detalle, String medicoResponsable) {
        this.fecha = fecha;
        this.tipo = tipo;
        this.detalle = detalle;
        this.medicoResponsable = medicoResponsable;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public String getDetalle() {
        return detalle;
    }

    public String getMedicoResponsable() {
        return medicoResponsable;
    }

    @Override
    public String toString() {
        return String.format("[%s] %-11s - %s (Dr/a. %s)", fecha, tipo, detalle, medicoResponsable);
    }
}
