package com.proyecto.vista;

import java.util.Scanner;

import com.proyecto.modelo.Carta;
import com.proyecto.modelo.JuegoMemoria;

public class VistaJuego {

    private Scanner sc;
    private int numeroAux; 

    // Método constructor
    public VistaJuego(Scanner sc){
        this.sc = sc;
        this.numeroAux = 0;
    }

    // Mensaje inicial del juego
    public void mensajeInicial(int paresTotales){
        System.out.println("-------------------------------------------------------------------");
        System.out.println("------------------- JUEGO DE MEMORIA ECOLóGICO --------------------");
        System.out.println("-------------------------------------------------------------------");
        System.out.println("¡Encuentra los " + paresTotales + " pares!");
        System.out.println();
    }

    // Muestra el tablero actual con distribuciones en la consola
    public void mostrarTablero(Carta[][] tablero) {

        String lineaHorizontal = "+------------+------------+------------+------------+";  // 12 "-" son los espacios para los textos
        System.out.println(lineaHorizontal);

        for (int i = 0; i < tablero.length; i++) {
            System.out.print("|"); 

            for (int j = 0; j < tablero[i].length; j++) {

                if (tablero[i][j].getDescubierta()) {
                    System.out.print(centrarTexto(tablero[i][j].getValor(), 12) + "|");
                } else {
                    System.out.print(centrarTexto(String.valueOf(tablero[i][j].getPosTablero()), 12) + "|");
                }
            }
            
            // Al terminar la fila de columnas, imprime un salto de línea
            System.out.println();
            // Imprime la línea horizontal que separa las filas
            System.out.println(lineaHorizontal);
        }
    }

    // Información de intentos y pares encontrados
    public void mostrarInfo(int numTurno, int paresEncontrados, int paresTotales){
        System.out.println();
        System.out.println("Total de intentos: " + numTurno + " | " + "Pares encontrados: " + paresEncontrados + "/" + paresTotales);
    }

    // Breve pausa entre turnos
    public String mensajeFinalTurno(boolean primerTurno) {
    
        if (primerTurno) {
            System.out.println("Presione [ENTER] para comenzar o escriba SALIR para abandonar el juego...");
         } else {
            System.out.println("Presione [ENTER] para continuar al siguiente intento o escriba SALIR para abandonar el juego...");
            this.sc.nextLine();
        }

        String entrada = this.sc.nextLine();
    
        return entrada;
    }



    // Mensaje cuando se encuentra un par coincidente
    public void parCorrecto(Carta carta1, Carta carta2){
        System.out.println("¡PAR ENCONTRADO! El par '" + carta1.getValor() + "' (Cartas " + carta1.getPosTablero() + " y " + carta2.getPosTablero() +  ")" + " se mantiene visible.");
    }

    // Mensaje cuando no coinciden los pares
    public void parIncorrecto(Carta carta1, Carta carta2){
        System.out.println("¡ERROR! " + carta1.getValor() + " y " + carta2.getValor() + " no coinciden. Las cartas " + carta1.getPosTablero() + " y " + carta2.getPosTablero() +  " serán cubiertas de nuevo.");
    }


    
    // Ingreso de la primera carta
    public Carta ingresarCarta(JuegoMemoria juego, int numTurno){
        int numTemp = 0;
        Carta carta = null;
        System.out.println("----------------------- TURNO " + numTurno + " | SELECCIóN -----------------------");
        while (carta == null) {
            System.out.println("Ingrese números del 1 al 16\nNo ingresar números de cartas repetidas ni de cartas ya descubiertas");
    
            // Se ingresa el número de carta y se la busca
            System.out.print("Ingrese el número de la PRIMERA carta: " );
            numTemp = sc.nextInt();
            carta = juego.buscarCarta(numTemp);

            if(carta != null){
                System.out.println("Carta: " + carta.getValor());
            }
        }

        // Se guarda el número de carta seleccionado para evitar que después se repita
        numeroAux = numTemp;
        return carta;
    }

    // Ingreso de la segunda carta
    public Carta ingresarCarta(JuegoMemoria juego){
        int numTemp = 0;
        Carta carta = null;

        while (carta == null) {
            System.out.print("Ingrese el número de la SEGUNDA carta: " );
            numTemp = sc.nextInt();
    
            if(numTemp != numeroAux){
                carta = juego.buscarCarta(numTemp);
            }

            if(carta == null){
                System.out.println("Ingrese números del 1 al 16\nNo ingresar números de cartas repetidas ni de cartas ya descubiertas");
            } else {
                System.out.println("Carta: " + carta.getValor());
            }            
        }

        System.out.println("\nVolteando cartas...\n");

        return carta;
    }



    // Mensaje cuando gana el juego
    public void juegoFinalizado(Carta[][] tablero){
        System.out.println("\n¡FELICIDADES! ¡HAS DESCUBIERTO TODOS LOS PARES DEL TABLERO!");
    }

    // Salida forzosa del juego (Abandono)
    public void salirJuego(){
        System.out.println("\nPartida abandonada. Saliendo del juego...");
    }



    // Función de apoyo para centrar textos en el tablero
    private String centrarTexto(String texto, int ancho) {
    // Si el texto es más largo que el ancho, se corta
    if (texto.length() >= ancho) {
        return texto.substring(0, ancho);
    }
    
    // 1. Calcular el padding total
    int paddingTotal = ancho - texto.length();
    
    // 2. Dividir el padding (da prioridad al lado derecho si es impar)
    int paddingIzquierdo = paddingTotal / 2;
    int paddingDerecho = paddingTotal - paddingIzquierdo;
    
    // 3. Construir el string de padding
    String padL = " ".repeat(paddingIzquierdo);    
    String padR = " ".repeat(paddingDerecho);
    
    // 4. Retornar el string final
    return padL + texto + padR;
}
    
    
}

