package ejercicio2_telemedicina;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Expediente Clinico.
 *
 * RELACION: COMPOSICION con Paciente (parte integral) y con EntradaMedica.
 * El expediente y sus entradas se crean dentro del paciente y se eliminan
 * cuando el paciente es dado de baja.
 */
public class ExpedienteClinico {

    private final String numeroHistoria;
    private final List<EntradaMedica> entradas = new ArrayList<>();

    // Lo crea el Paciente (mismo paquete).
    ExpedienteClinico(String numeroHistoria) {
        this.numeroHistoria = numeroHistoria;
    }

    public EntradaMedica agregarEntrada(LocalDate fecha, EntradaMedica.Tipo tipo,
                                        String detalle, String medicoResponsable) {
        EntradaMedica entrada = new EntradaMedica(fecha, tipo, detalle, medicoResponsable);
        entradas.add(entrada);
        return entrada;
    }

    /** Reporte de evolucion historica: entradas ordenadas cronologicamente. */
    public String generarReporteEvolucion() {
        StringBuilder sb = new StringBuilder();
        sb.append("--- Evolucion historica (HC ").append(numeroHistoria).append(") ---\n");
        entradas.stream()
                .sorted(Comparator.comparing(EntradaMedica::getFecha))
                .forEach(e -> sb.append("  ").append(e).append('\n'));
        if (entradas.isEmpty()) {
            sb.append("  (sin entradas)\n");
        }
        return sb.toString();
    }

    public String getNumeroHistoria() {
        return numeroHistoria;
    }

    public int cantidadEntradas() {
        return entradas.size();
    }
}
