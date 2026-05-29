package ejercicio4_coworking;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Edificio de coworking.
 *
 * RELACION: COMPOSICION con Oficina. Las oficinas se crean dentro del edificio
 * y no pueden existir sin el (mueren si el edificio se da de baja).
 */
public class Edificio {

    private final String nombre;
    private final String ciudad;
    private final List<Oficina> oficinas = new ArrayList<>();

    public Edificio(String nombre, String ciudad) {
        this.nombre = nombre;
        this.ciudad = ciudad;
    }

    /** Crea una oficina DENTRO del edificio (composicion). */
    public Oficina crearOficina(String numero) {
        Oficina oficina = new Oficina(numero);
        oficinas.add(oficina);
        return oficina;
    }

    /** Requerimiento: listar oficinas disponibles del edificio. */
    public List<Oficina> oficinasDisponibles() {
        return oficinas.stream()
                .filter(Oficina::estaDisponible)
                .collect(Collectors.toList());
    }

    /** Da de baja el edificio: destruye todas sus oficinas (composicion). */
    public void demoler() {
        oficinas.clear();
    }

    public List<Oficina> getOficinas() {
        return new ArrayList<>(oficinas);
    }

    public String getNombre() {
        return nombre;
    }

    public String getCiudad() {
        return ciudad;
    }
}
