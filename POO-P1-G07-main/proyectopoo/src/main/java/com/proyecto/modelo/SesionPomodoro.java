package com.proyecto.modelo;

public class SesionPomodoro extends Sesion {
    private int ciclos;
    
    public SesionPomodoro(int ciclos, String fecha) {
        super("Pomodoro", fecha);
        this.ciclos = ciclos;
        duracion = 25*ciclos;
    }

    public int getCiclos() {
        return ciclos;
    }

    public void setCiclos(int ciclos) {
        this.ciclos = ciclos;
    }
}
