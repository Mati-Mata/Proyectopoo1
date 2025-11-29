package com.proyecto.modelo;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Random;

public class JuegoMemoria {

    private Random rd = new Random();
    private int paresEncontrados;
    private int numTurno;
    private boolean victoria;
    private Carta[][] tablero;

    private static final int DIM_TABLERO = 4;
    private static final List<String> PALABRAS_BASE = new ArrayList<>(Arrays.asList("RECICLAR", "BICICLETA", "AGUA", "AHORRO", "TIERRA", "NATURALEZA", "BOSQUE", "ECOSISTEMA"));
    private List<String> palabras = new ArrayList<>(PALABRAS_BASE);
    
    // Método constructor
    public JuegoMemoria() {
        // Se duplican las palabras para hacer los pares
        this.palabras.addAll(PALABRAS_BASE);
        // Se declaran en su estado inicial dado que aún no han accionado nada
        this.paresEncontrados = 0;
        this.numTurno = 1;
        this.victoria = false;
        this.tablero = new Carta[DIM_TABLERO][DIM_TABLERO];
    }

    // getters & setters
    public int getDimTablero(){
        return JuegoMemoria.DIM_TABLERO;
    }

    public Carta[][] getTablero() {
        return tablero;
    }
    public void setTablero(Carta[][] tablero) {
        this.tablero = tablero;
    }

    public int getParesEncontrados() {
        return paresEncontrados;
    }
    public void setParesEncontrados(int p) {
        this.paresEncontrados = p;
    }

    public int getNumTurno() {
        return numTurno;
    }
    public void setNumTurno(int i) {
        this.numTurno = i;
    }    

    public boolean getVictoria() {
        return this.victoria;
    }
    public void setVictoria(boolean v) {
        this.victoria = v;
    }

    // Aumenta en 1 el número de turnos
    public void incrementoTurno(){
        this.numTurno++;
    }

    // Lógica para distribuir las cartas en el tablero
    public void inicializarJuego() {
        // Fórmula para encontrar la posicion en el tablero con i filas y o columnas, (4 x 4) es la dimensión del tablero en este caso
        // (4 * i) - (4 - o)  |  (4 * (i+1)) - (4 - (o+1))

        // Número aleatorio del 0 al 15: [0, 15] (ideal para los índices)
        int numAleatorio;
        for(int i = 0; i < this.tablero.length; i++){
            for(int o = 0; o < this.tablero[i].length; o++){
                numAleatorio = rd.nextInt(palabras.size());
                this.tablero[i][o] = new Carta(palabras.remove(numAleatorio), (DIM_TABLERO * (i+1)) - (DIM_TABLERO - (o+1)));
            }
        }


    }

    // Busca una carta en el tablero en base a un número de posición
    public Carta buscarCarta(int pos) {
        Carta carta = null;
        for(int i = 0; i < this.tablero.length; i++){
            for(int o = 0; o < this.tablero[i].length; o++){
                if(!this.tablero[i][o].getDescubierta() & this.tablero[i][o].getPosTablero() == pos){
                    this.tablero[i][o].setDescubierta(true);
                    carta = this.tablero[i][o];    
                }
            }
        }
        return carta;
    }

    // Verifica si dos cartas tienen un valor coincidente
    public boolean verificarCoincidencia(Carta carta1, Carta carta2) {
        boolean coinciden = false;
        if(carta1.getValor().equals(carta2.getValor())){
            coinciden = true;
            this.paresEncontrados++;
        } else {
            carta1.setDescubierta(false);
            carta2.setDescubierta(false);
        }
        
        return coinciden;
    }

    // Se da la victoria si se encuentran todos los pares
    public boolean verificarVictoria() {
        return this.paresEncontrados >= DIM_TABLERO * 2;
    }

    // Termina el juego (Ya sea por victoria o por abandono)
    public void terminarJuego() {
        this.victoria = true;
    }
}


