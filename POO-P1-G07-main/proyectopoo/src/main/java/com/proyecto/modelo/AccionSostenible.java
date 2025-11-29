package com.proyecto.modelo;

import java.util.Objects;

/**
 * Representa una acción sostenible individual (p.ej., reciclar, usar transporte público).
 * Tiene un id, una descripción y un valor en puntos.
 */
public class AccionSostenible {

    private final int id;          // Inmutable: identifica la acción
    private String descripcion;    // Breve texto de la acción
    private int puntos;            // Puntos asignados a la acción (>= 0 recomendado)

    // ----------------------------
    // Constructores
    // ----------------------------

    public AccionSostenible(int id, String descripcion, int puntos) {
        if (id < 0) {
            throw new IllegalArgumentException("id no puede ser negativo");
        }
        setDescripcion(descripcion);
        setPuntos(puntos);
        this.id = id;
    }

    // ----------------------------
    // Getters
    // ----------------------------

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public int getPuntos() {
        return puntos;
    }

    // ----------------------------
    // Setters (con validación)
    // ----------------------------

    public void setDescripcion(String descripcion) {
        if (descripcion == null || descripcion.trim().isEmpty()) {
            throw new IllegalArgumentException("descripcion no puede ser vacía");
        }
        this.descripcion = descripcion.trim();
    }

    public void setPuntos(int puntos) {
        if (puntos < 0) {
            throw new IllegalArgumentException("puntos no puede ser negativo");
        }
        this.puntos = puntos;
    }

    // ----------------------------
    // Utilidades
    // ----------------------------

    @Override
    public String toString() {
        return "AccionSostenible{id=" + id +
                ", descripcion='" + descripcion + '\'' +
                ", puntos=" + puntos + '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof AccionSostenible)) return false;
        AccionSostenible that = (AccionSostenible) o;
        // Se considera igual por id (identidad lógica)
        return id == that.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
