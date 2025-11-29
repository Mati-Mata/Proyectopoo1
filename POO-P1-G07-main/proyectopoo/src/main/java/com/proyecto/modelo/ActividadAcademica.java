package com.proyecto.modelo;

public class ActividadAcademica extends Actividad {
    private String asignatura;

    public ActividadAcademica(String nombre, String descripcion, String fechaVencimiento, Prioridad prioridad, int minsEstimados, Tipo tipo, String asignatura) {
        super(nombre, descripcion, fechaVencimiento, prioridad, minsEstimados, tipo);
        this.asignatura = asignatura;
    }

    public String getAsignatura() {
        return asignatura;
    }
}
