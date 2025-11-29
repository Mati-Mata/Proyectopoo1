package com.proyecto.modelo;

public class Sesion {
    protected String nombre;
    protected int duracion;
    protected String fecha;

    // Constructor
    public Sesion(String nombre, String fecha) {
        this.nombre = nombre;
        this.fecha = fecha;
        duracion=0;
    }

    // Getters && Setters
    public String getNombre() {
        return nombre;
    }
    public int getDuracion() {
        return duracion;
    }
    public String getFecha() {
        return fecha;
    }


    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setDuracion(int duracion) {
        this.duracion = duracion;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}
