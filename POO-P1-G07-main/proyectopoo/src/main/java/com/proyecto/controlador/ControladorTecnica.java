package com.proyecto.controlador;

import java.util.*;
import com.proyecto.modelo.*;
import com.proyecto.vista.*;

public class ControladorTecnica {
    private ArrayList<Sesion> listaSesiones;
    private ControladorActividad contrActividad;

    // Constructor
    public ControladorTecnica(ControladorActividad contrActividad) {
        this.contrActividad = contrActividad;
        listaSesiones = new ArrayList<>();
    }

    // Getter de la lista de sesiones de enfoque
    public ArrayList<Sesion> getList() {
        return listaSesiones;
    }

    // Menú Gestor de Sesiones de Enfoque
    public void tecnicasEnfoque(Scanner sc, VistaTecnica vista) {
        boolean irMenu = Boolean.valueOf("False");
        do {
            int opTecnica = vista.menu(sc);
            if (opTecnica == 1 || opTecnica == 2) {
                Sesion sesion = vista.pedirDatos(sc, opTecnica);
                int idIngresado = vista.mostrarActividades(sc, contrActividad.getList());
                if (idIngresado == 0) {
                } else if (idIngresado > 0) {
                    System.out.println();
                    
                    Actividad actividad = contrActividad.buscarPorId(idIngresado);
                    
                    if (actividad != null) {
                        vista.iniciarSesion(sc, actividad, sesion);
                        listaSesiones.add(sesion);
                        actividad.getSesiones().add(sesion);
                    } else {
                        System.out.println("Error: No se encontró actividad con ID " + idIngresado);
                    }
                } else {
                    System.out.println();
                    System.out.println("ID no válido. Intente denuevo...");
                    System.out.println();
                }
            } else if (opTecnica == 3) {
                System.out.println();
                System.out.println("Regresando al menú principal...");
                System.out.println();
                irMenu = Boolean.valueOf("True");
            } else {
                System.out.println();
                System.out.println("Opción no válida. Ingresa un número del 1 al 6.");
                System.out.println();
            }
        } while (!irMenu);
    } 
}
