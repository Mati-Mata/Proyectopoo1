package com.proyecto.modelo;
import java.time.LocalTime;

public class RegistroHidratacion {
    private LocalTime hora;
    private double cantidadMl;

    //constructores
    public RegistroHidratacion(LocalTime hora, double cantidadMl) {
        this.hora = hora;
        this.cantidadMl = cantidadMl;
    }
    //getters and setters
    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public double getCantidadMl() {
        return cantidadMl;
    }

    public void setCantidadMl(double cantidadMl) {
        this.cantidadMl = cantidadMl;
    }

    
    
   

    
    
}
