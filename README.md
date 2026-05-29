# TP4 - Programación II: Asociación, Agregación y Composición

**Facultad de Ingeniería – Ingeniería Informática – UNSTA**
Profesor: Ing. Tulio Ruesjas Martín — Entrega: 01/06/2026

## Cómo compilar y ejecutar

Requiere JDK 8 o superior (probado con JDK 25).

```bash
# Compilar todo el proyecto
javac -d out $(find src -name "*.java")     # Linux/Mac/Git Bash
# En PowerShell:
# javac -d out (Get-ChildItem -Recurse src -Filter *.java).FullName

# Ejecutar cada ejercicio
java -cp out ejercicio1_neobanco.MainNeobanco
java -cp out ejercicio2_telemedicina.MainTelemedicina
java -cp out ejercicio3_logistica.MainLogistica
java -cp out ejercicio4_coworking.MainCoworking
java -cp out ejercicio5_esports.MainEsports
java -cp out ejercicio6_streaming.MainStreaming
java -cp out ejercicio7_academica.MainAcademica
```

## Criterio de modelado aplicado

| Relación | Significado | Cómo se implementó en el código |
|----------|-------------|---------------------------------|
| **Composición** | La parte NO puede existir sin el todo; se destruye con él. | La parte se crea **dentro** del contenedor (constructor con visibilidad de paquete) y se libera (`clear()` / `null`) al cerrar/dar de baja el todo. |
| **Agregación** | La parte existe de forma independiente y puede reasignarse. | La parte se crea **afuera** y se pasa por parámetro; al destruir el contenedor, sobrevive. |
| **Asociación** | Vínculo entre entidades independientes (a menudo temporal o N:M). | Referencia mutua sin control del ciclo de vida (p. ej. Medico–Consulta, Actor–Episodio, Docente–Materia). |

Se respetó **encapsulamiento** (atributos privados, getters que devuelven copias defensivas de las colecciones) y **responsabilidad única** (cada clase gestiona su propio estado y validaciones).

## Resumen por ejercicio

1. **Neobanco** — `Usuario` *compone* `BilleteraGlobal`, que *compone* `Cuenta` (mueren al cerrar) y *agrega* `TarjetaCredito` (migra a otra billetera). Saldo consolidado en pesos vía cotización y transferencias con conversión de moneda.
2. **Telemedicina** — `Paciente` *compone* `ExpedienteClinico` y sus `EntradaMedica` (se borran por privacidad en la baja). `Medico` es independiente y se *asocia* temporalmente vía `Consulta`. Reporte de evolución ordenado por fecha.
3. **Logística** — `TrenAzucarero` *compone* `Locomotora` y `HojaDeRuta` (se invalida al cancelar el viaje) y *agrega* `VagonCanero` (se desengancha y migra). Capacidad total dinámica.
4. **Coworking** — `Edificio` *compone* `Oficina`; la oficina *agrega* `Mueble`, que al remodelar pasa al `DepositoGeneral` (sobrevive). Listado de oficinas disponibles.
5. **E-Sports** — `Equipo` *agrega* `Jugador` (quedan agentes libres al disolverse) y *compone* `HistorialTrofeos` (deja de existir). Estadísticas (win rate) y total de premios.
6. **Streaming** — Composición anidada `Serie` → `Temporada` → `Episodio`; `Actor` *asociado* N:M a episodios de distintas series. Duración total de la serie.
7. **Académica** — `Facultad` *compone* `Carrera` → `PlanDeEstudios` → `Materia`. `Docente` *asociado* N:M a materias de distintas carreras/facultades. Validación de carga horaria docente y estructura de carrera.

## Problemas encontrados y solución

- **Distinguir composición de agregación en la práctica:** se resolvió con la regla "¿quién crea el objeto?". En composición, el constructor de la parte es *package-private* y solo el contenedor lo invoca; en agregación, el objeto se construye públicamente afuera y se inyecta.
- **Demostrar el ciclo de vida:** cada `Main` ejecuta explícitamente el cierre/baja del contenedor y verifica que las partes compuestas desaparecen mientras las agregadas/asociadas siguen vivas.
- **Transferencias entre monedas (Ej. 1):** se introdujo una cotización de referencia en pesos en el `enum Moneda` para convertir montos sin romper el saldo consolidado.
- **Fugas de encapsulamiento:** los getters de colecciones devuelven `new ArrayList<>(...)` para impedir que el exterior modifique el estado interno.
