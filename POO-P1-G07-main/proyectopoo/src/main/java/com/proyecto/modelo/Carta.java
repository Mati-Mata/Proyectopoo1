package com.proyecto.modelo;

public class Carta {

    private String valor;
    private int posTablero;
    private boolean descubierta;
    
    // Método constructor
    public Carta(String valor, int posTablero) {
        this.valor = valor;
        this.posTablero = posTablero;
        this.descubierta = false;
    }

    // getters & setters
    public String getValor() {
        return valor;
    }
    public void setValor(String v) {
        this.valor = v;
    }

    public int getPosTablero() {
        return posTablero;
    }
    public void setPosTablero(int p) {
        this.posTablero = p;
    }

    public boolean getDescubierta() {
        return descubierta;
    }
    public void setDescubierta(boolean d) {
        this.descubierta = d;
    }
}


