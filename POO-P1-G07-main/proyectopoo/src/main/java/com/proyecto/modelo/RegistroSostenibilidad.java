package com.proyecto.modelo;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class RegistroSostenibilidad {

    private final LocalDate fecha;
    private final List<AccionSostenible> accionesRealizadas;
    private int puntosAcumulados;

    // ----------------------------
    // Constructores
    // ----------------------------

    /** Crea un registro para hoy (LocalDate.now()). */
    public RegistroSostenibilidad() {
        this(LocalDate.now());
    }

    public RegistroSostenibilidad(LocalDate fecha) {
        this.fecha = Objects.requireNonNull(fecha, "fecha no puede ser null");
        this.accionesRealizadas = new ArrayList<>();
        this.puntosAcumulados = 0;
    }

    // ----------------------------
    // Getters básicos
    // ----------------------------

    public LocalDate getFecha() {
        return fecha;
    }

    public List<AccionSostenible> getAccionesRealizadas() {
        return Collections.unmodifiableList(accionesRealizadas);
    }

    public int getPuntosAcumulados() {
        return puntosAcumulados;
    }

    // ----------------------------
    // Operaciones principales
    // ----------------------------


    public void agregarAccion(AccionSostenible accion) {
        if (accion == null) {
            throw new IllegalArgumentException("accion no puede ser null");
        }
        accionesRealizadas.add(accion);
        puntosAcumulados += Math.max(0, accion.getPuntos());
    }

    public boolean eliminarAccionPorId(int id) {
        for (int i = 0; i < accionesRealizadas.size(); i++) {
            AccionSostenible a = accionesRealizadas.get(i);
            if (a.getId() == id) {
                puntosAcumulados -= Math.max(0, a.getPuntos());
                accionesRealizadas.remove(i);
                return true;
            }
        }
        return false;
    }

    public void limpiarAcciones() {
        accionesRealizadas.clear();
        puntosAcumulados = 0;
    }

    // ----------------------------
    // Búsquedas de conveniencia
    // ----------------------------

    public Optional<AccionSostenible> buscarAccionPorId(int id) {
        return accionesRealizadas.stream()
                .filter(a -> a.getId() == id)
                .findFirst();
    }

    public Optional<AccionSostenible> buscarAccionPorDescripcion(String descripcion) {
        if (descripcion == null) return Optional.empty();
        String d = descripcion.trim().toLowerCase();
        return accionesRealizadas.stream()
                .filter(a -> a.getDescripcion() != null &&
                        a.getDescripcion().trim().toLowerCase().equals(d))
                .findFirst();
    }

    // ----------------------------
    // Utilidades estáticas
    // ----------------------------

    /**
     * Suma los puntos de una lista de registros (útil para semanas/meses).
     */
    public static int calcularPuntosTotales(List<RegistroSostenibilidad> registros) {
        if (registros == null) return 0;
        int total = 0;
        for (RegistroSostenibilidad r : registros) {
            if (r != null) total += r.getPuntosAcumulados();
        }
        return total;
    }

    /**
     * Devuelve un pequeño resumen de este registro.
     */
    public String generarResumen() {
        StringBuilder sb = new StringBuilder();
        sb.append("Registro del ").append(fecha)
                .append(" | Acciones: ").append(accionesRealizadas.size())
                .append(" | Puntos: ").append(puntosAcumulados);
        return sb.toString();
    }

    @Override
    public String toString() {
        return generarResumen();
    }

    @Override
    public int hashCode() {
        return Objects.hash(fecha);
    }

    /**
     * Dos registros son iguales si representan la misma fecha.
     * (útil si manejas un registro por día).
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof RegistroSostenibilidad)) return false;
        RegistroSostenibilidad other = (RegistroSostenibilidad) obj;
        return Objects.equals(this.fecha, other.fecha);
    }
}
