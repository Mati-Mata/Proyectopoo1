package com.proyecto.vista;

import java.util.ArrayList;
import java.util.Scanner;

import com.proyecto.modelo.Actividad;
import com.proyecto.modelo.Sesion;
import com.proyecto.modelo.SesionDeepWork;
import com.proyecto.modelo.SesionPomodoro;

public class VistaTecnica {
    
    // Imprime las técnicas de enfoque disponibles para las sesiones
    public int menu(Scanner sc) {
        System.out.println("------------------------------------------------------");
        System.out.println("---------------- TéCNICAS DE ENFOQUE -----------------");
        System.out.println("------------------------------------------------------");
        System.out.println("1. Pomodoro (25 min / 5 min)");
        System.out.println("2. DeepWork (90 min)");
        System.out.println("3. Volver al menú principal");
        System.out.println();
        System.out.print("Ingrese su opción (1 - 3): ");
        int opTecnica = sc.nextInt();
        sc.nextLine();
        System.out.println();
        return opTecnica;
    }
 
    // Se crea la sesión según los datos ingresados
    public Sesion pedirDatos(Scanner sc, int opTecnica) {
        if (opTecnica == 1) {
            System.out.println("Ingrese la cantidad de ciclos de estudio que quiere realizar: ");
            int ciclos = sc.nextInt();
            sc.nextLine();
            System.out.println();
            System.out.println("Ingrese la fecha en la que realiza la sesión: ");
            String fecha = sc.nextLine();
            System.out.println();
            Sesion sesion = new SesionPomodoro(ciclos, fecha);
            System.out.println("-------------------------------------------------------------------");
            System.out.println("------------------------ INICIAR POMODORO -------------------------");
            System.out.println("-------------------------------------------------------------------");
            System.out.println();
            return sesion;
        } else {
            System.out.println("Ingrese la fecha en la que realiza la sesión: ");
            String fecha = sc.nextLine();
            System.out.println();
            Sesion sesion = new SesionDeepWork(fecha);
            System.out.println("-------------------------------------------------------------------");
            System.out.println("------------------------ INICIAR DEEPWORK -------------------------");
            System.out.println("-------------------------------------------------------------------");
            System.out.println();
            return sesion;
        }
    }

    // Lista de actividades a escoger para la sesión
    public int mostrarActividades(Scanner sc, ArrayList<Actividad> lista){
        System.out.println("---------------------- LISTA DE ACTIVIDADES -----------------------");
        System.out.println();
        System.out.println("-------------------------------------------------------------------");
        System.out.printf("|   %-5s|      %-10s|                %-23s|%n", "ID", "TIPO", "NOMBRE");
        System.out.println("-------------------------------------------------------------------");
        for (Actividad actividad : lista) {
            System.out.printf("|   %-5s|     %-11s|  %-37s|%n", actividad.getId(), actividad.getTipo(), actividad.getNombre());
        }
        System.out.println("-------------------------------------------------------------------");
        System.out.print("Ingrese el ID de la actividad a escoger (o '0' para volver): ");
        int idIngresado = sc.nextInt();
        sc.nextLine();
        System.out.println();
        return idIngresado;
    }

    // Inicia la sesión de enfoque, según la técnica elegida
    public void iniciarSesion(Scanner sc, Actividad actividad, Sesion sesion) {
        System.out.println("<-><-><-><-><-><-> Iniciando trabajo '" + actividad.getNombre() + "' <-><-><-><-><-><->");
        System.out.println();
        if (sesion instanceof SesionPomodoro) {
            SesionPomodoro pomodoro = (SesionPomodoro) sesion;
            for (int i = 1; i<pomodoro.getCiclos()+1; i++) {
                System.out.println("-------------------------------------------------------------------");
                System.out.println("----------------- TéCNICA: Pomodoro | CICLO: " + i + "/" + pomodoro.getCiclos() + " ------------------");
                System.out.println("-------------------------------------------------------------------");
                System.out.println("Tiempo de trabajo: 25:00 minutos restantes");
                System.out.println();
                System.out.print("Presione [ENTER] para saltar el ciclo... ");
                sc.nextLine();
                System.out.println();
                System.out.println("------------------------ ¡CICLO TERMINADO! ------------------------");
                if (i != pomodoro.getCiclos()) {
                    System.out.println("Tiempo de descanso: 5:00 minutos restantes");
                    System.out.println();
                    System.out.print("Presione [ENTER] para saltar el descanso... ");
                    sc.nextLine();
                    System.out.println();
                } else {
                    System.out.println();
                }
            }
        } else {
            System.out.println("-------------------------------------------------------------------");
            System.out.println("------------------------ TéCNICA: DeepWork ------------------------");
            System.out.println("-------------------------------------------------------------------");
            System.out.println("Tiempo de Trabajo: 90:00 minutos restantes");
            System.out.println();
            System.out.print("Presione [ENTER] para saltar el tiempo... ");
            sc.nextLine();
            System.out.println();
        }
        System.out.println("-------------------------------------------------------------------");
        System.out.println("------------------ ¡TIEMPO DE TRABAJO TERMINADO! ------------------");
        System.out.println("-------------------------------------------------------------------");
        System.out.println();
        System.out.print("Presione [ENTER] para regresar al submenú... ");
        sc.nextLine();
        System.out.println();
    }
}
