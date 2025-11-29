package com.proyecto.controlador;

import com.proyecto.modelo.AccionSostenible;
import com.proyecto.modelo.RegistroSostenibilidad;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

/**
 * Controlador para operar sobre registros de acciones sostenibles:
 * crear, agregar, actualizar, eliminar y listar acciones.
 *
 * Maneja un registro "actual" (registro) y además una lista de
 * registros por fecha.
 */
public class ControladorAccionSostenible {

    // Registro "activo" (por ejemplo, el del día que maneja la vista)
    private final RegistroSostenibilidad registro;
    // Todos los registros (incluye el "registro" actual)
    private final List<RegistroSostenibilidad> registros = new ArrayList<>();

    // ----------------------------
    // Constructores
    // ----------------------------

    /** Controla el registro de hoy. */
    public ControladorAccionSostenible() {
        this(new RegistroSostenibilidad(LocalDate.now()));
    }

    /** Controla el registro de una fecha específica. */
    public ControladorAccionSostenible(LocalDate fecha) {
        this(new RegistroSostenibilidad(Objects.requireNonNull(fecha)));
    }

    /** Usa un registro existente (por ejemplo, inyectado desde otro módulo). */
    public ControladorAccionSostenible(RegistroSostenibilidad registro) {
        this.registro = Objects.requireNonNull(registro, "registro no puede ser null");
        // agregamos el registro "principal" a la lista de registros
        this.registros.add(this.registro);
    }

    // ----------------------------
    // Accesores
    // ----------------------------

    public RegistroSostenibilidad getRegistro() {
        return registro;
    }

    /** Devuelve todos los registros creados (por distintas fechas). */
    public List<RegistroSostenibilidad> getRegistros() {
        return registros;
    }

    public List<AccionSostenible> listarAcciones() {
        return registro.getAccionesRealizadas();
    }

    public int getPuntosAcumulados() {
        return registro.getPuntosAcumulados();
    }

    public Optional<AccionSostenible> buscarPorId(int id) {
        return registro.buscarAccionPorId(id);
    }

    public Optional<AccionSostenible> buscarPorDescripcion(String descripcion) {
        return registro.buscarAccionPorDescripcion(descripcion);
    }

    // ----------------------------
    // Operaciones CRUD
    // ----------------------------

    /** Crea una acción y la agrega al registro ACTUAL. Devuelve la acción creada. */
    public AccionSostenible crearYAgregarAccion(int id, String descripcion, int puntos) {
        AccionSostenible accion = new AccionSostenible(id, descripcion, puntos);
        registro.agregarAccion(accion);
        return accion;
    }

    /** Agrega una acción ya creada al registro ACTUAL. */
    public void agregarAccion(AccionSostenible accion) {
        registro.agregarAccion(accion);
    }

    /** Elimina la primera coincidencia por id en el registro ACTUAL. */
    public boolean eliminarAccionPorId(int id) {
        return registro.eliminarAccionPorId(id);
    }

    /**
     * Actualiza la descripción de una acción por id en el registro ACTUAL.
     * @return true si se actualizó; false si no se encontró.
     */
    public boolean actualizarDescripcion(int id, String nuevaDescripcion) {
        Optional<AccionSostenible> opt = registro.buscarAccionPorId(id);
        if (opt.isPresent()) {
            opt.get().setDescripcion(nuevaDescripcion);
            return true;
        }
        return false;
    }

    /**
     * Actualiza los puntos de una acción por id en el registro ACTUAL.
     * @return true si se actualizó; false si no se encontró.
     */
    public boolean actualizarPuntos(int id, int nuevosPuntos) {
        Optional<AccionSostenible> opt = registro.buscarAccionPorId(id);
        if (opt.isPresent()) {
            AccionSostenible a = opt.get();
            int idAccion = a.getId();
            // Eliminar del registro (resta puntos)
            registro.eliminarAccionPorId(idAccion);
            // Actualizar y volver a agregar
            a.setPuntos(nuevosPuntos);
            registro.agregarAccion(a);
            return true;
        }
        return false;
    }

    /** Borra todas las acciones del registro ACTUAL (puntos quedan en 0). */
    public void limpiarRegistro() {
        registro.limpiarAcciones();
    }

    // ----------------------------
    // NUEVO: registro por FECHA (como registrarIngesta)
    // ----------------------------

    /**
     * Registra una acción sostenible para una fecha dada.
     * Si ya existe un RegistroSostenibilidad para esa fecha, lo reutiliza;
     * si no, crea uno nuevo y lo agrega a la lista.
     */
    public void registrarAccionSostenible(LocalDate fecha, int id, String descripcion, int puntos) {
        RegistroSostenibilidad regFecha = obtenerOcrearRegistro(fecha);
        AccionSostenible accion = new AccionSostenible(id, descripcion, puntos);
        regFecha.agregarAccion(accion);
    }

    /** Busca en la lista un RegistroSostenibilidad por fecha o lo crea si no existe. */
    private RegistroSostenibilidad obtenerOcrearRegistro(LocalDate fecha) {
        for (RegistroSostenibilidad r : registros) {
            if (r.getFecha().equals(fecha)) {
                return r;
            }
        }
        RegistroSostenibilidad nuevo = new RegistroSostenibilidad(fecha);
        registros.add(nuevo);
        return nuevo;
    }

    // ----------------------------
    // Resúmenes
    // ----------------------------

    /** Devuelve un resumen de este registro (fecha, #acciones y puntos). */
    public String resumenDelDia() {
        return registro.generarResumen();
    }
}
