package com.proyecto.modelo;

public class ActividadPersonal extends Actividad {
    private String lugar;

    public ActividadPersonal(String nombre, String descripcion, String fechaVencimiento, Prioridad prioridad, int minsEstimados, Tipo tipo, String lugar) {
        super(nombre, descripcion, fechaVencimiento, prioridad, minsEstimados, tipo);
        this.lugar = lugar;
    }

    public String getLugar() {
        return lugar;
    }
}
