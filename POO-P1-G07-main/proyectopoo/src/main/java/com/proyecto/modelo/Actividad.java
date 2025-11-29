package com.proyecto.modelo;

import java.util.*;

public class Actividad {
    protected int id;
    protected String nombre;
    protected String descripcion;
    protected String fechaVencimiento;
    protected Prioridad prioridad;
    protected int minsEstimados;
    protected Tipo tipo;
    protected int avance;
    protected ArrayList<Sesion> sesiones;

    // Constructor
    public Actividad(String nombre, String descripcion, String fechaVencimiento, Prioridad prioridad, int minsEstimados, Tipo tipo) {
        id = 0;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaVencimiento = fechaVencimiento;
        this.prioridad = prioridad;
        this.minsEstimados = minsEstimados;
        this.tipo = tipo;
        avance = 0;
        sesiones = new ArrayList<>();
    }

    // Getters && Setters
    public int getId() {
        return id;
    }
    public int getAvance() {
        return avance;
    }
    public String getNombre() {
        return nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public String getFechaVencimiento() {
        return fechaVencimiento;
    }
    public Prioridad getPrioridad() {
        return prioridad;
    }
    public int getMinsEstimados() {
        return minsEstimados;
    }
    public Tipo getTipo() {
        return tipo;
    }
    public ArrayList<Sesion> getSesiones() {
        return sesiones;
    }

    public void setId(int id) {
        this.id = id;
    }
    public void setAvance(int avance) {
        this.avance = avance;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public void setFechaVencimiento(String fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }
    public void setPrioridad(Prioridad prioridad) {
        this.prioridad = prioridad;
    }
    public void setMinsEstimados(int minsEstimados) {
        this.minsEstimados = minsEstimados;
    }
    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }
}