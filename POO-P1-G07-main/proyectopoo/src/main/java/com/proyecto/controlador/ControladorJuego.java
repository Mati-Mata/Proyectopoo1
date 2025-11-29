package com.proyecto.controlador;

import com.proyecto.modelo.Carta;
import com.proyecto.modelo.JuegoMemoria;
import com.proyecto.vista.VistaJuego;
import java.util.Scanner;

public class ControladorJuego {
    private JuegoMemoria juego;
    private VistaJuego vistaJuego;

    // Método constructor
    public ControladorJuego(Scanner sc){
        this.juego = new JuegoMemoria();
        this.vistaJuego = new VistaJuego(sc);
    }

    // Lógica principal del juego
    public void jugar(){
        Carta carta1;
        Carta carta2;
        boolean coincidencia = false;
        boolean victoria = false;
        String finTurno;

        this.juego.inicializarJuego();

        // Primer turno
        this.vistaJuego.mensajeInicial(this.juego.getDimTablero()*2);
        this.vistaJuego.mostrarTablero(this.juego.getTablero());
        this.vistaJuego.mostrarInfo(0, 0, this.juego.getDimTablero()*2);
        finTurno = this.vistaJuego.mensajeFinalTurno(true);

        if(finTurno.toLowerCase().equalsIgnoreCase("salir")){
            this.vistaJuego.salirJuego();
            return;
        }

        // Empiezan los demás turnos
        while(!this.juego.getVictoria()){
            // Seleccionan las cartas en base al número ingresado
            carta1 = this.vistaJuego.ingresarCarta(this.juego, this.juego.getNumTurno());
            carta2 = this.vistaJuego.ingresarCarta(this.juego);
            
            // Muestra las cartas en el tablero
            this.vistaJuego.mostrarTablero(juego.getTablero());        
            
            // Se procesa si hay coincidencia
            coincidencia = this.juego.verificarCoincidencia(carta1, carta2);
            // Se procesa si se ha ganado el juego con el último par
            victoria = this.juego.verificarVictoria();


            this.vistaJuego.mostrarInfo(this.juego.getNumTurno(), this.juego.getParesEncontrados(), this.juego.getDimTablero()*2);
            
            // Se comparan las cartas y se muestra el mensaje correspondiente
            if(coincidencia){
                this.vistaJuego.parCorrecto(carta1, carta2);
            } else {
                this.vistaJuego.parIncorrecto(carta1, carta2);
            }

            if(!victoria){
                finTurno = this.vistaJuego.mensajeFinalTurno(false);

                // Termina el juego si el usuario abandona
                if(finTurno.toLowerCase().equalsIgnoreCase("salir")){
                    this.vistaJuego.salirJuego();
                    return;
                }
            }

            // Termina el juego si se ha ganado
            if(victoria){
                this.juego.terminarJuego();
                this.vistaJuego.juegoFinalizado(juego.getTablero());
                break;
            }

            // Contador de turnos
            this.juego.incrementoTurno();
        }

    }
    
}


