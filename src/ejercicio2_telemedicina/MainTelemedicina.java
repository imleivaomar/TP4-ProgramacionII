package ejercicio2_telemedicina;

import java.time.LocalDate;

/**
 * Demo del Ejercicio 2 - Telemedicina.
 * Composicion Paciente>Expediente>Entradas; asociacion temporal con Medicos;
 * reporte de evolucion historica y baja por privacidad.
 */
public class MainTelemedicina {

    public static void main(String[] args) {
        System.out.println("=== EJERCICIO 2: TELEMEDICINA ===\n");

        Paciente paciente = new Paciente("27888111", "Carla Suarez");

        // Medicos independientes (asociacion).
        Medico clinico = new Medico("MP-101", "Roberto Diaz", "Clinica Medica");
        Medico cardiologo = new Medico("MP-205", "Sofia Luna", "Cardiologia");

        // Cada consulta vincula temporalmente paciente + medico y deja entradas.
        Consulta c1 = new Consulta(LocalDate.of(2026, 3, 10), paciente, clinico);
        c1.registrarEntrada(EntradaMedica.Tipo.DIAGNOSTICO, "Hipertension leve");
        c1.registrarEntrada(EntradaMedica.Tipo.RECETA, "Enalapril 10mg");

        Consulta c2 = new Consulta(LocalDate.of(2026, 1, 22), paciente, cardiologo);
        c2.registrarEntrada(EntradaMedica.Tipo.ESTUDIO, "Electrocardiograma normal");

        // Requerimiento: reporte de evolucion historica (ordenado por fecha).
        System.out.print(paciente.getExpediente().generarReporteEvolucion());
        System.out.println("Total de entradas: " + paciente.getExpediente().cantidadEntradas() + "\n");

        // Baja por privacidad: expediente y entradas se eliminan; los medicos siguen existiendo.
        System.out.println(">> Se da de baja al paciente por privacidad...");
        paciente.darDeBaja();
        System.out.println("Paciente activo: " + paciente.estaActivo());
        System.out.println("Los medicos siguen disponibles: " + clinico + " / " + cardiologo);
        try {
            paciente.getExpediente();
        } catch (IllegalStateException e) {
            System.out.println("Acceso al expediente: " + e.getMessage());
        }
    }
}
